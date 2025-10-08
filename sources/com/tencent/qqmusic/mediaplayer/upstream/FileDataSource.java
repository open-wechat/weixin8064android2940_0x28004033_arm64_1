package com.tencent.qqmusic.mediaplayer.upstream;

import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.AudioRecognition;
import com.tencent.qqmusic.mediaplayer.util.StreamUtils;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes11.dex */
public class FileDataSource implements IDataSource {
    private long currentPosition;
    private RandomAccessFile file;
    private FileInputStream fileInputStream;
    private final String filePath;
    private boolean opened = false;
    private BufferedInputStream readingStream;

    public FileDataSource(String str) {
        this.filePath = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.opened) {
            FileInputStream fileInputStream = this.fileInputStream;
            if (fileInputStream != null) {
                fileInputStream.close();
            }
            BufferedInputStream bufferedInputStream = this.readingStream;
            if (bufferedInputStream != null) {
                bufferedInputStream.close();
            }
            RandomAccessFile randomAccessFile = this.file;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
            this.opened = false;
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public AudioFormat.AudioType getAudioType() {
        return AudioRecognition.recognitionAudioFormatExactly(this.filePath);
    }

    public String getFilePath() {
        return this.filePath;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public long getSize() {
        return this.file.length();
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public void open() {
        if (this.opened) {
            return;
        }
        this.opened = true;
        this.file = new RandomAccessFile(this.filePath, "r");
        this.fileInputStream = new FileInputStream(this.file.getFD());
        this.readingStream = new BufferedInputStream(this.fileInputStream);
        this.currentPosition = 0L;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public int readAt(long j16, byte[] bArr, int i16, int i17) throws IOException {
        long jSkipForBufferStream;
        long j17 = this.currentPosition;
        if (j17 != j16) {
            if (j17 > j16) {
                this.file.seek(j16);
                this.readingStream = new BufferedInputStream(this.fileInputStream);
                jSkipForBufferStream = j16;
            } else {
                jSkipForBufferStream = j17 + StreamUtils.skipForBufferStream(this.readingStream, j16 - j17);
            }
            if (jSkipForBufferStream != j16) {
                return -1;
            }
            this.currentPosition = j16;
        }
        int i18 = this.readingStream.read(bArr, i16, i17);
        if (i18 >= 0) {
            this.currentPosition += i18;
        }
        return i18;
    }

    public String toString() {
        return "(fd)" + this.filePath;
    }
}
