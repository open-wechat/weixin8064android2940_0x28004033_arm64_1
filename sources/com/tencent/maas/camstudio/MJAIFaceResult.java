package com.tencent.maas.camstudio;

/* loaded from: classes6.dex */
public class MJAIFaceResult {

    /* renamed from: a, reason: collision with root package name */
    public final int f29343a;

    /* renamed from: b, reason: collision with root package name */
    public final float f29344b;

    /* renamed from: c, reason: collision with root package name */
    public final f f29345c;

    public MJAIFaceResult(int i16, float f16, int i17) {
        f fVar;
        this.f29343a = i16;
        this.f29344b = f16;
        f[] fVarArrValues = f.values();
        int length = fVarArrValues.length;
        int i18 = 0;
        while (true) {
            if (i18 >= length) {
                fVar = f.nMJAIGenderTypeUnknown;
                break;
            }
            fVar = fVarArrValues[i18];
            if (fVar.f29444d == i17) {
                break;
            } else {
                i18++;
            }
        }
        this.f29345c = fVar;
    }

    public String toString() {
        return "MJAIFaceResult{faceID=" + this.f29343a + ", age=" + this.f29344b + ", gender=" + this.f29345c + '}';
    }
}
