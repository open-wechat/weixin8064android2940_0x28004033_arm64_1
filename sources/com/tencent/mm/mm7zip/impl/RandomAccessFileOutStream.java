package com.tencent.mm.mm7zip.impl;

import com.tencent.mm.mm7zip.IOutStream;
import com.tencent.mm.mm7zip.SevenZipException;
import java.io.Closeable;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes11.dex */
public class RandomAccessFileOutStream implements IOutStream, Closeable {
    private final RandomAccessFile randomAccessFile;

    public RandomAccessFileOutStream(RandomAccessFile randomAccessFile) {
        this.randomAccessFile = randomAccessFile;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.randomAccessFile.close();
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

    @Override // com.tencent.mm.mm7zip.IOutStream
    public synchronized void setSize(long j16) {
        try {
            this.randomAccessFile.setLength(j16);
        } catch (IOException e16) {
            throw new SevenZipException("Error setting new length of the file", e16);
        }
    }

    @Override // com.tencent.mm.mm7zip.ISequentialOutStream
    public synchronized int write(byte[] bArr) {
        try {
            this.randomAccessFile.write(bArr);
        } catch (IOException e16) {
            throw new SevenZipException("Error reading random access file", e16);
        }
        return bArr.length;
    }
}
