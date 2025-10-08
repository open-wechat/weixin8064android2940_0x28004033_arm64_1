package com.tencent.wevision2.modules.wechat;

import com.tencent.wevision2.base.PixelBuffer;
import com.tencent.wevision2.dnn.DnnInferenceOptions;
import lf5.a;

/* loaded from: classes4.dex */
public class WXImageClassifier {
    public static final int SCENE_APP_BRAND = 0;
    public static final int SCENE_CAMERA = 1;
    private long nativeObject;

    static {
        int i16 = a.f298062a;
    }

    public WXImageClassifier(String str, String str2, int i16, DnnInferenceOptions dnnInferenceOptions) {
        this.nativeObject = 0L;
        this.nativeObject = createNativeObject(str, str2, i16, dnnInferenceOptions);
    }

    private native WXImageInfo classify(long j16, PixelBuffer pixelBuffer);

    private native long createNativeObject(String str, String str2, int i16, DnnInferenceOptions dnnInferenceOptions);

    private native void destroyNativeObject(long j16);

    public WXImageInfo classify(PixelBuffer pixelBuffer) {
        return classify(this.nativeObject, pixelBuffer);
    }

    public void destroy() {
        destroyNativeObject(this.nativeObject);
        this.nativeObject = 0L;
    }
}
