package com.facebook.soloader;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public class i implements g {

    /* renamed from: d, reason: collision with root package name */
    public InputStream f25665d;

    /* renamed from: e, reason: collision with root package name */
    public final ZipEntry f25666e;

    /* renamed from: f, reason: collision with root package name */
    public final ZipFile f25667f;

    /* renamed from: g, reason: collision with root package name */
    public final long f25668g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f25669h = true;

    /* renamed from: i, reason: collision with root package name */
    public long f25670i = 0;

    public i(ZipFile zipFile, ZipEntry zipEntry) throws IOException {
        this.f25667f = zipFile;
        this.f25666e = zipEntry;
        this.f25668g = zipEntry.getSize();
        InputStream inputStream = zipFile.getInputStream(zipEntry);
        this.f25665d = inputStream;
        if (inputStream != null) {
            return;
        }
        throw new IOException(zipEntry.getName() + "'s InputStream is null");
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.f25665d;
        if (inputStream != null) {
            inputStream.close();
            this.f25669h = false;
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f25669h;
    }

    @Override // com.facebook.soloader.g
    public int p(ByteBuffer byteBuffer, long j16) throws IOException {
        if (this.f25665d == null) {
            throw new IOException("InputStream is null");
        }
        int iRemaining = byteBuffer.remaining();
        long j17 = this.f25668g;
        long j18 = j17 - j16;
        if (j18 <= 0) {
            return -1;
        }
        int i16 = (int) j18;
        if (iRemaining > i16) {
            iRemaining = i16;
        }
        InputStream inputStream = this.f25665d;
        ZipEntry zipEntry = this.f25666e;
        if (inputStream == null) {
            throw new IOException(zipEntry.getName() + "'s InputStream is null");
        }
        long j19 = this.f25670i;
        if (j16 != j19) {
            if (j16 > j17) {
                j16 = j17;
            }
            if (j16 >= j19) {
                inputStream.skip(j16 - j19);
            } else {
                inputStream.close();
                InputStream inputStream2 = this.f25667f.getInputStream(zipEntry);
                this.f25665d = inputStream2;
                if (inputStream2 == null) {
                    throw new IOException(zipEntry.getName() + "'s InputStream is null");
                }
                inputStream2.skip(j16);
            }
            this.f25670i = j16;
        }
        if (byteBuffer.hasArray()) {
            this.f25665d.read(byteBuffer.array(), 0, iRemaining);
            byteBuffer.position(byteBuffer.position() + iRemaining);
        } else {
            byte[] bArr = new byte[iRemaining];
            this.f25665d.read(bArr, 0, iRemaining);
            byteBuffer.put(bArr, 0, iRemaining);
        }
        this.f25670i += iRemaining;
        return iRemaining;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return p(byteBuffer, this.f25670i);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException("ElfZipFileChannel doesn't support write");
    }
}
