package uq3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.o1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class i1 {

    /* renamed from: a */
    public final com.tencent.mm.plugin.sns.storage.c1 f374943a;

    /* renamed from: b */
    public String f374944b;

    /* renamed from: c */
    public String f374945c;

    @mx3.k1(resType = 5)
    private AdClickActionInfo clickActionInfo;

    /* renamed from: d */
    public c1 f374946d;

    /* renamed from: e */
    public c1 f374947e;

    /* renamed from: f */
    public Long f374948f;

    /* renamed from: h */
    public static final /* synthetic */ ki5.v[] f374942h = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(i1.class, "iconUrl", "getIconUrl()Ljava/lang/String;", 0))};

    /* renamed from: g */
    public static final h1 f374941g = new h1(null);

    public i1() {
        int i16 = com.tencent.mm.plugin.sns.storage.t0.f156398a;
        o1[] o1VarArr = o1.f156350d;
        this.f374943a = new com.tencent.mm.plugin.sns.storage.n0();
        this.f374948f = 1500L;
    }

    public final AdClickActionInfo a() {
        SnsMethodCalculate.markStartTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        AdClickActionInfo adClickActionInfo = this.clickActionInfo;
        SnsMethodCalculate.markEndTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        return adClickActionInfo;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getIconUrl", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        String str = (String) ((com.tencent.mm.plugin.sns.storage.n0) this.f374943a).a(this, f374942h[0]);
        SnsMethodCalculate.markEndTimeMs("getIconUrl", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        return str;
    }

    public final Long c() {
        SnsMethodCalculate.markStartTimeMs("getTimeInterval", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        Long l16 = this.f374948f;
        SnsMethodCalculate.markEndTimeMs("getTimeInterval", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        return l16;
    }

    public final String d() {
        SnsMethodCalculate.markStartTimeMs("getTitle", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        String str = this.f374944b;
        SnsMethodCalculate.markEndTimeMs("getTitle", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        return str;
    }

    public final void e(AdClickActionInfo adClickActionInfo) {
        SnsMethodCalculate.markStartTimeMs("setClickActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
        this.clickActionInfo = adClickActionInfo;
        SnsMethodCalculate.markEndTimeMs("setClickActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.ProductInfo");
    }
}
