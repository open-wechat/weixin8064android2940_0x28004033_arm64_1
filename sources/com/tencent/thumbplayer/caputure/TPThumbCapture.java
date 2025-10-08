package com.tencent.thumbplayer.caputure;

import android.graphics.Bitmap;
import android.util.Log;
import com.tencent.thumbplayer.adapter.player.ITPCapture;
import com.tencent.thumbplayer.api.TPCaptureCallBack;
import com.tencent.thumbplayer.core.common.TPGeneralError;
import com.tencent.thumbplayer.core.common.TPVideoFrame;
import com.tencent.thumbplayer.core.imagegenerator.ITPImageGeneratorCallback;
import com.tencent.thumbplayer.core.imagegenerator.TPImageGenerator;
import com.tencent.thumbplayer.core.imagegenerator.TPImageGeneratorParams;
import com.tencent.thumbplayer.utils.TPLogUtil;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes15.dex */
public class TPThumbCapture implements ITPCapture, ITPImageGeneratorCallback {
    private static final String TAG = "TPThumbPlayer[TPThumbCapture.java]";
    private Map<Long, TPCaptureCallBack> mCallBackMap;
    private TPImageGenerator mImageGenerator;
    private long mOpaque;

    public TPThumbCapture(String str) {
        this.mOpaque = 0L;
        this.mImageGenerator = new TPImageGenerator(str, this);
        this.mCallBackMap = new HashMap();
        try {
            this.mImageGenerator.init();
        } catch (Exception e16) {
            TPLogUtil.e(TAG, "init: " + Log.getStackTraceString(e16));
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPCapture
    public void generateImageAsyncAtTime(long j16, TPImageGeneratorParams tPImageGeneratorParams, TPCaptureCallBack tPCaptureCallBack) {
        if (tPImageGeneratorParams == null) {
            tPImageGeneratorParams = new TPImageGeneratorParams();
            tPImageGeneratorParams.format = 37;
        }
        TPImageGeneratorParams tPImageGeneratorParams2 = tPImageGeneratorParams;
        long j17 = this.mOpaque + 1;
        this.mOpaque = j17;
        this.mCallBackMap.put(Long.valueOf(j17), tPCaptureCallBack);
        try {
            this.mImageGenerator.generateImageAsyncAtTime(j16, this.mOpaque, tPImageGeneratorParams2);
        } catch (Exception e16) {
            TPLogUtil.e(TAG, "generateImageAsyncAtTime: " + Log.getStackTraceString(e16));
        }
    }

    @Override // com.tencent.thumbplayer.core.imagegenerator.ITPImageGeneratorCallback
    public void onImageGenerationCompleted(int i16, long j16, long j17, long j18, TPVideoFrame tPVideoFrame) {
        TPCaptureCallBack tPCaptureCallBack = this.mCallBackMap.get(Long.valueOf(j18));
        if (tPCaptureCallBack != null) {
            if (i16 != 0 || tPVideoFrame == null) {
                tPCaptureCallBack.onCaptureVideoFailed(i16);
            } else {
                Bitmap bitmapFrame2Bitmap = TPCaptureUtils.frame2Bitmap(tPVideoFrame);
                if (bitmapFrame2Bitmap != null) {
                    tPCaptureCallBack.onCaptureVideoSuccess(bitmapFrame2Bitmap);
                } else {
                    tPCaptureCallBack.onCaptureVideoFailed(TPGeneralError.FAILED);
                }
            }
        }
        this.mCallBackMap.remove(Long.valueOf(j18));
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPCapture
    public void release() {
        try {
            this.mImageGenerator.cancelAllImageGenerations();
            this.mImageGenerator.unInit();
        } catch (Exception e16) {
            TPLogUtil.e(TAG, "release: " + Log.getStackTraceString(e16));
        }
        this.mCallBackMap.clear();
        this.mImageGenerator = null;
    }

    public TPThumbCapture(int i16) {
        this(i16, 0L, 0L);
    }

    public TPThumbCapture(int i16, long j16, long j17) {
        this.mOpaque = 0L;
        this.mImageGenerator = new TPImageGenerator(i16, j16, j17, this);
        this.mCallBackMap = new HashMap();
        try {
            this.mImageGenerator.init();
        } catch (Exception e16) {
            TPLogUtil.e(TAG, "init: " + Log.getStackTraceString(e16));
        }
    }
}
