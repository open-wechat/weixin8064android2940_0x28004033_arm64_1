package com.tencent.tinker.loader.shareutil;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* loaded from: classes11.dex */
public class ShareFileLockHelper implements Closeable {
    public static final int LOCK_WAIT_EACH_TIME = 10;
    public static final int MAX_LOCK_ATTEMPTS = 3;
    private static final String TAG = "Tinker.FileLockHelper";
    private final FileLock fileLock;
    private final FileOutputStream outputStream;

    private ShareFileLockHelper(File file) throws InterruptedException, IOException {
        this.outputStream = new FileOutputStream(file);
        FileLock fileLockLock = null;
        int i16 = 0;
        Exception e16 = null;
        while (i16 < 3) {
            i16++;
            try {
                fileLockLock = this.outputStream.getChannel().lock();
                if (fileLockLock != null) {
                    break;
                }
            } catch (Exception e17) {
                e16 = e17;
                ShareTinkerLog.e(TAG, "getInfoLock Thread failed time:10", new Object[0]);
            }
            try {
                Thread.sleep(10L);
            } catch (Exception e18) {
                ShareTinkerLog.e(TAG, "getInfoLock Thread sleep exception", e18);
            }
        }
        if (fileLockLock != null) {
            this.fileLock = fileLockLock;
        } else {
            throw new IOException("Tinker Exception:FileLockHelper lock file failed: " + file.getAbsolutePath(), e16);
        }
    }

    public static ShareFileLockHelper getFileLock(File file) {
        return new ShareFileLockHelper(file);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            FileLock fileLock = this.fileLock;
            if (fileLock != null) {
                fileLock.release();
            }
        } finally {
            FileOutputStream fileOutputStream = this.outputStream;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        }
    }
}
