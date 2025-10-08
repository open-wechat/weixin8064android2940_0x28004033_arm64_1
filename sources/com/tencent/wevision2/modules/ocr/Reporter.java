package com.tencent.wevision2.modules.ocr;

import lf5.a;

/* loaded from: classes4.dex */
public class Reporter {
    private long nativeObject;

    static {
        int i16 = a.f298062a;
    }

    public Reporter(int i16) {
        this.nativeObject = 0L;
        this.nativeObject = createNativeObject(i16);
    }

    private native long createNativeObject(int i16);

    private native void destroyNativeObject(long j16);

    private native String purgeData(long j16);

    public void destroy() {
        destroyNativeObject(this.nativeObject);
        this.nativeObject = 0L;
    }

    public String purgeData() {
        return purgeData(this.nativeObject);
    }
}
