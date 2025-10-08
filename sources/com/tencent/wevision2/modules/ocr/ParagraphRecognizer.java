package com.tencent.wevision2.modules.ocr;

import com.tencent.wevision2.base.PixelBuffer;
import com.tencent.wevision2.dnn.DnnInferenceOptions;
import lf5.a;

/* loaded from: classes4.dex */
public class ParagraphRecognizer {
    private long nativeObject;

    static {
        int i16 = a.f298062a;
    }

    public ParagraphRecognizer(String str, String str2, String str3, String str4, DnnInferenceOptions dnnInferenceOptions) {
        this.nativeObject = 0L;
        this.nativeObject = createNativeObject(str, str2, str3, str4, dnnInferenceOptions);
    }

    private native long createNativeObject(String str, String str2, String str3, String str4, DnnInferenceOptions dnnInferenceOptions);

    private native void destroyNativeObject(long j16);

    private native Paragraph[] recognize(long j16, PixelBuffer pixelBuffer);

    public void destroy() {
        destroyNativeObject(this.nativeObject);
        this.nativeObject = 0L;
    }

    public Paragraph[] recognize(PixelBuffer pixelBuffer) {
        return recognize(this.nativeObject, pixelBuffer);
    }
}
