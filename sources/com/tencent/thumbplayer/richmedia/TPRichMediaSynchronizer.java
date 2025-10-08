package com.tencent.thumbplayer.richmedia;

import android.content.Context;
import com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizerListener;
import com.tencent.thumbplayer.api.richmedia.TPRichMediaFeature;
import com.tencent.thumbplayer.api.richmedia.TPRichMediaFeatureData;
import com.tencent.thumbplayer.api.richmedia.TPRichMediaRequestExtraInfo;
import com.tencent.thumbplayer.core.richmedia.ITPNativeRichMediaInnerProcessorCallback;
import com.tencent.thumbplayer.core.richmedia.ITPNativeRichMediaProcessor;
import com.tencent.thumbplayer.core.richmedia.ITPNativeRichMediaProcessorCallback;
import com.tencent.thumbplayer.core.richmedia.TPNativeRichMediaFeature;
import com.tencent.thumbplayer.core.richmedia.TPNativeRichMediaFeatureData;
import com.tencent.thumbplayer.core.richmedia.TPNativeRichMediaProcessor;
import com.tencent.thumbplayer.core.richmedia.TPNativeRichMediaRequestExtraInfo;
import com.tencent.thumbplayer.richmedia.ITPInnerRichMediaSynchronizer;
import com.tencent.thumbplayer.richmedia.plugins.TPRichMediaSynchronizerReportPlugin;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import com.tencent.thumbplayer.tplayer.plugins.TPPluginManager;

/* loaded from: classes15.dex */
public class TPRichMediaSynchronizer implements ITPInnerRichMediaSynchronizer {
    private TPRichMediaInnerProcessCallback mInnerProcessCallback;
    private ITPNativeRichMediaProcessor mNativeRichMediaProcessor;
    private TPRichMediaProcessCallback mProcessCallback;
    private TPPluginManager mTPPluginManager;

    public class TPRichMediaInnerProcessCallback implements ITPNativeRichMediaInnerProcessorCallback {
        private ITPInnerRichMediaSynchronizer.ITPRichMediaInnerSynchronizerListener mInnerSynchronizerListener;

        public TPRichMediaInnerProcessCallback() {
        }

        @Override // com.tencent.thumbplayer.core.richmedia.ITPNativeRichMediaInnerProcessorCallback
        public long onGetCurrentPositionMs(ITPNativeRichMediaProcessor iTPNativeRichMediaProcessor) {
            ITPInnerRichMediaSynchronizer.ITPRichMediaInnerSynchronizerListener iTPRichMediaInnerSynchronizerListener = this.mInnerSynchronizerListener;
            if (iTPRichMediaInnerSynchronizerListener == null) {
                return -1L;
            }
            long jOnGetCurrentPositionMs = iTPRichMediaInnerSynchronizerListener.onGetCurrentPositionMs(TPRichMediaSynchronizer.this);
            TPRichMediaSynchronizer.this.pushEvent(311, (int) jOnGetCurrentPositionMs, 0, null, null);
            return jOnGetCurrentPositionMs;
        }

        public void setInnerSynchronizerListener(ITPInnerRichMediaSynchronizer.ITPRichMediaInnerSynchronizerListener iTPRichMediaInnerSynchronizerListener) {
            this.mInnerSynchronizerListener = iTPRichMediaInnerSynchronizerListener;
        }
    }

    public class TPRichMediaProcessCallback implements ITPNativeRichMediaProcessorCallback {
        private ITPRichMediaSynchronizerListener mSynchronizerListener;

        public TPRichMediaProcessCallback() {
        }

        @Override // com.tencent.thumbplayer.core.richmedia.ITPNativeRichMediaProcessorCallback
        public void onDeselectFeatureSuccess(ITPNativeRichMediaProcessor iTPNativeRichMediaProcessor, int i16) {
            TPRichMediaSynchronizer.this.pushEvent(305, i16, 0, null, null);
            ITPRichMediaSynchronizerListener iTPRichMediaSynchronizerListener = this.mSynchronizerListener;
            if (iTPRichMediaSynchronizerListener != null) {
                iTPRichMediaSynchronizerListener.onDeselectFeatureSuccess(TPRichMediaSynchronizer.this, i16);
            }
        }

        @Override // com.tencent.thumbplayer.core.richmedia.ITPNativeRichMediaProcessorCallback
        public void onRichMediaError(ITPNativeRichMediaProcessor iTPNativeRichMediaProcessor, int i16) {
            TPRichMediaSynchronizer.this.pushEvent(ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR, i16, 0, null, null);
            ITPRichMediaSynchronizerListener iTPRichMediaSynchronizerListener = this.mSynchronizerListener;
            if (iTPRichMediaSynchronizerListener != null) {
                iTPRichMediaSynchronizerListener.onRichMediaError(TPRichMediaSynchronizer.this, i16);
            }
        }

