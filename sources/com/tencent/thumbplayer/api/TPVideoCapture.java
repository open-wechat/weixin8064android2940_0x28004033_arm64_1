package com.tencent.thumbplayer.api;

import android.graphics.Bitmap;
import android.util.Log;
import com.tencent.thumbplayer.caputure.TPCaptureUtils;
import com.tencent.thumbplayer.core.common.TPVideoFrame;
import com.tencent.thumbplayer.core.imagegenerator.ITPImageGeneratorCallback;
import com.tencent.thumbplayer.core.imagegenerator.TPImageGenerator;
import com.tencent.thumbplayer.core.imagegenerator.TPImageGeneratorParams;
import com.tencent.thumbplayer.utils.TPLogUtil;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes15.dex */
public class TPVideoCapture implements ITPImageGeneratorCallback {
    private static final String TAG = "TPThumbPlayer[TPVideoCapture.java]";
    private TPImageGenerator mTpImageGenerator;
    private int mWidth = 0;
    private int mHeight = 0;
    private long mRequestedTimeMsToleranceBefore = 0;
    private long mRequestedTimeMsToleranceAfter = 0;
    private long mOpaque = 0;
    private Map<String, TPVideoCaptureCallBack> mCallBackMap = new HashMap();

    public interface TPVideoCaptureCallBack {
        void onCaptureError(int i16);

        void onCaptureSuccess(Bitmap[] bitmapArr);
    }

    public TPVideoCapture(String str) {
        this.mTpImageGenerator = new TPImageGenerator(str, this);
        try {
            this.mTpImageGenerator.init();
        } catch (Exception e16) {
            TPLogUtil.e(TAG, "init: " + Log.getStackTraceString(e16));
        }
    }

    private String generateOpaqueKey(long j16, long j17) {
        return "opaque_" + j16 + "time_" + j17;
    }

    private TPImageGeneratorParams getParameters() {
        TPImageGeneratorParams tPImageGeneratorParams = new TPImageGeneratorParams();
        tPImageGeneratorParams.format = 37;
        tPImageGeneratorParams.width = this.mWidth;
        tPImageGeneratorParams.height = this.mHeight;
        tPImageGeneratorParams.requestedTimeMsToleranceAfter = this.mRequestedTimeMsToleranceAfter;
        tPImageGeneratorParams.requestedTimeMsToleranceBefore = this.mRequestedTimeMsToleranceBefore;
        return tPImageGeneratorParams;
    }

    public void generateImageAsyncAtTime(long j16, TPVideoCaptureCallBack tPVideoCaptureCallBack) {
        long j17 = this.mOpaque + 1;
        this.mOpaque = j17;
        this.mCallBackMap.put(generateOpaqueKey(j17, j16), tPVideoCaptureCallBack);
        try {
            this.mTpImageGenerator.generateImageAsyncAtTime(j16, this.mOpaque, getParameters());
        } catch (Exception e16) {
            TPLogUtil.e(TAG, "generateImageAsyncAtTime: " + Log.getStackTraceString(e16));
        }
    }

    public void generateImagesAsyncForTimes(long[] jArr, TPVideoCaptureCallBack tPVideoCaptureCallBack) {
        this.mOpaque++;
        for (long j16 : jArr) {
            this.mCallBackMap.put(generateOpaqueKey(this.mOpaque, j16), tPVideoCaptureCallBack);
        }
        try {
            this.mTpImageGenerator.generateImagesAsyncForTimes(jArr, this.mOpaque, getParameters());
        } catch (Exception e16) {
            TPLogUtil.e(TAG, "generateImagesAsyncForTimes: " + Log.getStackTraceString(e16));
        }
    }

    @Override // com.tencent.thumbplayer.core.imagegenerator.ITPImageGeneratorCallback
    public void onImageGenerationCompleted(int i16, long j16, long j17, long j18, TPVideoFrame tPVideoFrame) {
        TPVideoCaptureCallBack tPVideoCaptureCallBack = this.mCallBackMap.get(generateOpaqueKey(j18, j16));
        if (tPVideoCaptureCallBack != null) {
            if (i16 != 0 || tPVideoFrame == null) {
                tPVideoCaptureCallBack.onCaptureError(i16);
            } else {
                tPVideoCaptureCallBack.onCaptureSuccess(TPCaptureUtils.frame2Bitmaps(tPVideoFrame));
            }
        }
        this.mCallBackMap.remove(generateOpaqueKey(j18, j16));
    }

    public void release() {
        try {
            this.mTpImageGenerator.cancelAllImageGenerations();
            this.mTpImageGenerator.unInit();
        } catch (Exception e16) {
            TPLogUtil.e(TAG, "release: " + Log.getStackTraceString(e16));
        }
        this.mCallBackMap.clear();
        this.mTpImageGenerator = null;
    }

    public void setSize(int i16, int i17) {
        if (i16 < 0 || i17 < 0) {
            throw new IllegalArgumentException("Size is illegal");
        }
        this.mWidth = i16;
        this.mHeight = i17;
    }

    public void setTimeMsTolerance(long j16, long j17) {
        if (j16 > j17) {
            throw new IllegalArgumentException("Tolerance is illegal");
        }
        this.mRequestedTimeMsToleranceBefore = j16;
        this.mRequestedTimeMsToleranceAfter = j17;
    }
}
