package uq3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.o1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public final class l1 {

    /* renamed from: a */
    public int f374981a;

    /* renamed from: b */
    public int f374982b;

    /* renamed from: c */
    public int f374983c;

    @mx3.k1(resType = 5)
    private AdClickActionInfo clickActionInfo;

    /* renamed from: d */
    public final com.tencent.mm.plugin.sns.storage.c1 f374984d;

    /* renamed from: e */
    public String f374985e;

    /* renamed from: f */
    public c1 f374986f;

    /* renamed from: g */
    public c1 f374987g;

    /* renamed from: h */
    public c1 f374988h;

    /* renamed from: j */
    public static final /* synthetic */ ki5.v[] f374980j = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(l1.class, "brandImageUrl", "getBrandImageUrl()Ljava/lang/String;", 0))};

    /* renamed from: i */
    public static final k1 f374979i = new k1(null);

    public l1() {
        int i16 = com.tencent.mm.plugin.sns.storage.t0.f156398a;
        o1[] o1VarArr = o1.f156350d;
        this.f374984d = new com.tencent.mm.plugin.sns.storage.n0();
    }

    public static final l1 b(Map map, String str) {
        Integer numG;
        Integer numG2;
        Integer numG3;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
        f374979i.getClass();
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo$Companion");
        l1 l1Var = null;
        l1Var = null;
        l1Var = null;
        l1Var = null;
        if (map == null || str == null || bv3.b0.c(map) || x8.K0(str) || !map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo$Companion");
        } else {
            l1 l1Var2 = new l1();
            String str2 = (String) map.get(str.concat(".containerWidth"));
            l1Var2.f374981a = (str2 == null || (numG3 = wk5.h0.g(str2)) == null) ? 0 : numG3.intValue();
            String str3 = (String) map.get(str.concat(".containerHeight"));
            l1Var2.f374982b = (str3 == null || (numG2 = wk5.h0.g(str3)) == null) ? 0 : numG2.intValue();
            String str4 = (String) map.get(str.concat(".bottomOffset"));
            l1Var2.f374983c = (str4 == null || (numG = wk5.h0.g(str4)) == null) ? 0 : numG.intValue();
            String str5 = (String) map.get(str.concat(".brandImageUrl"));
            if (str5 == null) {
                str5 = "";
            }
            SnsMethodCalculate.markStartTimeMs("setBrandImageUrl", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
            ((com.tencent.mm.plugin.sns.storage.n0) l1Var2.f374984d).b(l1Var2, f374980j[0], str5);
            SnsMethodCalculate.markEndTimeMs("setBrandImageUrl", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
            String str6 = (String) map.get(str.concat(".actionBtnTitle"));
            l1Var2.f374985e = str6 != null ? str6 : "";
            b1 b1Var = c1.f374864c;
            c1 c1VarA = b1Var.a(map, str.concat(".productBarBackgroundColor"));
            SnsMethodCalculate.markStartTimeMs("setProductBarBackgroundColorEntity", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
            l1Var2.f374986f = c1VarA;
            SnsMethodCalculate.markEndTimeMs("setProductBarBackgroundColorEntity", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
            c1 c1VarA2 = b1Var.a(map, str.concat(".actionBtnTitleColor"));
            SnsMethodCalculate.markStartTimeMs("setActionBtnTitleColorEntity", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
            l1Var2.f374987g = c1VarA2;
            SnsMethodCalculate.markEndTimeMs("setActionBtnTitleColorEntity", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
            c1 c1VarA3 = b1Var.a(map, str.concat(".brandColor"));
            SnsMethodCalculate.markStartTimeMs("setBrandColorEntity", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
            l1Var2.f374988h = c1VarA3;
            SnsMethodCalculate.markEndTimeMs("setBrandColorEntity", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
            l1Var2.c(map.containsKey(str.concat(".clickActionInfo")) ? AdClickActionInfo.f(map, str.concat(".clickActionInfo")) : null);
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo$Companion");
            l1Var = l1Var2;
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
        return l1Var;
    }

    public final AdClickActionInfo a() {
        SnsMethodCalculate.markStartTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
        AdClickActionInfo adClickActionInfo = this.clickActionInfo;
        SnsMethodCalculate.markEndTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
        return adClickActionInfo;
    }

    public final void c(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("setClickActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
        this.clickActionInfo = adClickActionInfo;
        SnsMethodCalculate.markEndTimeMs("setClickActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.SingleProductInfo");
    }
}
