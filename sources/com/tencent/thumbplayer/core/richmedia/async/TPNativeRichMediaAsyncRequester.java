package com.tencent.thumbplayer.core.richmedia.async;

import android.content.Context;
import com.tencent.thumbplayer.core.common.TPGeneralError;
import com.tencent.thumbplayer.core.common.TPNativeLibraryLoader;
import com.tencent.thumbplayer.core.common.TPNativeLog;
import com.tencent.thumbplayer.core.richmedia.TPNativeRichMediaFeature;
import com.tencent.thumbplayer.core.richmedia.TPNativeTimeRange;

/* loaded from: classes15.dex */
public class TPNativeRichMediaAsyncRequester implements ITPNativeRichMediaAsyncRequester {
    private static final int REQUEST_ID_NATIVE_EXCEPTION_THROW = -100;
    private long mNativeContext = 0;

    public TPNativeRichMediaAsyncRequester(Context context) {
        TPNativeLibraryLoader.loadLibIfNeeded(context);
        try {
            if (_nativeSetup() == 0) {
            } else {
                throw new UnsupportedOperationException("failed to setup rich media");
            }
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, "Failed to create native rich media:" + th6.getMessage());
            throw new UnsupportedOperationException("failed to create rich media");
        }
    }

    private native void _cancelRequest(int i16);

    private native TPNativeRichMediaFeature[] _getFeatures();

    private native int _nativeSetup();

    private native int _prepareAsync();

    private native void _release();

    private native int _requestFeatureDataAsyncAtTimeMs(int i16, long j16);

    private native int _requestFeatureDataAsyncAtTimeMsArray(int i16, long[] jArr);

    private native int _requestFeatureDataAsyncAtTimeRange(int i16, TPNativeTimeRange tPNativeTimeRange);

    private native int _requestFeatureDataAsyncAtTimeRanges(int i16, TPNativeTimeRange[] tPNativeTimeRangeArr);

    private native void _setRequesterListener(ITPNativeRichMediaAsyncRequesterListener iTPNativeRichMediaAsyncRequesterListener);

    private native int _setRichMediaSource(String str);

    @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequester
    public void cancelRequest(int i16) {
        try {
            _cancelRequest(i16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
        }
    }

    @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequester
    public TPNativeRichMediaFeature[] getFeatures() {
        try {
            return _getFeatures();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return new TPNativeRichMediaFeature[0];
        }
    }

    @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequester
    public void prepareAsync() {
        int i_prepareAsync;
        try {
            i_prepareAsync = _prepareAsync();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            i_prepareAsync = TPGeneralError.FAILED;
        }
        if (i_prepareAsync == 0) {
            return;
        }
        throw new IllegalStateException("prepareAsync, ret=" + i_prepareAsync);
    }

    @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequester
    public void release() {
        try {
            _release();
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
        }
    }

    @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequester
    public int requestFeatureDataAsyncAtTimeMs(int i16, long j16) {
        try {
            return _requestFeatureDataAsyncAtTimeMs(i16, j16);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return -100;
        }
    }

    @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequester
    public int requestFeatureDataAsyncAtTimeMsArray(int i16, long[] jArr) {
        try {
            return _requestFeatureDataAsyncAtTimeMsArray(i16, jArr);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return -100;
        }
    }

    @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequester
    public int requestFeatureDataAsyncAtTimeRange(int i16, TPNativeTimeRange tPNativeTimeRange) {
        try {
            return _requestFeatureDataAsyncAtTimeRange(i16, tPNativeTimeRange);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return -100;
        }
    }

    @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequester
    public int requestFeatureDataAsyncAtTimeRanges(int i16, TPNativeTimeRange[] tPNativeTimeRangeArr) {
        try {
            return _requestFeatureDataAsyncAtTimeRanges(i16, tPNativeTimeRangeArr);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            return -100;
        }
    }

    @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequester
    public void setRequesterListener(ITPNativeRichMediaAsyncRequesterListener iTPNativeRichMediaAsyncRequesterListener) {
        try {
            _setRequesterListener(iTPNativeRichMediaAsyncRequesterListener);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
        }
    }

    @Override // com.tencent.thumbplayer.core.richmedia.async.ITPNativeRichMediaAsyncRequester
    public void setRichMediaSource(String str) {
        int i_setRichMediaSource;
        try {
            i_setRichMediaSource = _setRichMediaSource(str);
        } catch (Throwable th6) {
            TPNativeLog.printLog(4, th6.getMessage());
            i_setRichMediaSource = TPGeneralError.FAILED;
        }
        if (i_setRichMediaSource == 0) {
            return;
        }
        if (i_setRichMediaSource == 1000012) {
            throw new IllegalArgumentException("setRichMediaSource\uff0cinvalid argument, url=" + str);
        }
        throw new IllegalStateException("setRichMediaSource:" + i_setRichMediaSource);
    }
}
