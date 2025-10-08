package com.tencent.wevision2.modules.ocr;

import com.tencent.wevision2.base.PixelBuffer;
import com.tencent.wevision2.dnn.DnnInferenceOptions;
import lf5.a;

/* loaded from: classes4.dex */
public class LanguageDetector {
    private long nativeObject;

    static {
        int i16 = a.f298062a;
    }

    public LanguageDetector(String str, String str2, DnnInferenceOptions dnnInferenceOptions) {
        this.nativeObject = 0L;
        this.nativeObject = createNativeObject(str, str2, dnnInferenceOptions);
    }

    private native long createNativeObject(String str, String str2, DnnInferenceOptions dnnInferenceOptions);

    private native void destroyNativeObject(long j16);

    private native Language[] detect(long j16, PixelBuffer pixelBuffer);

    public void destroy() {
        destroyNativeObject(this.nativeObject);
        this.nativeObject = 0L;
    }

    public Language[] detect(PixelBuffer pixelBuffer) {
        return detect(this.nativeObject, pixelBuffer);
    }
}
