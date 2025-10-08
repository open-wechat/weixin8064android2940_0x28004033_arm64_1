package js0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m7 f283764d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f283765e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f283766f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f283767g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f283768h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f283769i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f283770m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f283771n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f283772o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(m7 m7Var, String str, int i16, int i17, boolean z16, String str2, String str3, String str4, String str5, Continuation continuation) {
        super(2, continuation);
        this.f283764d = m7Var;
        this.f283765e = str;
        this.f283766f = i16;
        this.f283767g = i17;
        this.f283768h = z16;
        this.f283769i = str2;
        this.f283770m = str3;
        this.f283771n = str4;
        this.f283772o = str5;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f283764d, this.f283765e, this.f283766f, this.f283767g, this.f283768h, this.f283769i, this.f283770m, this.f283771n, this.f283772o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m7 m7Var = this.f283764d;
        q0 q0Var = m7Var.f283625f;
        q0 q0Var2 = q0.f283685d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (q0Var != q0Var2) {
            return f0Var;
        }
        StringBuilder sb6 = new StringBuilder("initMetricsIfNotInitialized: entryType=");
        sb6.append(this.f283765e);
        sb6.append(", enterScene=");
        sb6.append(this.f283766f);
        sb6.append(", parentEnterScene=");
        sb6.append(this.f283767g);
        sb6.append(", shouldBeginShootComposing=");
        boolean z16 = this.f283768h;
        sb6.append(z16);
        sb6.append(", sourceFeedID=");
        sb6.append(this.f283769i);
        sb6.append(", sourceSongID=");
        sb6.append(this.f283770m);
        sb6.append(", followFeedTemplateID=");
        sb6.append(this.f283771n);
        com.tencent.mm.sdk.platformtools.m2.j(m7Var.f283623d, sb6.toString(), null);
        String str = this.f283765e;
        int i16 = this.f283766f;
        int i17 = this.f283767g;
        String str2 = this.f283772o;
        String str3 = this.f283769i;
        String str4 = this.f283770m;
        String str5 = this.f283771n;
        bv4.m mVarC = bv4.n0.c(zj0.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (zj0.h0.na((zj0.h0) mVarC, false, 1, null)) {
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new u0(m7Var, str, i16, str3, str4, str5, str2, i17, null), 3, null);
        }
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new o2(m7Var, null), 3, null);
        if (z16) {
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new q2(m7Var, null), 3, null);
            bv4.m mVarC2 = bv4.n0.c(w00.e.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            w00.e.t2((w00.e) mVarC2, "SCMaasInit", "MJShootComposing", null, 0, 12, null);
            bv4.m mVarC3 = bv4.n0.c(w00.e.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            w00.e.t2((w00.e) mVarC3, "SCFirstImpression", "MJShootComposing", null, 0, 12, null);
            bv4.m mVarC4 = bv4.n0.c(w00.e.class);
            kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
            w00.e.t2((w00.e) mVarC4, "SCLoadFirstTemplate", "MJShootComposing", null, 0, 12, null);
            bv4.m mVarC5 = bv4.n0.c(w00.e.class);
            kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
            w00.e.t2((w00.e) mVarC5, "SCLoadTemplateList", "MJShootComposing", null, 0, 12, null);
        } else {
            m7Var.Pa();
        }
        bv4.m mVarC6 = bv4.n0.c(zj0.m0.class);
        kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
        zj0.m0.Hf((zj0.m0) mVarC6, "mjtc_publisher", null, 2, null);
        return f0Var;
    }
}