        @Override // com.tencent.thumbplayer.core.richmedia.ITPNativeRichMediaProcessorCallback
        public void onRichMediaFeatureData(ITPNativeRichMediaProcessor iTPNativeRichMediaProcessor, int i16, TPNativeRichMediaFeatureData tPNativeRichMediaFeatureData) {
            ITPRichMediaSynchronizerListener iTPRichMediaSynchronizerListener = this.mSynchronizerListener;
            if (iTPRichMediaSynchronizerListener != null) {
                iTPRichMediaSynchronizerListener.onRichMediaFeatureData(TPRichMediaSynchronizer.this, i16, new TPRichMediaFeatureData(tPNativeRichMediaFeatureData));
            }
        }

        @Override // com.tencent.thumbplayer.core.richmedia.ITPNativeRichMediaProcessorCallback
        public void onRichMediaFeatureFailure(ITPNativeRichMediaProcessor iTPNativeRichMediaProcessor, int i16, int i17) {
            TPRichMediaSynchronizer.this.pushEvent(310, i16, i17, null, null);
            ITPRichMediaSynchronizerListener iTPRichMediaSynchronizerListener = this.mSynchronizerListener;
            if (iTPRichMediaSynchronizerListener != null) {
                iTPRichMediaSynchronizerListener.onRichMediaFeatureFailure(TPRichMediaSynchronizer.this, i16, i17);
            }
        }

        @Override // com.tencent.thumbplayer.core.richmedia.ITPNativeRichMediaProcessorCallback
        public void onRichMediaInfo(ITPNativeRichMediaProcessor iTPNativeRichMediaProcessor, int i16, long j16, long j17, long j18, Object obj) {
            ITPRichMediaSynchronizerListener iTPRichMediaSynchronizerListener = this.mSynchronizerListener;
            if (iTPRichMediaSynchronizerListener != null) {
                iTPRichMediaSynchronizerListener.onRichMediaInfo(TPRichMediaSynchronizer.this, i16, j16, j17, j18, obj);
            }
        }

        @Override // com.tencent.thumbplayer.core.richmedia.ITPNativeRichMediaProcessorCallback
        public void onRichMediaPrepared(ITPNativeRichMediaProcessor iTPNativeRichMediaProcessor) {
            TPRichMediaSynchronizer.this.pushEvent(301, 0, 0, null, TPRichMediaSynchronizer.this.getFeatures());
            ITPRichMediaSynchronizerListener iTPRichMediaSynchronizerListener = this.mSynchronizerListener;
            if (iTPRichMediaSynchronizerListener != null) {
                iTPRichMediaSynchronizerListener.onRichMediaPrepared(TPRichMediaSynchronizer.this);
            }
        }

        @Override // com.tencent.thumbplayer.core.richmedia.ITPNativeRichMediaProcessorCallback
        public void onSelectFeatureSuccess(ITPNativeRichMediaProcessor iTPNativeRichMediaProcessor, int i16) {
            TPRichMediaSynchronizer.this.pushEvent(303, i16, 0, null, null);
            ITPRichMediaSynchronizerListener iTPRichMediaSynchronizerListener = this.mSynchronizerListener;
            if (iTPRichMediaSynchronizerListener != null) {
                iTPRichMediaSynchronizerListener.onSelectFeatureSuccess(TPRichMediaSynchronizer.this, i16);
            }
        }

        public void setSynchronizerListener(ITPRichMediaSynchronizerListener iTPRichMediaSynchronizerListener) {
            this.mSynchronizerListener = iTPRichMediaSynchronizerListener;
        }
    }

