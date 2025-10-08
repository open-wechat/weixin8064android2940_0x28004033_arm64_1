package js0;

import android.os.Handler;
import android.os.Looper;
import com.tencent.maas.MJMaasCore;
import com.tencent.maas.instamovie.MJPublisherSessionMetrics;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f283744f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f283745g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f283746h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f283747i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f283748m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f283749n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(m7 m7Var, String str, int i16, String str2, String str3, String str4, String str5, int i17, Continuation continuation) {
        super(2, continuation);
        this.f283742d = m7Var;
        this.f283743e = str;
        this.f283744f = i16;
        this.f283745g = str2;
        this.f283746h = str3;
        this.f283747i = str4;
        this.f283748m = str5;
        this.f283749n = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u0(this.f283742d, this.f283743e, this.f283744f, this.f283745g, this.f283746h, this.f283747i, this.f283748m, this.f283749n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f283742d.f283627h = null;
        this.f283742d.f283628i = this.f283743e;
        this.f283742d.f283629m = this.f283744f;
        this.f283742d.f283630n = 0;
        this.f283742d.f283631o = this.f283745g;
        this.f283742d.f283632p = this.f283746h;
        this.f283742d.f283633q = this.f283747i;
        this.f283742d.f283634r = null;
        this.f283742d.f283635s = null;
        this.f283742d.f283636t = 0;
        this.f283742d.f283637u = null;
        this.f283742d.f283638v = 0;
        this.f283742d.f283639w = false;
        this.f283742d.f283640x = false;
        this.f283742d.f283641y = false;
        this.f283742d.f283642z = 1;
        m7 m7Var = this.f283742d;
        qq1.c cVar = qq1.c.MainUI;
        m7Var.A = 30097;
        this.f283742d.B = true;
        this.f283742d.C = false;
        this.f283742d.E = this.f283748m;
        this.f283742d.f283625f = q0.f283686e;
        boolean zBooleanValue = ((Boolean) kotlinx.coroutines.l.f(null, new t0(null), 1, null)).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f283742d.f283623d, "initMetrics: load so failed!", null);
            return f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f283742d.f283623d, "initMetrics: entryType=" + this.f283743e + ", enterScene=" + this.f283744f + ", parentEnterScene=" + this.f283749n + ", sourceFeedID=" + this.f283745g + ", sourceSongID=" + this.f283746h + ", followFeedTemplateID=" + this.f283747i, null);
        StringBuilder sb6 = new StringBuilder();
        ls0.g5 g5Var = ls0.g5.f299614a;
        sb6.append(ls0.g5.f299622i);
        sb6.append("/MetricsLogs");
        MJMaasCore.e(sb6.toString(), s0.f283711a);
        if (this.f283742d.f283626g != null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f283742d.f283623d, "Error: mjPublisherSessionMetrics is not null. Releasing and recreating.", null);
            this.f283742d.Ia("Leaked");
            MJPublisherSessionMetrics mJPublisherSessionMetrics = this.f283742d.f283626g;
            kotlin.jvm.internal.o.d(mJPublisherSessionMetrics);
            mJPublisherSessionMetrics.q2();
            this.f283742d.f283626g = null;
        }
        oh5.l[] lVarArr = new oh5.l[3];
        String str = this.f283742d.f283631o;
        if (str == null) {
            str = "";
        }
        lVarArr[0] = new oh5.l("sourceFeedId", str);
        String str2 = this.f283742d.f283632p;
        if (str2 == null) {
            str2 = "";
        }
        lVarArr[1] = new oh5.l("sourceSongId", str2);
        String str3 = this.f283742d.f283633q;
        lVarArr[2] = new oh5.l("followFeedTemplateId", str3 != null ? str3 : "");
        this.f283742d.f283626g = MJMaasCore.l(new Handler(Looper.getMainLooper()), this.f283743e, this.f283744f, this.f283749n, ph5.c1.j(lVarArr), this.f283742d.E);
        m7 m7Var2 = this.f283742d;
        MJPublisherSessionMetrics mJPublisherSessionMetrics2 = m7Var2.f283626g;
        m7Var2.f283627h = mJPublisherSessionMetrics2 != null ? mJPublisherSessionMetrics2.a() : null;
        this.f283742d.f283625f = q0.f283687f;
        ((o0) ((zj0.k0) bv4.n0.c(zj0.k0.class))).getClass();
        zj0.l0 l0Var = (zj0.l0) bv4.n0.c(zj0.l0.class);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        Map mapDa = ((m7) l0Var).da();
        mapDa.put("view_id", "publisher_in");
        kq1.a aVar2 = (kq1.a) vVar;
        aVar2.Qb("publisher_in", null, mapDa, 6, false);
        mapDa.put("view_id", "post_in");
        aVar2.Qb("post_in", null, mapDa, 6, false);
        return f0Var;
    }
}
