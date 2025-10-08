package com.tencent.thumbplayer.api;

import android.graphics.Bitmap;

/* loaded from: classes15.dex */
public interface TPCaptureCallBack {
    void onCaptureVideoFailed(int i16);

    void onCaptureVideoSuccess(Bitmap bitmap);
}
