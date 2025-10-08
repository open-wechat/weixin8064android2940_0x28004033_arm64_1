package com.tencent.mm.mm7zip.impl;

import com.tencent.mm.mm7zip.IInStream;
import com.tencent.mm.mm7zip.SevenZipException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes11.dex */
public class RandomAccessFileInStream implements IInStream {
    private final RandomAccessFile randomAccessFile;

    public RandomAccessFileInStream(RandomAccessFile randomAccessFile) {
        this.randomAccessFile = randomAccessFile;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.randomAccessFile.close();
    }

    @Override // com.tencent.mm.mm7zip.ISequentialInStream
    public synchronized int read(byte[] bArr) {
        try {
            int i16 = this.randomAccessFile.read(bArr);
            if (i16 == -1) {
                return 0;
            }
            return i16;
        } catch (IOException e16) {
            throw new SevenZipException("Error reading random access file", e16);
        }
    }

    @Override // com.tencent.mm.mm7zip.ISeekableStream
    public synchronized long seek(long j16, int i16) {
        try {
            if (i16 == 0) {
                this.randomAccessFile.seek(j16);
            } else if (i16 == 1) {
                RandomAccessFile randomAccessFile = this.randomAccessFile;
                randomAccessFile.seek(randomAccessFile.getFilePointer() + j16);
            } else {
                if (i16 != 2) {
                    throw new RuntimeException("Seek: unknown origin: " + i16);
                }
                RandomAccessFile randomAccessFile2 = this.randomAccessFile;
                randomAccessFile2.seek(randomAccessFile2.length() + j16);
            }
        } catch (IOException e16) {
            throw new SevenZipException("Error while seek operation", e16);
        }
        return this.randomAccessFile.getFilePointer();
    }
}
