package ss3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.d0;

/* loaded from: classes4.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public long f358771a;

    /* renamed from: b, reason: collision with root package name */
    public long f358772b;

    /* renamed from: c, reason: collision with root package name */
    public long f358773c;

    /* renamed from: d, reason: collision with root package name */
    public long f358774d;

    /* renamed from: e, reason: collision with root package name */
    public long f358775e;

    /* renamed from: f, reason: collision with root package name */
    public long f358776f;

    /* renamed from: g, reason: collision with root package name */
    public long f358777g;

    /* renamed from: h, reason: collision with root package name */
    public long f358778h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f358779i;

    /* renamed from: k, reason: collision with root package name */
    public int f358781k;

    /* renamed from: j, reason: collision with root package name */
    public String f358780j = "";

    /* renamed from: l, reason: collision with root package name */
    public String f358782l = "";

    /* renamed from: m, reason: collision with root package name */
    public boolean f358783m = false;

    /* JADX WARN: Removed duplicated region for block: B:7:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ss3.f a() {
        /*
            r10 = this;
            java.lang.String r0 = "build"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            long r2 = r10.f358773c
            long r4 = r10.f358772b
            long r2 = r2 - r4
            long r6 = r10.f358777g
            long r6 = r6 - r4
            long r8 = r10.f358778h
            long r8 = r8 - r4
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "onCreateTime="
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = "|viewCreate="
            r4.append(r2)
            r4.append(r6)
            java.lang.String r2 = "|firstFrame="
            r4.append(r2)
            r4.append(r8)
            java.lang.String r2 = r4.toString()
            r10.f358782l = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r10.f358782l
            r2.append(r3)
            java.lang.String r3 = "|snsId="
            r2.append(r3)
            java.lang.String r3 = r10.f358780j
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r10.f358782l = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r10.f358782l
            r2.append(r3)
            java.lang.String r3 = "|startActCount="
            r2.append(r3)
            int r3 = ss3.g.f358784a
            java.lang.String r3 = "access$200"
            java.lang.String r4 = "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r3, r4)
            int r5 = ss3.g.f358784a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r3, r4)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r10.f358782l = r2
            java.lang.String r2 = "access$300"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            java.util.HashMap r3 = ss3.g.f358785b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            java.lang.String r5 = r10.f358780j
            boolean r5 = r3.containsKey(r5)
            if (r5 == 0) goto L9e
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r4)
            java.lang.String r2 = r10.f358780j
            java.lang.Object r2 = r3.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            if (r2 == 0) goto L9e
            int r2 = r2.intValue()
            goto L9f
        L9e:
            r2 = 0
        L9f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r10.f358782l
            r3.append(r4)
            java.lang.String r4 = "|startSnsIdCount="
            r3.append(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r10.f358782l = r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = r10.f358782l
            r2.append(r3)
            java.lang.String r3 = "|isMM="
            r2.append(r3)
            boolean r3 = r10.f358779i
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r10.f358782l = r2
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ss3.f.a():ss3.f");
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
        int i16 = (int) (this.f358772b - this.f358771a);
        int i17 = (int) (this.f358776f - this.f358775e);
        m2.j("AdLandingPageStaticHelper", "reportTime, ipcConnTime=" + i17 + "|processTime=" + i16 + "|" + this.f358782l + ", clickStart=" + this.f358771a + ", source=" + this.f358781k, null);
        d0.a("landing_page_cost", String.valueOf(this.f358781k), i16, i17, this.f358782l);
        boolean z16 = this.f358783m;
        int i18 = this.f358781k;
        SnsMethodCalculate.markStartTimeMs("report13387Idkey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
        StringBuilder sb6 = new StringBuilder("report13387Idkey, isRestart=");
        sb6.append(z16);
        sb6.append(", source=");
        sb6.append(i18);
        m2.j("AdLandingPageStaticHelper", sb6.toString(), null);
        g.a(1673L, 23L);
        if (z16) {
            g.a(1673L, 26L);
            if (i18 == 29) {
                g.a(1673L, 28L);
            }
        }
        if (i18 == 29) {
            g.a(1667L, 12L);
        }
        SnsMethodCalculate.markEndTimeMs("report13387Idkey", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
        SnsMethodCalculate.markEndTimeMs("report", "com.tencent.mm.plugin.sns.ad.landingpage.helper.AdLandingPageStaticHelper$TimeStaticBuilder");
    }
}
