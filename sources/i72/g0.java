package i72;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.sa;
import com.tencent.mm.plugin.finder.live.view.kc;
import de2.k4;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;
import qb2.nc;
import tw4.u7;
import zd2.d4;

/* loaded from: classes3.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f267742d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xd2.c f267743e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f267744f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f267745g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f267746h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ xd2.p f267747i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f267748m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f267749n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(m82.h hVar, Continuation continuation, xd2.c cVar, boolean z16, r0 r0Var, boolean z17, xd2.p pVar, di5.l lVar, String str) {
        super(2, continuation);
        this.f267742d = hVar;
        this.f267743e = cVar;
        this.f267744f = z16;
        this.f267745g = r0Var;
        this.f267746h = z17;
        this.f267747i = pVar;
        this.f267748m = lVar;
        this.f267749n = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f267742d, continuation, this.f267743e, this.f267744f, this.f267745g, this.f267746h, this.f267747i, this.f267748m, this.f267749n);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g0 g0Var = (g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        g0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("close pk response success sessionId: ");
        xd2.c cVar = this.f267743e;
        sb6.append(cVar != null ? cVar.f422637a : null);
        sb6.append(" isAnchorSelfExit: ");
        sb6.append(this.f267744f);
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicTRTCController", sb6.toString(), null);
        if (this.f267744f) {
            List list = ((d4) this.f267745g.business(d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
            ah0.v.F(list, w.f267979d);
            List list2 = ((d4) this.f267745g.business(d4.class)).f443708t;
            kotlin.jvm.internal.o.f(list2, "<get-anchorPkMicUserTempList>(...)");
            ah0.v.F(list2, x.f267986d);
            List list3 = ((d4) this.f267745g.business(d4.class)).f443698o;
            kotlin.jvm.internal.o.f(list3, "<get-linkMicUserList>(...)");
            ah0.v.H(list3, y.f268003d);
            List list4 = ((d4) this.f267745g.business(d4.class)).A;
            kotlin.jvm.internal.o.f(list4, "<get-linkMicUserInfoList>(...)");
            ah0.v.F(list4, z.f268022d);
            Set set = ((d4) this.f267745g.business(d4.class)).N;
            kotlin.jvm.internal.o.f(set, "<get-anchorTrtcEnterStateMap>(...)");
            ah0.v.H(set, a0.f267662d);
            ((d4) this.f267745g.business(d4.class)).f443710u.clear();
            ((d4) this.f267745g.business(d4.class)).J3();
            ((d4) this.f267745g.business(d4.class)).C = 0;
            ((zd2.p2) this.f267745g.business(zd2.p2.class)).R3();
            sa saVar = (sa) this.f267745g.E3(sa.class);
            if (saVar != null) {
                saVar.A1();
            }
            if (this.f267746h) {
                u7.makeText(this.f267745g.B3(), this.f267745g.B3().getResources().getString(R.string.f47506do0), 0).show();
            }
            this.f267745g.T3();
            kc kcVar = this.f267745g.f208501e;
            com.tencent.mm.plugin.finder.live.view.t1 t1Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.t1 ? (com.tencent.mm.plugin.finder.live.view.t1) kcVar : null;
            if (t1Var != null) {
                nc ncVar = nc.f334681a;
                ei0.v0 v0Var = nc.f334685c;
                if (v0Var != null) {
                    v0Var.H0(false);
                }
                k4 startUIC = t1Var.getStartUIC();
                if (startUIC != null) {
                    th0.q qVar = startUIC.f389174e;
                    lf0.g gVar = qVar != null ? qVar.I1 : null;
                    JSONObject jSONObjectH = qVar != null ? qVar.H() : null;
                    th0.q qVar2 = startUIC.f389174e;
                    com.tencent.mm.plugin.finder.live.view.k0.notifySEIMicUserChange$default(t1Var, gVar, jSONObjectH, qVar2 != null ? qVar2.S0() : null, true, null, 16, null);
                }
            }
        } else {
            xd2.p pVar = this.f267747i;
            if (pVar != null) {
                if (pVar != null) {
                    pVar.f422730l = 0;
                }
                zb2.h.f443354a.d(pVar.f422721c);
                Map map = ((d4) this.f267745g.business(d4.class)).f443710u;
                kotlin.jvm.internal.o.f(map, "<get-anchorPkCarryMicUserMap>(...)");
                String str = pVar.f422719a;
                synchronized (map) {
                    map.remove(str);
                }
                List list5 = ((d4) this.f267745g.business(d4.class)).f443698o;
                kotlin.jvm.internal.o.f(list5, "<get-linkMicUserList>(...)");
                ah0.v.H(list5, new b0(this.f267749n));
                List list6 = ((d4) this.f267745g.business(d4.class)).f443699p;
                kotlin.jvm.internal.o.f(list6, "<get-recomApplylinkMicUserList>(...)");
                ah0.v.H(list6, new c0(pVar));
                List list7 = ((d4) this.f267745g.business(d4.class)).f443706s;
                kotlin.jvm.internal.o.f(list7, "<get-anchorPkMicUserList>(...)");
                ah0.v.H(list7, new d0(this.f267749n));
                List list8 = ((d4) this.f267745g.business(d4.class)).f443708t;
                kotlin.jvm.internal.o.f(list8, "<get-anchorPkMicUserTempList>(...)");
                ah0.v.F(list8, new e0(this.f267749n));
                if (this.f267746h) {
                    u7.h(this.f267745g.B3(), this.f267745g.B3().getResources().getString(R.string.dma));
                }
            }
        }
        di5.l lVar = this.f267748m;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        return oh5.f0.f319900a;
    }
}
