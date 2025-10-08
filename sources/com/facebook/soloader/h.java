package com.facebook.soloader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes11.dex */
public class h implements g {

    /* renamed from: d, reason: collision with root package name */
    public final File f25661d;

    /* renamed from: e, reason: collision with root package name */
    public FileInputStream f25662e;

    /* renamed from: f, reason: collision with root package name */
    public FileChannel f25663f;

    public h(File file) {
        this.f25661d = file;
        FileInputStream fileInputStream = new FileInputStream(file);
        this.f25662e = fileInputStream;
        this.f25663f = fileInputStream.getChannel();
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f25662e.close();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.f25663f.isOpen();
    }

    @Override // com.facebook.soloader.g
    public int p(ByteBuffer byteBuffer, long j16) {
        return this.f25663f.read(byteBuffer, j16);
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return this.f25663f.read(byteBuffer);
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        return this.f25663f.write(byteBuffer);
    }
}
