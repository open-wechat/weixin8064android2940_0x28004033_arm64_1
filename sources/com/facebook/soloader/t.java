package com.facebook.soloader;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* loaded from: classes11.dex */
public final class t implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final FileOutputStream f25690d;

    /* renamed from: e, reason: collision with root package name */
    public final FileLock f25691e;

    public t(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.f25690d = fileOutputStream;
        try {
            FileLock fileLockLock = fileOutputStream.getChannel().lock();
            if (fileLockLock == null) {
                fileOutputStream.close();
            }
            this.f25691e = fileLockLock;
        } catch (Throwable th6) {
            this.f25690d.close();
            throw th6;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        FileOutputStream fileOutputStream = this.f25690d;
        try {
            FileLock fileLock = this.f25691e;
            if (fileLock != null) {
                fileLock.release();
            }
        } finally {
            fileOutputStream.close();
        }
    }
}
