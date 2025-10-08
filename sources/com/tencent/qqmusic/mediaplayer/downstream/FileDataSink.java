package com.tencent.qqmusic.mediaplayer.downstream;

import com.tencent.qqmusic.mediaplayer.util.Logger;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes11.dex */
public class FileDataSink implements IDataSink {
    private static final String TAG = "FileDataSink";
    private final String filePath;
    private RandomAccessFile randomAccessFile = null;
    private long currentPosition = 0;
    private boolean opened = false;

    public FileDataSink(String str) {
        this.filePath = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.opened) {
            this.randomAccessFile.close();
            this.currentPosition = 0L;
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.downstream.IDataSink
    public void open() {
        if (this.opened) {
            return;
        }
        this.randomAccessFile = new RandomAccessFile(this.filePath, "rw");
        this.currentPosition = 0L;
        this.opened = true;
    }

    @Override // com.tencent.qqmusic.mediaplayer.downstream.IDataSink
    public int write(long j16, byte[] bArr, int i16, int i17) throws IOException {
        if (this.randomAccessFile == null) {
            return 0;
        }
        if (this.currentPosition != j16) {
            Logger.d(TAG, "[write] seek to: " + j16);
            this.randomAccessFile.seek(j16);
            this.currentPosition = j16;
        }
        this.randomAccessFile.write(bArr, i16, i17);
        this.currentPosition += i17;
        return i17;
    }
}
