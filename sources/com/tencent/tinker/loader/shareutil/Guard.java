package com.tencent.tinker.loader.shareutil;

import com.tencent.wcdb.core.Database;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;

/* loaded from: classes11.dex */
public class Guard implements Closeable {
    private static final int CLEANING_FLAG = 1;
    private final FileLock mLock;
    private final Closeable mStream;

    private Guard(Closeable closeable, FileLock fileLock) {
        if (closeable == null) {
            throw new IllegalArgumentException("stream should not be null");
        }
        if (fileLock == null) {
            throw new IllegalArgumentException("lock should not be null");
        }
        this.mStream = closeable;
        this.mLock = fileLock;
    }

    public static Guard acquireClean(File file) throws IOException {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                FileLock fileLockTryLock = fileOutputStream.getChannel().tryLock();
                if (fileLockTryLock == null) {
                    closeSilence(fileOutputStream);
                    return null;
                }
                try {
                    fileOutputStream.write(1);
                    return new Guard(fileOutputStream, fileLockTryLock);
                } catch (IOException unused) {
                    releaseSilence(fileLockTryLock);
                    closeSilence(fileOutputStream);
                    return null;
                }
            } catch (IOException unused2) {
                closeSilence(fileOutputStream);
                return null;
            } catch (OverlappingFileLockException unused3) {
                closeSilence(fileOutputStream);
                return null;
            }
        } catch (IOException unused4) {
        }
    }

    public static Guard acquireUse(File file) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                FileLock fileLockTryLock = fileInputStream.getChannel().tryLock(0L, Database.DictDefaultMatchValue, true);
                if (fileLockTryLock == null) {
                    closeSilence(fileInputStream);
                    return null;
                }
                try {
                    if (fileInputStream.read() != 1) {
                        return new Guard(fileInputStream, fileLockTryLock);
                    }
                    releaseSilence(fileLockTryLock);
                    closeSilence(fileInputStream);
                    return null;
                } catch (IOException unused) {
                    releaseSilence(fileLockTryLock);
                    closeSilence(fileInputStream);
                    return null;
                }
            } catch (IOException unused2) {
                closeSilence(fileInputStream);
                return null;
            } catch (OverlappingFileLockException unused3) {
                closeSilence(fileInputStream);
                return null;
            }
        } catch (IOException unused4) {
        }
    }

    private static void closeSilence(Closeable closeable) throws IOException {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    private static void releaseSilence(FileLock fileLock) throws IOException {
        if (fileLock == null) {
            return;
        }
        try {
            fileLock.release();
        } catch (IOException unused) {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        releaseSilence(this.mLock);
        closeSilence(this.mStream);
    }
}
