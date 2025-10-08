package com.tencent.qqmusic.mediaplayer.seektable.flac;

import com.tencent.qqmusic.mediaplayer.seektable.InvalidBoxException;
import com.tencent.qqmusic.mediaplayer.seektable.Parsable;
import com.tencent.qqmusic.mediaplayer.seektable.ParsableInputStreamWrapper;
import com.tencent.qqmusic.mediaplayer.seektable.SeekTable;
import com.tencent.qqmusic.mediaplayer.upstream.IDataSource;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes15.dex */
public class FlacSeekTable implements SeekTable {
    private static final int SEEK_POINT_SIZE = 18;
    private static final byte TYPE_SEEKTABLE = 3;
    private static final byte TYPE_STREAMINFO = 0;
    private long firstFrameOffset;
    private long[] offsets;
    private long[] sampleNumbers;
    private int sampleRate;

    public interface BlockHandler {
        boolean handle(Parsable parsable, int i16);
    }

    public class SeektableHandler implements BlockHandler {
        public SeektableHandler() {
        }

        @Override // com.tencent.qqmusic.mediaplayer.seektable.flac.FlacSeekTable.BlockHandler
        public boolean handle(Parsable parsable, int i16) throws InvalidBoxException {
            if (i16 != 3) {
                return false;
            }
            byte[] bArr = new byte[3];
            parsable.readBytes(bArr, 0, 3);
            int iFrom = BytesUtil.from(bArr) / 18;
            FlacSeekTable.this.sampleNumbers = new long[iFrom];
            FlacSeekTable.this.offsets = new long[iFrom];
            for (int i17 = 0; i17 < iFrom; i17++) {
                FlacSeekTable.this.sampleNumbers[i17] = parsable.readLong();
                FlacSeekTable.this.offsets[i17] = parsable.readLong();
                parsable.skip(2L);
            }
            if (!FlacSeekTable.seekToFirstFrame(parsable)) {
                throw new InvalidBoxException("can't find audio frame!");
            }
            FlacSeekTable.this.firstFrameOffset = parsable.tell() - 2;
            return true;
        }
    }

    public class StreamInfoHandler implements BlockHandler {
        public StreamInfoHandler() {
        }

        @Override // com.tencent.qqmusic.mediaplayer.seektable.flac.FlacSeekTable.BlockHandler
        public boolean handle(Parsable parsable, int i16) {
            if (i16 != 0) {
                return false;
            }
            parsable.skip(13L);
            parsable.readBytes(new byte[3], 0, 3);
            parsable.skip(21L);
            return true;
        }
    }

    public FlacSeekTable(int i16) {
        this.sampleRate = i16;
    }

    private static int binarySearchFloor(long[] jArr, long j16, boolean z16, boolean z17) {
        int iBinarySearch = Arrays.binarySearch(jArr, j16);
        if (iBinarySearch < 0) {
            iBinarySearch = -(iBinarySearch + 2);
        } else if (!z16) {
            iBinarySearch--;
        }
        return z17 ? Math.max(0, iBinarySearch) : iBinarySearch;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean seekToFirstFrame(Parsable parsable) {
        byte[] bArr = new byte[1];
        byte[] bArr2 = new byte[3];
        boolean z16 = false;
        while (parsable.available() > 0) {
            if (z16) {
                byte[] bArr3 = new byte[2];
                parsable.readBytes(bArr3, 0, 2);
                return (bArr3[0] & 255) == 255 && ((bArr3[1] & 255) >> 2) == 62;
            }
            parsable.readBytes(bArr, 0, 1);
            if (((255 & bArr[0]) >> 7) == 1) {
                z16 = true;
            }
            parsable.readBytes(bArr2, 0, 3);
            parsable.skip(BytesUtil.from(bArr2));
        }
        return false;
    }

    private static boolean seekToFlac(Parsable parsable) {
        byte[] bArr = new byte[4];
        parsable.readBytes(bArr, 0, 4);
        if (bArr[0] == 73 && bArr[1] == 68 && bArr[2] == 51) {
            parsable.skip(2L);
            parsable.skip(Id3Util.unsynchsafe(parsable.readInt()));
            parsable.readBytes(bArr, 0, 4);
        }
        return bArr[0] == 102 && bArr[1] == 76 && bArr[2] == 97 && bArr[3] == 67;
    }

    private static boolean walkThrough(Parsable parsable, BlockHandler... blockHandlerArr) {
        byte[] bArr = new byte[1];
        byte[] bArr2 = new byte[3];
        HashSet hashSet = new HashSet();
        while (hashSet.size() < blockHandlerArr.length && parsable.available() > 0) {
            parsable.readBytes(bArr, 0, 1);
            int i16 = bArr[0] & 127;
            int length = blockHandlerArr.length;
            int i17 = 0;
            boolean z16 = false;
            while (true) {
                if (i17 >= length) {
                    break;
                }
                BlockHandler blockHandler = blockHandlerArr[i17];
                boolean zHandle = blockHandler.handle(parsable, i16);
                if (zHandle) {
                    hashSet.add(Integer.valueOf(blockHandler.hashCode()));
                    z16 = zHandle;
                    break;
                }
                i17++;
                z16 = zHandle;
            }
            if (!z16) {
                if (((bArr[0] & 255) >> 7) == 1) {
                    break;
                }
                parsable.readBytes(bArr2, 0, 3);
                parsable.skip(BytesUtil.from(bArr2));
            }
        }
        return hashSet.size() == blockHandlerArr.length;
    }

    public long[] getOffsetRangeOfSample(int i16) {
        int iBinarySearchFloor = binarySearchFloor(this.sampleNumbers, i16, true, true);
        int i17 = iBinarySearchFloor + 1;
        long[] jArr = this.offsets;
        if (i17 >= jArr.length) {
            return new long[]{this.firstFrameOffset + jArr[iBinarySearchFloor], -1};
        }
        long j16 = this.firstFrameOffset;
        return new long[]{jArr[iBinarySearchFloor] + j16, j16 + jArr[i17]};
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.SeekTable
    public void parse(IDataSource iDataSource) throws InvalidBoxException {
        ParsableInputStreamWrapper parsableInputStreamWrapper = new ParsableInputStreamWrapper(iDataSource);
        if (seekToFlac(parsableInputStreamWrapper)) {
            if (!walkThrough(parsableInputStreamWrapper, this.sampleRate == 0 ? new BlockHandler[]{new SeektableHandler(), new StreamInfoHandler()} : new BlockHandler[]{new SeektableHandler()})) {
                throw new InvalidBoxException("lack one or more critical BLOCK(s) to create seek table!");
            }
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.seektable.SeekTable
    public long seek(long j16) {
        return this.firstFrameOffset + this.offsets[binarySearchFloor(this.sampleNumbers, (int) (Math.round(j16 / 1000.0d) * this.sampleRate), true, true)];
    }
}
