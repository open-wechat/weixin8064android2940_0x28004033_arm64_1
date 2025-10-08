package com.tencent.wevision2.modules.ocr;

import android.graphics.PointF;
import com.tencent.wevision2.base.PixelBuffer;
import com.tencent.wevision2.dnn.DnnInferenceOptions;
import lf5.a;

/* loaded from: classes4.dex */
public class DocumentDetector {
    private long nativeObject;

    public static class Options {
    }

    static {
        int i16 = a.f298062a;
    }

    public DocumentDetector(String str, DnnInferenceOptions dnnInferenceOptions) {
        this.nativeObject = 0L;
        this.nativeObject = createNativeObject(str, dnnInferenceOptions);
    }

    private native long createNativeObject(String str, DnnInferenceOptions dnnInferenceOptions);

    private native void destroyNativeObject(long j16);

    private native PointF[] detect(long j16, PixelBuffer pixelBuffer);

    private native void setOptions(long j16, Options options);

    public void destroy() {
        destroyNativeObject(this.nativeObject);
        this.nativeObject = 0L;
    }

    public PointF[] detect(PixelBuffer pixelBuffer) {
        return detect(this.nativeObject, pixelBuffer);
    }

    public void setOptions(Options options) {
        setOptions(this.nativeObject, options);
    }
}
