package com.tencent.thumbplayer.caputure;

import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import com.tencent.thumbplayer.adapter.player.ITPCapture;
import com.tencent.thumbplayer.api.TPCaptureCallBack;
import com.tencent.thumbplayer.caputure.TPSysPlayerImageCapture;
import com.tencent.thumbplayer.core.imagegenerator.TPImageGeneratorParams;
import java.io.FileDescriptor;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes15.dex */
public class TPSystemCapture implements ITPCapture, TPSysPlayerImageCapture.CaptureMediaImageListener {
    private AssetFileDescriptor mAssetFileDescriptor;
    private Map<Integer, TPCaptureCallBack> mCallBackMap = new HashMap();
    private FileDescriptor mFileDescriptor;
    private String mUrl;

    public TPSystemCapture(String str) {
        this.mUrl = str;
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPCapture
    public void generateImageAsyncAtTime(long j16, TPImageGeneratorParams tPImageGeneratorParams, TPCaptureCallBack tPCaptureCallBack) {
        TPSysPlayerImageCapture.TPSysImageCaptureParams tPSysImageCaptureParams = new TPSysPlayerImageCapture.TPSysImageCaptureParams();
        tPSysImageCaptureParams.url = this.mUrl;
        tPSysImageCaptureParams.fileDescriptor = this.mFileDescriptor;
        tPSysImageCaptureParams.assetFileDescriptor = this.mAssetFileDescriptor;
        tPSysImageCaptureParams.positionMs = j16;
        tPSysImageCaptureParams.width = tPImageGeneratorParams.width;
        tPSysImageCaptureParams.height = tPImageGeneratorParams.height;
        this.mCallBackMap.put(Integer.valueOf(TPSysPlayerImageCapture.GetImageCaptureInstance().captureImageWithPosition(tPSysImageCaptureParams, this)), tPCaptureCallBack);
    }

    @Override // com.tencent.thumbplayer.caputure.TPSysPlayerImageCapture.CaptureMediaImageListener
    public void onCaptureFailed(int i16, int i17) {
        TPCaptureCallBack tPCaptureCallBack = this.mCallBackMap.get(Integer.valueOf(i16));
        if (tPCaptureCallBack != null) {
            tPCaptureCallBack.onCaptureVideoFailed(i17);
        }
    }

    @Override // com.tencent.thumbplayer.caputure.TPSysPlayerImageCapture.CaptureMediaImageListener
    public void onCaptureSucceed(int i16, long j16, int i17, int i18, Bitmap bitmap, long j17) {
        TPCaptureCallBack tPCaptureCallBack = this.mCallBackMap.get(Integer.valueOf(i16));
        if (tPCaptureCallBack != null) {
            tPCaptureCallBack.onCaptureVideoSuccess(bitmap);
        }
    }

    @Override // com.tencent.thumbplayer.adapter.player.ITPCapture
    public void release() {
        this.mCallBackMap.clear();
    }

    public TPSystemCapture(FileDescriptor fileDescriptor) {
        this.mFileDescriptor = fileDescriptor;
    }

    public TPSystemCapture(AssetFileDescriptor assetFileDescriptor) {
        this.mAssetFileDescriptor = assetFileDescriptor;
    }
}
