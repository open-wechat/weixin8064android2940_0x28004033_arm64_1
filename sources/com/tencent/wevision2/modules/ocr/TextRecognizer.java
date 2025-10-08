package com.tencent.wevision2.modules.ocr;

import android.graphics.PointF;
import com.tencent.wevision2.base.PixelBuffer;
import com.tencent.wevision2.dnn.DnnInferenceOptions;
import lf5.a;

/* loaded from: classes4.dex */
public class TextRecognizer {
    private long nativeObject;

    public static class Options {
    }

    static {
        int i16 = a.f298062a;
    }

    public TextRecognizer(String str, String str2, String str3, DnnInferenceOptions dnnInferenceOptions) {
        this.nativeObject = 0L;
        this.nativeObject = createNativeObject(str, str2, str3, dnnInferenceOptions);
    }

    private native long createNativeObject(String str, String str2, String str3, DnnInferenceOptions dnnInferenceOptions);

    private native void destroyNativeObject(long j16);

    private native PointF[][] detect(long j16, PixelBuffer pixelBuffer);

    private native PointF[][] locateKeyword(long j16, PixelBuffer pixelBuffer, String str, int i16);

    private native String recognizeText(long j16, PixelBuffer pixelBuffer);

    private native String[] recognizeTexts(long j16, PixelBuffer pixelBuffer);

    private native void setOptions(long j16, Options options);

    public void destroy() {
        destroyNativeObject(this.nativeObject);
        this.nativeObject = 0L;
    }

    public PointF[][] detect(PixelBuffer pixelBuffer) {
        return detect(this.nativeObject, pixelBuffer);
    }

    public PointF[][] locateKeyword(PixelBuffer pixelBuffer, String str, int i16) {
        return locateKeyword(this.nativeObject, pixelBuffer, str, i16);
    }

    public String recognizeText(PixelBuffer pixelBuffer) {
        return recognizeText(this.nativeObject, pixelBuffer);
    }

    public String[] recognizeTexts(PixelBuffer pixelBuffer) {
        return recognizeTexts(this.nativeObject, pixelBuffer);
    }

    public void setOptions(Options options) {
        setOptions(this.nativeObject, options);
    }
}
