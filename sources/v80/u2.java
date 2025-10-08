package v80;

@cv4.b
/* loaded from: classes3.dex */
public final class u2 extends bv4.w implements w80.p2 {
    public boolean aa(int i16, int i17) {
        float f16 = (i17 * 1.0f) / i16;
        int i18 = mf5.b.f304843a;
        if (f16 <= i18 && f16 >= 1.0f / i18) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WordDetectImageCompressStrategy", "isOverRatioLimit ratio invalid " + f16, null);
        return true;
    }
}
