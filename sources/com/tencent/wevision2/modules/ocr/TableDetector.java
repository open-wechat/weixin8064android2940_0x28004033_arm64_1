package com.tencent.wevision2.modules.ocr;

import android.graphics.PointF;
import com.tencent.wevision2.base.PixelBuffer;
import com.tencent.wevision2.dnn.DnnInferenceOptions;
import lf5.a;

/* loaded from: classes4.dex */
public class TableDetector {
    private long nativeObject;

    static {
        int i16 = a.f298062a;
    }

    public TableDetector(String str, DnnInferenceOptions dnnInferenceOptions) {
        this.nativeObject = 0L;
        this.nativeObject = createNativeObject(str, dnnInferenceOptions);
    }

    private native long createNativeObject(String str, DnnInferenceOptions dnnInferenceOptions);

    private native void destroyNativeObject(long j16);

    private native PointF[][] detect(long j16, PixelBuffer pixelBuffer);

    public void destroy() {
        destroyNativeObject(this.nativeObject);
        this.nativeObject = 0L;
    }

    public PointF[][] detect(PixelBuffer pixelBuffer) {
        return detect(this.nativeObject, pixelBuffer);
    }
}
