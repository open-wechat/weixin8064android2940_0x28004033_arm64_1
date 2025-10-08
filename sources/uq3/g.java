package uq3;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.o1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Map;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a */
    public String f374898a;

    /* renamed from: b */
    public String f374899b;

    /* renamed from: c */
    public String f374900c;

    /* renamed from: d */
    public String f374901d;

    /* renamed from: e */
    public String f374902e;

    /* renamed from: f */
    public String f374903f;

    /* renamed from: g */
    public final com.tencent.mm.plugin.sns.storage.c1 f374904g;

    /* renamed from: h */
    public final com.tencent.mm.plugin.sns.storage.c1 f374905h;

    /* renamed from: i */
    public final com.tencent.mm.plugin.sns.storage.c1 f374906i;

    /* renamed from: j */
    public final com.tencent.mm.plugin.sns.storage.c1 f374907j;

    /* renamed from: l */
    public static final /* synthetic */ ki5.v[] f374897l = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(g.class, "iconUrl", "getIconUrl()Ljava/lang/String;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(g.class, "iconDarkUrl", "getIconDarkUrl()Ljava/lang/String;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(g.class, "titleJumpActionInfo", "getTitleJumpActionInfo()Lcom/tencent/mm/plugin/sns/ad/adxml/AdClickActionInfo;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(g.class, "consultButtonJumpActionInfo", "getConsultButtonJumpActionInfo()Lcom/tencent/mm/plugin/sns/ad/adxml/AdClickActionInfo;", 0))};

    /* renamed from: k */
    public static final f f374896k = new f(null);

    public g() {
        int i16 = com.tencent.mm.plugin.sns.storage.t0.f156398a;
        o1[] o1VarArr = o1.f156350d;
        this.f374904g = new com.tencent.mm.plugin.sns.storage.n0();
        this.f374905h = new com.tencent.mm.plugin.sns.storage.n0();
        o1[] o1VarArr2 = o1.f156350d;
        this.f374906i = new com.tencent.mm.plugin.sns.storage.h0();
        this.f374907j = new com.tencent.mm.plugin.sns.storage.h0();
    }

    public static final g d(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        g gVarA = f374896k.a(map, str);
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        return gVarA;
    }

    public final AdClickActionInfo a() {
        SnsMethodCalculate.markStartTimeMs("getConsultButtonJumpActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        AdClickActionInfo adClickActionInfo = (AdClickActionInfo) ((com.tencent.mm.plugin.sns.storage.h0) this.f374907j).a(this, f374897l[3]);
        SnsMethodCalculate.markEndTimeMs("getConsultButtonJumpActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        return adClickActionInfo;
    }

    public final AdClickActionInfo b() {
        SnsMethodCalculate.markStartTimeMs("getTitleJumpActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        AdClickActionInfo adClickActionInfo = (AdClickActionInfo) ((com.tencent.mm.plugin.sns.storage.h0) this.f374906i).a(this, f374897l[2]);
        SnsMethodCalculate.markEndTimeMs("getTitleJumpActionInfo", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        return adClickActionInfo;
    }

    public final boolean c() {
        SnsMethodCalculate.markStartTimeMs("isValid", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        String str = this.f374898a;
        boolean z16 = false;
        if (!(str == null || str.length() == 0)) {
            String str2 = this.f374901d;
            if (!(str2 == null || str2.length() == 0)) {
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("isValid", "com.tencent.mm.plugin.sns.ad.adxml.AdConsultBarInfo");
        return z16;
    }
}
