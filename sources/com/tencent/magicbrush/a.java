package com.tencent.magicbrush;

/* loaded from: classes8.dex */
public class a extends b0 {
    public MagicBrush h() throws Exception {
        ki5.v[] vVarArr;
        double dFloatValue;
        c cVar = this.f30046m;
        int i16 = MagicBrush.f30025p;
        boolean z16 = false;
        try {
            vVarArr = b0.G;
            dFloatValue = ((Number) cVar.a(this, vVarArr[6])).floatValue();
        } catch (Exception e16) {
            if (this.f30048o) {
                throw e16;
            }
        }
        if (!(0.0d <= dFloatValue && dFloatValue <= 1.0d)) {
            throw new IllegalStateException(("GcFactor must in [0, 1], but " + ((Number) cVar.a(this, vVarArr[6])).floatValue()).toString());
        }
        if (this.f30034a == null) {
            throw new IllegalStateException("AndroidContext invalid.".toString());
        }
        if (this.f30035b == null) {
            throw new IllegalStateException("JsThreadHandler invalid.".toString());
        }
        if (this.f30036c == null) {
            throw new IllegalStateException("v8RawPointer invalid. Please define which JsEngine magicbrush should use.".toString());
        }
        mg.d.b(this);
        if (this.f30040g == null) {
            mg.d.a(this, "FileSystem invalid, BindingFileSystem can not use. BE CAUTIOUS!");
        }
        mg.d.c(this);
        z16 = true;
        if (z16) {
            return new MagicBrush(this, null);
        }
        return null;
    }
}
