package com.tencent.qqmusic.mediaplayer.upstream;

import com.tencent.qqmusic.mediaplayer.AudioFormat;
import com.tencent.qqmusic.mediaplayer.formatdetector.FormatDetector;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes8.dex */
public class InputStreamDataSource implements IDataSource {
    private long currentPosition;
    private InputStream currentStream;
    private final InputStreamFactory factory;
    private long size;

    public interface InputStreamFactory {
        InputStream create();
    }

    public InputStreamDataSource(InputStreamFactory inputStreamFactory) {
        this.factory = inputStreamFactory;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this.currentStream;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public AudioFormat.AudioType getAudioType() {
        return FormatDetector.getAudioFormat((IDataSource) this, false);
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public long getSize() {
        return this.size;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public void open() throws IOException {
        InputStream inputStream = this.currentStream;
        if (inputStream != null) {
            inputStream.close();
        }
        this.currentStream = this.factory.create();
        this.size = r0.available();
        this.currentPosition = 0L;
    }

    @Override // com.tencent.qqmusic.mediaplayer.upstream.IDataSource
    public int readAt(long j16, byte[] bArr, int i16, int i17) throws IOException {
        long j17 = this.currentPosition;
        if (j16 < j17) {
            open();
            return readAt(j16, bArr, i16, i17);
        }
        if (j16 > j17) {
            long j18 = j16 - j17;
            while (true) {
                long jSkip = this.currentStream.skip(j18);
                j18 -= jSkip;
                if (j18 <= 0 && jSkip > 0) {
                    break;
                }
            }
            if (j18 < 0) {
                throw new IOException("skipped too much bytes");
            }
            this.currentPosition = j16;
        }
        int i18 = this.currentStream.read(bArr, i16, i17);
        if (i18 > 0) {
            this.currentPosition += i18;
        }
        return i18;
    }
}
