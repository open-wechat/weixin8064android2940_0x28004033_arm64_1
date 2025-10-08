package uq3;

import com.tencent.mm.plugin.sns.storage.o1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class g1 {

    /* renamed from: a */
    public final com.tencent.mm.plugin.sns.storage.c1 f374916a;

    /* renamed from: b */
    public String f374917b;

    /* renamed from: c */
    public int f374918c;

    /* renamed from: d */
    public int f374919d;

    /* renamed from: e */
    public final com.tencent.mm.plugin.sns.storage.c1 f374920e;

    /* renamed from: g */
    public static final /* synthetic */ ki5.v[] f374915g = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(g1.class, "pagUrl", "getPagUrl()Ljava/lang/String;", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(g1.class, "pagThumbUrl", "getPagThumbUrl()Ljava/lang/String;", 0))};

    /* renamed from: f */
    public static final f1 f374914f = new f1(null);

    public g1() {
        int i16 = com.tencent.mm.plugin.sns.storage.t0.f156398a;
        o1[] o1VarArr = o1.f156350d;
        this.f374916a = new com.tencent.mm.plugin.sns.storage.p0();
        o1[] o1VarArr2 = o1.f156350d;
        this.f374920e = new com.tencent.mm.plugin.sns.storage.n0();
    }

    public final String a() {
        SnsMethodCalculate.markStartTimeMs("getPagThumbUrl", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
        String str = (String) ((com.tencent.mm.plugin.sns.storage.n0) this.f374920e).a(this, f374915g[1]);
        SnsMethodCalculate.markEndTimeMs("getPagThumbUrl", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
        return str;
    }

    public final String b() {
        SnsMethodCalculate.markStartTimeMs("getPagUrl", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
        String str = (String) ((com.tencent.mm.plugin.sns.storage.p0) this.f374916a).a(this, f374915g[0]);
        SnsMethodCalculate.markEndTimeMs("getPagUrl", "com.tencent.mm.plugin.sns.ad.adxml.OpeningPAGInfo");
        return str;
    }
}
