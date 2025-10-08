package qb2;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.autogen.events.FeedLiveLifeEvent;
import wq4.gj1;
import wq4.y61;

/* loaded from: classes3.dex */
public final class c5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb2.e f334227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dd f334228e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n5 f334229f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.s f334230g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f334231h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(tb2.e eVar, dd ddVar, n5 n5Var, di5.s sVar, int i16) {
        super(0);
        this.f334227d = eVar;
        this.f334228e = ddVar;
        this.f334229f = n5Var;
        this.f334230g = sVar;
        this.f334231h = i16;
    }

    @Override // di5.a
    public Object invoke() {
        u8 u8Var = u8.f334992a;
        tb2.e eVar = this.f334227d;
        u8Var.h(eVar);
        u8Var.i(eVar, null, null);
        u8Var.f(eVar);
        u8Var.c(eVar);
        dd ddVar = this.f334228e;
        if (ddVar != null) {
            dd.f(ddVar, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) eVar.a(zd2.x0.class)).f444313m, ((zd2.x0) eVar.a(zd2.x0.class)).f444321u, 2, null, 16, null);
        }
        ((zd2.v0) eVar.a(zd2.v0.class)).f444144f2 = SystemClock.elapsedRealtimeNanos();
        new FeedLiveLifeEvent().e();
        com.tencent.mm.plugin.finder.assist.s8.f97066b = 3;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1552L, 20L);
        com.tencent.mm.plugin.finder.assist.u8 u8Var2 = com.tencent.mm.plugin.finder.assist.u8.f97112a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportExtrenalSuccLive", null);
        com.tencent.mm.plugin.finder.assist.z8.f97264c = nt0.kc.a();
        com.tencent.mm.plugin.finder.assist.z8.c(com.tencent.mm.plugin.finder.assist.z8.f97262a, this.f334227d, 20, 0, "externalSuccLive", null, 16, null);
        nc ncVar = nc.f334681a;
        tb2.e eVar2 = this.f334227d;
        md2.k4 k4Var = md2.k4.f304092a;
        ncVar.l0(eVar2, k4Var.A1(), aj0.b.f3784n, null, ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0));
        k4Var.L0().putInt("live_status_flag", 1);
        n5 n5Var = this.f334229f;
        gj1 gj1Var = n5Var.f334662b;
        y61 y61Var = ((zd2.v0) eVar.a(zd2.v0.class)).f444161i;
        gj1Var.set(2, y61Var != null ? y61Var.getString(0) : null);
        b32.g gVar = b32.h.f11556a;
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        b32.s1 s1VarB = gVar.b(np2.c.e(context));
        n5Var.f334662b.set(0, Integer.valueOf(((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getInteger(4)));
        n5Var.f334662b.set(3, s1VarB != null ? s1VarB.G0() : null);
        n5Var.f334662b.set(4, s1VarB != null ? s1VarB.getAvatarUrl() : null);
        this.f334230g.v(Boolean.TRUE, Integer.valueOf(this.f334231h), 0, null, null);
        return oh5.f0.f319900a;
    }
}
