package uq3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes4.dex */
public final class w0 {

    /* renamed from: c */
    public static final v0 f375043c = new v0(null);

    /* renamed from: a */
    public g1 f375044a;

    /* renamed from: b */
    public List f375045b;

    public static final boolean d(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("isAdSlideItemProductInfoValid", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo");
        boolean zA = f375043c.a(snsInfo);
        SnsMethodCalculate.markEndTimeMs("isAdSlideItemProductInfoValid", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo");
        return zA;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x015e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final uq3.w0 e(java.util.Map r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 679
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uq3.w0.e(java.util.Map, java.lang.String):uq3.w0");
    }

    public final boolean a() {
        int i16;
        SnsMethodCalculate.markStartTimeMs("checkProductInfoPAGValid", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo");
        g1 g1Var = this.f375044a;
        boolean z16 = false;
        if (g1Var != null) {
            SnsMethodCalculate.markStartTimeMs("getWidth", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
            int i17 = g1Var.f374918c;
            SnsMethodCalculate.markEndTimeMs("getWidth", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
            if (i17 > 0) {
                g1 g1Var2 = this.f375044a;
                if (g1Var2 != null) {
                    SnsMethodCalculate.markStartTimeMs("getHeight", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
                    i16 = g1Var2.f374919d;
                    SnsMethodCalculate.markEndTimeMs("getHeight", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
                } else {
                    i16 = 0;
                }
                if (i16 > 0) {
                    String[] strArr = new String[3];
                    g1 g1Var3 = this.f375044a;
                    String str = null;
                    strArr[0] = g1Var3 != null ? g1Var3.a() : null;
                    g1 g1Var4 = this.f375044a;
                    strArr[1] = g1Var4 != null ? g1Var4.b() : null;
                    g1 g1Var5 = this.f375044a;
                    if (g1Var5 != null) {
                        SnsMethodCalculate.markStartTimeMs("getPagMD5", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
                        String str2 = g1Var5.f374917b;
                        SnsMethodCalculate.markEndTimeMs("getPagMD5", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
                        str = str2;
                    }
                    strArr[2] = str;
                    if (!x8.N0(strArr)) {
                        z16 = true;
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkProductInfoPAGValid", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo");
        return z16;
    }

    public final g1 b() {
        SnsMethodCalculate.markStartTimeMs("getOpeningPAGInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo");
        g1 g1Var = this.f375044a;
        SnsMethodCalculate.markEndTimeMs("getOpeningPAGInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo");
        return g1Var;
    }

    public final List c() {
        SnsMethodCalculate.markStartTimeMs("getProductInfoList", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo");
        List list = this.f375045b;
        SnsMethodCalculate.markEndTimeMs("getProductInfoList", "com.tencent.mm.plugin.sns.ad.adxml.AdSlideItemProductInfo");
        return list;
    }
}
