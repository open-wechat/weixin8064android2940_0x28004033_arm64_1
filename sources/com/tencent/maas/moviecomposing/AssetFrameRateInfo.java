package com.tencent.maas.moviecomposing;

/* loaded from: classes12.dex */
public class AssetFrameRateInfo {

    /* renamed from: a, reason: collision with root package name */
    public final xf.c f29815a;

    /* renamed from: b, reason: collision with root package name */
    public final f f29816b;

    public AssetFrameRateInfo(xf.c cVar, f fVar) {
        this.f29815a = cVar;
        this.f29816b = fVar;
    }

    public String toString() {
        return "AssetFrameRateInfo{mediaType=" + this.f29815a + ", frameRate=" + this.f29816b + '}';
    }

    private AssetFrameRateInfo(int i16, int i17) {
        f fVar;
        this.f29815a = xf.c.a(i16);
        f[] fVarArrValues = f.values();
        int length = fVarArrValues.length;
        int i18 = 0;
        while (true) {
            if (i18 < length) {
                fVar = fVarArrValues[i18];
                if (fVar.f29935d == i17) {
                    break;
                } else {
                    i18++;
                }
            } else {
                fVar = f.FRAMERATE15;
                break;
            }
        }
        this.f29816b = fVar;
    }
}
