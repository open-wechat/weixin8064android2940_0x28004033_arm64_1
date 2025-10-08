package com.tencent.mm.mm7zip.impl;

import com.tencent.mm.mm7zip.IInStream;
import com.tencent.mm.mm7zip.PropID;
import com.tencent.mm.mm7zip.SevenZipException;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class VolumedArchiveInStream implements IInStream {
    private static final String SEVEN_ZIP_FIRST_VOLUME_POSTFIX = ".7z.001";
    private long absoluteLength;
    private long absoluteOffset;
    private final com.tencent.mm.mm7zip.IArchiveOpenVolumeCallback archiveOpenVolumeCallback;
    private IInStream currentInStream;
    private int currentIndex;
    private long currentVolumeLength;
    private long currentVolumeOffset;
    private String cuttedVolumeFilename;
    private List<Long> volumePositions;

    public VolumedArchiveInStream(com.tencent.mm.mm7zip.IArchiveOpenVolumeCallback iArchiveOpenVolumeCallback) {
        this((String) iArchiveOpenVolumeCallback.getProperty(PropID.NAME), iArchiveOpenVolumeCallback);
    }

    private void openVolume(int i16, boolean z16) {
        if (this.currentIndex == i16) {
            return;
        }
        for (int size = this.volumePositions.size(); size < i16 && this.absoluteLength == -1; size++) {
            openVolume(size, false);
        }
        if (this.absoluteLength == -1 || this.volumePositions.size() > i16) {
            IInStream stream = this.archiveOpenVolumeCallback.getStream(this.cuttedVolumeFilename + MessageFormat.format("{0,number,000}", Integer.valueOf(i16)));
            if (stream == null) {
                this.absoluteLength = this.volumePositions.get(r9.size() - 1).longValue();
                return;
            }
            this.currentInStream = stream;
            if (this.volumePositions.size() == i16) {
                long jSeek = this.currentInStream.seek(0L, 2);
                this.currentVolumeLength = jSeek;
                if (jSeek == 0) {
                    throw new RuntimeException("Volume " + i16 + " is empty");
                }
                List<Long> list = this.volumePositions;
                list.add(Long.valueOf(list.get(i16 - 1).longValue() + this.currentVolumeLength));
                if (z16) {
                    this.currentInStream.seek(0L, 0);
                }
            } else {
                this.currentVolumeLength = this.volumePositions.get(i16).longValue() - this.volumePositions.get(i16 - 1).longValue();
            }
            if (z16) {
                this.currentVolumeOffset = 0L;
                this.absoluteOffset = this.volumePositions.get(i16 - 1).longValue();
            }
            this.currentIndex = i16;
        }
    }

    private void openVolumeToAbsoluteOffset() {
        int size = this.volumePositions.size() - 1;
        long j16 = this.absoluteLength;
        if (j16 == -1 || this.absoluteOffset < j16) {
            while (this.volumePositions.get(size).longValue() > this.absoluteOffset) {
                size--;
            }
            if (size < this.volumePositions.size() - 1) {
                openVolume(size + 1, false);
                return;
            }
            do {
                size++;
                openVolume(size, false);
                long j17 = this.absoluteLength;
                if (j17 != -1 && this.absoluteOffset >= j17) {
                    return;
                }
            } while (this.volumePositions.get(size).longValue() <= this.absoluteOffset);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new RuntimeException("close() method not supported. The user should implement its own caching and closing stratagies within the IArchiveOpenVolumeCallback.getStream() implementation.");
    }

    @Override // com.tencent.mm.mm7zip.ISequentialInStream
    public synchronized int read(byte[] bArr) {
        long j16 = this.absoluteLength;
        if (j16 != -1 && this.absoluteOffset >= j16) {
            return 0;
        }
        int i16 = this.currentInStream.read(bArr);
        long j17 = i16;
        this.absoluteOffset += j17;
        long j18 = this.currentVolumeOffset + j17;
        this.currentVolumeOffset = j18;
        if (j18 >= this.currentVolumeLength) {
            openVolume(this.currentIndex + 1, true);
        }
        return i16;
    }

    @Override // com.tencent.mm.mm7zip.ISeekableStream
    public synchronized long seek(long j16, int i16) {
        boolean z16;
        try {
            if (i16 == 0) {
                z16 = false;
            } else if (i16 == 1) {
                j16 += this.absoluteOffset;
                z16 = false;
            } else {
                if (i16 != 2) {
                    throw new RuntimeException("Seek: unknown origin: " + i16);
                }
                if (this.absoluteLength == -1) {
                    openVolume(Integer.MAX_VALUE, false);
                    z16 = true;
                } else {
                    z16 = false;
                }
                j16 += this.absoluteLength;
            }
            if (j16 == this.absoluteOffset && !z16) {
                return j16;
            }
            this.absoluteOffset = j16;
            openVolumeToAbsoluteOffset();
            long j17 = this.absoluteLength;
            if (j17 != -1 && j17 <= this.absoluteOffset) {
                this.absoluteOffset = j17;
                return j17;
            }
            long jLongValue = this.absoluteOffset - this.volumePositions.get(this.currentIndex - 1).longValue();
            this.currentVolumeOffset = jLongValue;
            this.currentInStream.seek(jLongValue, 0);
            return j16;
        } catch (Throwable th6) {
            throw th6;
        }
    }

    public VolumedArchiveInStream(String str, com.tencent.mm.mm7zip.IArchiveOpenVolumeCallback iArchiveOpenVolumeCallback) throws SevenZipException {
        this.absoluteLength = -1L;
        this.currentIndex = -1;
        ArrayList arrayList = new ArrayList();
        this.volumePositions = arrayList;
        this.archiveOpenVolumeCallback = iArchiveOpenVolumeCallback;
        arrayList.add(0L);
        if (str.endsWith(SEVEN_ZIP_FIRST_VOLUME_POSTFIX)) {
            this.cuttedVolumeFilename = str.substring(0, str.length() - 3);
            openVolume(1, true);
        } else {
            throw new SevenZipException("The first 7z volume filename '" + str + "' don't ends with the postfix: '.7z.001'. Can't proceed");
        }
    }
}
