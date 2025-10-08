package ap0;

import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f8482d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f8483e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ op0.c f8484f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, boolean z16, op0.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f8482d = a0Var;
        this.f8483e = z16;
        this.f8484f = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f8482d, this.f8483e, this.f8484f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z zVar = (z) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        zVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        m mVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        a0 a0Var = this.f8482d;
        if (a0Var.D.f8461a.get() <= 0) {
            boolean z16 = this.f8483e;
            op0.c timbreInfo = this.f8484f;
            if (z16) {
                rp0.e eVar = a0Var.f8436z;
                eVar.getClass();
                kotlin.jvm.internal.o.g(timbreInfo, "timbreInfo");
                StringBuilder sb6 = new StringBuilder("onTimbreFailed: timbreID = ");
                MJMaterialInfo mJMaterialInfo = timbreInfo.f321275a;
                sb6.append(mJMaterialInfo.f29674b);
                m2.j("TimbreMaterialViewModel", sb6.toString(), null);
                com.tencent.maas.material.g gVar = mJMaterialInfo.f29673a;
                kotlin.jvm.internal.o.f(gVar, "getMaterialScene(...)");
                qo0.d dVarC = qo0.e.c(gVar);
                op0.d dVar = (op0.d) eVar.a(dVarC).f298884a;
                kotlin.jvm.internal.o.g(dVar, "<this>");
                eVar.e(new lo0.k(dVarC.f338341d, new lo0.h(qo0.e.f(dVar, timbreInfo, lo0.i.f298888g))));
            } else {
                rp0.e eVar2 = a0Var.f8436z;
                eVar2.getClass();
                kotlin.jvm.internal.o.g(timbreInfo, "timbreInfo");
                com.tencent.maas.material.g gVar2 = timbreInfo.f321275a.f29673a;
                kotlin.jvm.internal.o.f(gVar2, "getMaterialScene(...)");
                qo0.d dVarC2 = qo0.e.c(gVar2);
                op0.d dVar2 = (op0.d) eVar2.a(dVarC2).f298884a;
                kotlin.jvm.internal.o.g(dVar2, "<this>");
                eVar2.e(new lo0.k(dVarC2.f338341d, new lo0.h(qo0.e.f(dVar2, timbreInfo, lo0.i.f298887f))));
            }
            if (!a0Var.g4() && (mVar = (m) a0Var.f65158w) != null) {
                mVar.C();
            }
            if (a0Var.D.f8462b) {
                com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.O3(a0Var, false, 1, null);
            }
        }
        return f0.f319900a;
    }
}
