package cp0;

import com.tencent.maas.moviecomposing.AspectRatio;
import com.tencent.maas.moviecomposing.Timeline;
import rq0.pb;

/* loaded from: classes6.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f205051d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AspectRatio f205052e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f205053f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.maas.moviecomposing.c f205054g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(i1 i1Var, AspectRatio aspectRatio, j jVar, com.tencent.maas.moviecomposing.c cVar) {
        super(0);
        this.f205051d = i1Var;
        this.f205052e = aspectRatio;
        this.f205053f = jVar;
        this.f205054g = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        xo0.b bVar;
        i1 i1Var = this.f205051d;
        i1Var.i4().f4((float) this.f205052e.f29812b, this.f205053f.getPanelHeight());
        pq0.a0 a0VarK4 = i1Var.k4();
        com.tencent.maas.moviecomposing.c cVar = (a0VarK4 == null || (bVar = a0VarK4.f329775e) == null) ? null : bVar.f425691a;
        com.tencent.maas.moviecomposing.c cVar2 = this.f205054g;
        xo0.b bVar2 = new xo0.b(cVar2, cVar2 == cVar);
        pb pbVarL3 = i1Var.L3();
        pbVarL3.getClass();
        pq0.a0 a0Var = pbVarL3.f348262w;
        if (a0Var != null) {
            a0Var.f329783m = bVar2;
        }
        AspectRatio aspectRatioA = AspectRatio.a(bVar2.f425691a);
        Timeline timelineI4 = pbVarL3.i4();
        if (timelineI4 != null) {
            timelineI4.C(aspectRatioA);
        }
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new t(i1Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
