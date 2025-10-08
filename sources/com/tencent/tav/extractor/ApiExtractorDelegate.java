package com.tencent.tav.extractor;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import com.tencent.tav.decoder.logger.Logger;
import java.io.IOException;
import java.nio.ByteBuffer;

/* loaded from: classes13.dex */
public class ApiExtractorDelegate implements IExtractorDelegate {
    private static final String TAG = "ApiAssetExtractorDelegate";
    private boolean released = false;
    private MediaExtractor mediaExtractor = new MediaExtractor();

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public synchronized boolean advance() {
        if (!this.released) {
            this.mediaExtractor.advance();
        }
        return false;
    }

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public synchronized long getSampleTime() {
        if (this.released) {
            return -1L;
        }
        return this.mediaExtractor.getSampleTime();
    }

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public synchronized int getSampleTrackIndex() {
        if (this.released) {
            return -1;
        }
        return this.mediaExtractor.getSampleTrackIndex();
    }

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public final synchronized int getTrackCount() {
        if (this.released) {
            return 0;
        }
        return this.mediaExtractor.getTrackCount();
    }

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public synchronized MediaFormat getTrackFormat(int i16) {
        return this.mediaExtractor.getTrackFormat(i16);
    }

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public boolean needMirror() {
        return true;
    }

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public synchronized int readSampleData(ByteBuffer byteBuffer, int i16) {
        if (this.released) {
            return -1;
        }
        return this.mediaExtractor.readSampleData(byteBuffer, i16);
    }

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public final synchronized void release() {
        this.mediaExtractor.release();
    }

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public synchronized void seekTo(long j16, int i16) {
        if (!this.released) {
            this.mediaExtractor.seekTo(j16, i16);
        }
    }

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public synchronized void selectTrack(int i16) {
        if (!this.released) {
            this.mediaExtractor.selectTrack(i16);
        }
    }

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public final synchronized void setDataSource(String str) {
        try {
            this.mediaExtractor.setDataSource(str);
        } catch (IOException e16) {
            Logger.e(TAG, "setDataSource", e16);
        }
    }

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public void setIsSoft(boolean z16) {
    }

    @Override // com.tencent.tav.extractor.IExtractorDelegate
    public synchronized void unselectTrack(int i16) {
        if (!this.released) {
            this.mediaExtractor.unselectTrack(i16);
        }
    }
}
