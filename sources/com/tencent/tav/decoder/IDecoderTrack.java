package com.tencent.tav.decoder;

import android.view.Surface;
import com.tencent.tav.coremedia.CMSampleBuffer;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.IDecoder;
import com.tencent.tav.report.AverageTimeReporter;
import java.util.List;

/* loaded from: classes13.dex */
public interface IDecoderTrack {

    public interface SurfaceCreator {
        Surface createOutputSurface(int i16, int i17, int i18);

        void free(Surface surface);

        void release();

        VideoTexture videoTextureForSurface(Surface surface);
    }

    void asyncReadNextSample(CMTime cMTime);

    void clipRangeAndClearRange(CMTimeRange cMTimeRange);

    CMTime getCurrentSampleTime();

    AverageTimeReporter getDecodePerformance();

    CMTime getDuration();

    CMTime getFrameDuration();

    int getFrameRate();

    long getLaggingTime();

    int getTrackId();

    CMSampleBuffer readSample();

    CMSampleBuffer readSample(CMTime cMTime);

    void release();

    CMSampleBuffer seekTo(CMTime cMTime, boolean z16, boolean z17);

    void setDecodeType(IDecoder.DecodeType decodeType);

    void setFrameRate(int i16);

    void setTrackSegments(List<DecoderTrackSegment> list);

    void setVolume(float f16);

    void start();

    void start(SurfaceCreator surfaceCreator);

    void start(SurfaceCreator surfaceCreator, CMTimeRange cMTimeRange);
}