    public TPRichMediaSynchronizer(Context context) {
        this.mNativeRichMediaProcessor = new TPNativeRichMediaProcessor(context);
        TPRichMediaInnerProcessCallback tPRichMediaInnerProcessCallback = new TPRichMediaInnerProcessCallback();
        this.mInnerProcessCallback = tPRichMediaInnerProcessCallback;
        this.mNativeRichMediaProcessor.setInnerProcessorCallback(tPRichMediaInnerProcessCallback);
        TPRichMediaProcessCallback tPRichMediaProcessCallback = new TPRichMediaProcessCallback();
        this.mProcessCallback = tPRichMediaProcessCallback;
        this.mNativeRichMediaProcessor.setProcessorCallback(tPRichMediaProcessCallback);
        TPPluginManager tPPluginManager = new TPPluginManager();
        this.mTPPluginManager = tPPluginManager;
        tPPluginManager.addPlugin(new TPRichMediaSynchronizerReportPlugin());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushEvent(int i16, int i17, int i18, String str, Object obj) {
        this.mTPPluginManager.onEvent(i16, i17, i18, str, obj);
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizer
    public void deselectFeatureAsync(int i16) {
        this.mNativeRichMediaProcessor.deselectFeatureAsync(i16);
        pushEvent(304, i16, 0, null, null);
    }

    public void finalize() throws Throwable {
        this.mNativeRichMediaProcessor.setInnerProcessorCallback(null);
        this.mNativeRichMediaProcessor.setProcessorCallback(null);
        this.mNativeRichMediaProcessor.release();
        this.mProcessCallback.setSynchronizerListener(null);
        this.mInnerProcessCallback.setInnerSynchronizerListener(null);
        super.finalize();
    }

    @Override // com.tencent.thumbplayer.richmedia.ITPInnerRichMediaSynchronizer
    public TPRichMediaFeatureData getCurrentPositionMsFeatureData(long j16, int[] iArr) {
        return new TPRichMediaFeatureData(this.mNativeRichMediaProcessor.getCurrentPositionMsFeatureData(j16, iArr));
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizer
    public TPRichMediaFeature[] getFeatures() {
        TPNativeRichMediaFeature tPNativeRichMediaFeature;
        TPNativeRichMediaFeature[] features = this.mNativeRichMediaProcessor.getFeatures();
        if (features == null) {
            return new TPRichMediaFeature[0];
        }
        TPRichMediaFeature[] tPRichMediaFeatureArr = new TPRichMediaFeature[features.length];
        for (int i16 = 0; i16 < features.length && (tPNativeRichMediaFeature = features[i16]) != null; i16++) {
            tPRichMediaFeatureArr[i16] = new TPRichMediaFeature(tPNativeRichMediaFeature);
        }
        return tPRichMediaFeatureArr;
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizer
    public void prepareAsync() {
        this.mNativeRichMediaProcessor.prepareAsync();
        pushEvent(300, 0, 0, null, null);
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizer
    public void release() {
        this.mNativeRichMediaProcessor.setInnerProcessorCallback(null);
        this.mNativeRichMediaProcessor.setProcessorCallback(null);
        this.mNativeRichMediaProcessor.release();
        this.mProcessCallback.setSynchronizerListener(null);
        this.mInnerProcessCallback.setInnerSynchronizerListener(null);
        pushEvent(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE, 0, 0, null, null);
        this.mTPPluginManager.release();
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizer
    public void reset() {
        this.mNativeRichMediaProcessor.reset();
        pushEvent(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RESET, 0, 0, null, null);
    }

    @Override // com.tencent.thumbplayer.richmedia.ITPInnerRichMediaSynchronizer
    public void seek(long j16) {
        this.mNativeRichMediaProcessor.seek(j16);
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizer
    public void selectFeatureAsync(int i16, TPRichMediaRequestExtraInfo tPRichMediaRequestExtraInfo) {
        TPNativeRichMediaRequestExtraInfo tPNativeRichMediaRequestExtraInfo = new TPNativeRichMediaRequestExtraInfo();
        tPNativeRichMediaRequestExtraInfo.setActOnOptional(tPRichMediaRequestExtraInfo.getActOnOption());
        this.mNativeRichMediaProcessor.selectFeatureAsync(i16, tPNativeRichMediaRequestExtraInfo);
        pushEvent(302, i16, 0, null, null);
    }

    @Override // com.tencent.thumbplayer.richmedia.ITPInnerRichMediaSynchronizer
    public void setInnerListener(ITPInnerRichMediaSynchronizer.ITPRichMediaInnerSynchronizerListener iTPRichMediaInnerSynchronizerListener) {
        this.mInnerProcessCallback.setInnerSynchronizerListener(iTPRichMediaInnerSynchronizerListener);
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizer
    public void setListener(ITPRichMediaSynchronizerListener iTPRichMediaSynchronizerListener) {
        this.mProcessCallback.setSynchronizerListener(iTPRichMediaSynchronizerListener);
    }

    @Override // com.tencent.thumbplayer.richmedia.ITPInnerRichMediaSynchronizer
    public void setPlaybackRate(float f16) {
        this.mNativeRichMediaProcessor.setPlaybackRate(f16);
    }

    @Override // com.tencent.thumbplayer.api.richmedia.ITPRichMediaSynchronizer
    public void setRichMediaSource(String str) {
        this.mNativeRichMediaProcessor.setRichMediaSource(str);
        pushEvent(ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL, 0, 0, str, null);
    }
}
