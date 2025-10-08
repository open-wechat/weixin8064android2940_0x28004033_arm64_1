package com.tencent.wevision2.modules.ocr;

import com.tencent.wevision2.base.PixelBuffer;
import com.tencent.wevision2.dnn.DnnInferenceOptions;
import lf5.a;

/* loaded from: classes13.dex */
public class CertificateDetector {
    private long nativeObject;

    static {
        int i16 = a.f298062a;
    }

    public CertificateDetector(int i16, String str, DnnInferenceOptions dnnInferenceOptions) {
        this.nativeObject = 0L;
        this.nativeObject = createNativeObject(i16, str, dnnInferenceOptions);
    }

    private native long createNativeObject(int i16, String str, DnnInferenceOptions dnnInferenceOptions);

    private native void destroyNativeObject(long j16);

    private native Certificate detect(long j16, PixelBuffer pixelBuffer);

    private native void setThreshold(long j16, int i16, int i17, int i18, int i19);

    public void destroy() {
        destroyNativeObject(this.nativeObject);
        this.nativeObject = 0L;
    }

    public Certificate detect(PixelBuffer pixelBuffer) {
        return detect(this.nativeObject, pixelBuffer);
    }

    public void setThreshold(int i16, int i17, int i18, int i19) {
        setThreshold(this.nativeObject, i16, i17, i18, i19);
    }
}
