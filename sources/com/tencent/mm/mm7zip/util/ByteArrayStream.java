package com.tencent.mm.mm7zip.util;

import com.tencent.mm.mm7zip.IInStream;
import com.tencent.mm.mm7zip.IOutStream;
import com.tencent.mm.mm7zip.SevenZipException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class ByteArrayStream implements IInStream, IOutStream {
    private static final int INPUT_STREAM_READ_BUFFER_SIZE = 16384;
    private static final int MAX_CHUNK_SIZE = 1048576;
    private final List<byte[]> chunkList;
    private int currentChunkIndex;
    private int currentPosition;
    private int currentPositionInChunk;
    private final int initialSize;
    private final int maxSize;
    private int seekToPosition;
    private int size;

    public ByteArrayStream(byte[] bArr, boolean z16, int i16) {
        this(1024, i16);
        setBytes(bArr, z16);
    }

    private void allocateNextChunk(int i16) {
        int i17 = this.currentChunkIndex;
        if (i17 == -1 || (i17 == this.chunkList.size() - 1 && this.chunkList.get(this.currentChunkIndex).length == this.currentPositionInChunk)) {
            this.currentPositionInChunk = 0;
            this.currentChunkIndex++;
        }
        if (this.size >= this.maxSize) {
            throw new RuntimeException("Maximal size of the byte array stream was reached. (Max size = " + this.maxSize + ")");
        }
        int size = this.chunkList.size() - 1;
        int length = size == -1 ? this.initialSize : this.chunkList.get(size).length << 1;
        if (length < 0 || length > 1048576) {
            length = 1048576;
        }
        int i18 = this.size;
        int i19 = i18 + length;
        int i26 = this.maxSize;
        if (i19 > i26) {
            length = i26 - i18;
        }
        if (i16 == -1 || length >= i16) {
            i16 = length;
        } else if (i18 + i16 >= i26) {
            throw new RuntimeException("Maximal size of the byte array stream was reached. (Max size = " + this.maxSize + ")");
        }
        this.chunkList.add(new byte[i16]);
    }

    private void endWriting() {
        if (this.size == this.currentPosition && this.currentPositionInChunk == 0) {
            int i16 = this.currentChunkIndex;
            if (i16 == 0) {
                init();
                return;
            }
            List<byte[]> list = this.chunkList;
            this.currentChunkIndex = i16 - 1;
            list.remove(i16);
            this.currentPositionInChunk = this.chunkList.get(this.currentChunkIndex).length;
        }
    }

    private void init() {
        this.chunkList.clear();
        this.currentPosition = 0;
        this.currentPositionInChunk = 0;
        this.currentChunkIndex = -1;
        this.size = 0;
        this.seekToPosition = -1;
    }

    private void performDelayedSeek() {
        int i16 = this.seekToPosition;
        if (i16 == -1) {
            return;
        }
        if (this.currentPosition == i16) {
            this.seekToPosition = -1;
            return;
        }
        if (i16 > this.size) {
            setSize(i16, true);
            this.seekToPosition = -1;
            return;
        }
        int i17 = 0;
        for (int i18 = 0; i18 < this.chunkList.size(); i18++) {
            int length = this.chunkList.get(i18).length;
            i17 += length;
            int i19 = this.seekToPosition;
            if (i17 > i19) {
                this.currentChunkIndex = i18;
                this.currentPositionInChunk = length - (i17 - i19);
                this.currentPosition = i19;
                this.seekToPosition = -1;
                return;
            }
        }
        int size = this.chunkList.size() - 1;
        this.currentChunkIndex = size;
        this.currentPositionInChunk = this.chunkList.get(size).length;
        this.currentPosition = this.size;
        this.seekToPosition = -1;
    }

    private void startWriting() {
        int i16 = this.currentChunkIndex;
        if (i16 == -1 || this.currentPositionInChunk >= this.chunkList.get(i16).length) {
            allocateNextChunk(-1);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public synchronized byte[] getBytes() {
        byte[] bArr;
        bArr = new byte[this.size];
        int i16 = 0;
        for (byte[] bArr2 : this.chunkList) {
            int length = bArr2.length + i16;
            int i17 = this.size;
            int length2 = length > i17 ? i17 - i16 : bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i16, length2);
            i16 += length2;
        }
        return bArr;
    }

    public synchronized int getCurrentPosition() {
        int i16 = this.seekToPosition;
        if (i16 != -1) {
            return i16;
        }
        return this.currentPosition;
    }

    public InputStream getDetachedInputStream() {
        throw new IllegalStateException("Not implemented");
    }

    public InputStream getInputStream() {
        throw new IllegalStateException("Not implemented");
    }

    public OutputStream getOutputStream() {
        throw new IllegalStateException("Not implemented");
    }

    public synchronized int getSize() {
        return this.size;
    }

    public synchronized boolean isEOF() {
        return getCurrentPosition() >= this.size;
    }

    @Override // com.tencent.mm.mm7zip.ISequentialInStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public synchronized void rewind() {
        this.seekToPosition = 0;
    }

    @Override // com.tencent.mm.mm7zip.ISeekableStream
    public synchronized long seek(long j16, int i16) {
        int i17;
        try {
            if (i16 != 0) {
                if (i16 == 1) {
                    i17 = this.seekToPosition;
                    if (i17 == -1) {
                        i17 = this.currentPosition;
                    }
                } else {
                    if (i16 != 2) {
                        throw new SevenZipException("Seek: unknown origin: " + i16);
                    }
                    i17 = this.size;
                }
                j16 += i17;
            }
            if (j16 > this.maxSize) {
                throw new RuntimeException("Maximal size of the byte array stream was reached by seek to " + j16 + ", maximal size is " + this.maxSize + " bytes");
            }
            this.seekToPosition = (int) j16;
        } catch (Throwable th6) {
            throw th6;
        }
        return j16;
    }

    public synchronized void setBytes(byte[] bArr, boolean z16) {
        init();
        int length = bArr.length;
        if (z16) {
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            bArr = bArr2;
        }
        this.chunkList.add(bArr);
        this.currentChunkIndex = 0;
        this.currentPosition = 0;
        this.currentPositionInChunk = 0;
        this.size = length;
    }

    @Override // com.tencent.mm.mm7zip.IOutStream
    public synchronized void setSize(long j16) {
        setSize(j16, false);
    }

    public synchronized void truncate() {
        init();
    }

    @Override // com.tencent.mm.mm7zip.ISequentialOutStream
    public int write(byte[] bArr) {
        return write(bArr, 0, bArr.length);
    }

    public synchronized void writeFromInputStream(InputStream inputStream, boolean z16) {
        performDelayedSeek();
        if (this.size == 0) {
            init();
            int iAvailable = inputStream.available();
            if (iAvailable > this.maxSize) {
                throw new RuntimeException("Maximal size of the byte array stream was reached. (Max size = " + this.maxSize + ")");
            }
            if (iAvailable > this.initialSize) {
                byte[] bArr = new byte[iAvailable];
                int i16 = inputStream.read(bArr);
                if (i16 == -1) {
                    return;
                }
                this.size = i16;
                this.currentPosition = i16;
                this.currentPositionInChunk = i16;
                this.currentChunkIndex = 0;
                this.chunkList.add(bArr);
            }
            startWriting();
            while (true) {
                byte[] bArr2 = this.chunkList.get(this.currentChunkIndex);
                int i17 = this.currentPositionInChunk;
                int i18 = inputStream.read(bArr2, i17, bArr2.length - i17);
                if (i18 == -1) {
                    break;
                }
                this.currentPosition += i18;
                int i19 = this.currentPositionInChunk + i18;
                this.currentPositionInChunk = i19;
                if (bArr2.length - i19 == 0) {
                    allocateNextChunk(-1);
                }
            }
            this.size = this.currentPosition;
            endWriting();
        } else {
            byte[] bArr3 = new byte[16384];
            while (true) {
                int i26 = inputStream.read(bArr3);
                if (i26 == -1) {
                    break;
                } else {
                    write(bArr3, 0, i26);
                }
            }
        }
        if (z16) {
            inputStream.close();
        }
    }

    public synchronized void writeToOutputStream(OutputStream outputStream, boolean z16) {
        try {
            int i16 = 0;
            for (byte[] bArr : this.chunkList) {
                int length = bArr.length + i16;
                int i17 = this.size;
                int length2 = length > i17 ? i17 - i16 : bArr.length;
                outputStream.write(bArr, 0, length2);
                i16 += length2;
            }
            if (z16) {
                try {
                    outputStream.close();
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th6) {
            if (z16) {
                try {
                    outputStream.close();
                } catch (Exception unused2) {
                }
            }
            throw th6;
        }
    }

    public synchronized int read(byte[] bArr, int i16, int i17) {
        if (i16 >= 0 && i17 >= 0) {
            if (bArr.length >= i16 + i17) {
                if (this.seekToPosition > this.size) {
                    return 0;
                }
                performDelayedSeek();
                int i18 = this.currentPosition;
                int i19 = i18 + i17;
                int i26 = this.size;
                if (i19 > i26) {
                    i17 = i26 - i18;
                }
                int i27 = i17;
                while (i27 > 0) {
                    int length = this.chunkList.get(this.currentChunkIndex).length;
                    int i28 = length - this.currentPositionInChunk;
                    if (i27 <= i28) {
                        i28 = i27;
                    }
                    System.arraycopy(this.chunkList.get(this.currentChunkIndex), this.currentPositionInChunk, bArr, i16, i28);
                    i16 += i28;
                    int i29 = this.currentPositionInChunk + i28;
                    this.currentPositionInChunk = i29;
                    i27 -= i28;
                    if (i29 >= length && this.currentChunkIndex < this.chunkList.size() - 1) {
                        int i36 = this.currentChunkIndex + 1;
                        this.currentChunkIndex = i36;
                        this.currentPositionInChunk = 0;
                        int length2 = this.chunkList.get(i36).length;
                    }
                }
                this.currentPosition += i17;
                return i17;
            }
        }
        throw new IllegalStateException("Invalid start position (" + i16 + ") and length (" + i17 + ")");
    }

    public synchronized int write(byte[] bArr, int i16, int i17) {
        if (i16 >= 0 && i17 >= 0) {
            if (bArr.length >= i16 + i17) {
                if (i17 == 0) {
                    return 0;
                }
                performDelayedSeek();
                startWriting();
                do {
                    byte[] bArr2 = this.chunkList.get(this.currentChunkIndex);
                    int length = bArr2.length;
                    int i18 = this.currentPositionInChunk;
                    int i19 = length - i18;
                    if (i19 >= i17) {
                        i19 = i17;
                    }
                    System.arraycopy(bArr, i16, bArr2, i18, i19);
                    int i26 = this.currentPositionInChunk + i19;
                    this.currentPositionInChunk = i26;
                    this.currentPosition += i19;
                    i16 += i19;
                    i17 -= i19;
                    if (i26 >= bArr2.length) {
                        this.currentPositionInChunk = 0;
                        int i27 = this.currentChunkIndex + 1;
                        this.currentChunkIndex = i27;
                        if (i27 >= this.chunkList.size()) {
                            allocateNextChunk(-1);
                        }
                    }
                } while (i17 > 0);
                int i28 = this.currentPosition;
                if (i28 > this.size) {
                    this.size = i28;
                }
                endWriting();
                return bArr.length;
            }
        }
        throw new IllegalStateException("Invalid start position (" + i16 + ") and length (" + i17 + ")");
    }

    public ByteArrayStream(byte[] bArr, boolean z16) {
        this(1024 > bArr.length ? bArr.length : 1024, bArr.length);
        setBytes(bArr, z16);
    }

    private synchronized void setSize(long j16, boolean z16) {
        if (j16 == 0) {
            truncate();
            return;
        }
        if (j16 <= this.maxSize) {
            int i16 = this.size;
            if (j16 > i16) {
                if (i16 == 0) {
                    int i17 = (int) j16;
                    this.chunkList.add(new byte[i17]);
                    this.currentChunkIndex = 0;
                    this.size = i17;
                }
                int i18 = (int) (j16 - this.size);
                int length = 0;
                for (int i19 = 0; i19 < this.chunkList.size(); i19++) {
                    length += this.chunkList.get(i19).length;
                }
                int i26 = this.size;
                int i27 = length - i26;
                if (i27 < i18) {
                    this.size = i26 + i27;
                    int i28 = i18 - i27;
                    allocateNextChunk(i28);
                    if (z16) {
                        this.currentPositionInChunk = i28;
                    }
                } else if (z16) {
                    this.currentPositionInChunk = (this.chunkList.get(r1.size() - 1).length - i27) + i18;
                }
                if (z16) {
                    this.currentChunkIndex = this.chunkList.size() - 1;
                    this.currentPosition = (int) j16;
                }
                this.size = (int) j16;
            }
            if (j16 < this.size) {
                int length2 = 0;
                for (int i29 = 0; i29 < this.chunkList.size(); i29++) {
                    length2 += this.chunkList.get(i29).length;
                    if (length2 >= j16) {
                        for (int size = this.chunkList.size() - 1; size > i29; size--) {
                            this.chunkList.remove(size);
                        }
                        int i36 = this.seekToPosition;
                        if (i36 != -1 && i36 > j16) {
                            this.seekToPosition = (int) j16;
                        } else if (this.currentPosition > j16) {
                            int i37 = (int) j16;
                            this.currentPosition = i37;
                            this.currentPositionInChunk = (i37 - length2) + this.chunkList.get(i29).length;
                            this.currentChunkIndex = i29;
                        }
                        this.size = (int) j16;
                    }
                }
            }
            return;
        }
        throw new RuntimeException("Maximal size of the byte array stream was reached by setSize(" + j16 + "). Maximal size is " + this.maxSize + " bytes");
    }

    public ByteArrayStream(int i16) {
        this(1024, i16);
    }

    public ByteArrayStream(int i16, int i17) {
        this.chunkList = new ArrayList();
        this.initialSize = i16;
        if (i17 < 0) {
            throw new IllegalStateException("Maximal size of the byte array stream should be >0");
        }
        if (i16 >= 0) {
            this.maxSize = i17;
            init();
            return;
        }
        throw new IllegalStateException("Initial size of the byte array stream should be >0");
    }
}
