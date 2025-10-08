package az0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import yo.u0;

/* loaded from: classes10.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f10383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f10384e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, u0 u0Var, Continuation continuation) {
        super(2, continuation);
        this.f10383d = cVar;
        this.f10384e = u0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f10383d, this.f10384e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c cVar = this.f10383d;
        u0 u0Var = this.f10384e;
        cVar.f10391i = u0Var;
        if (u0Var.f438078a.f438063a) {
            cVar.f10390h = true;
            StringBuilder sb6 = new StringBuilder("get videoData success mediaId: ");
            bz0.c cVar2 = cVar.f10388f;
            if (cVar2 == null) {
                kotlin.jvm.internal.o.o("sourceConfig");
                throw null;
            }
            sb6.append(cVar2.f18684d);
            cVar.f(sb6.toString());
        } else {
            cVar.f10390h = false;
            StringBuilder sb7 = new StringBuilder("get videoData mediaIdL ");
            bz0.c cVar3 = cVar.f10388f;
            if (cVar3 == null) {
                kotlin.jvm.internal.o.o("sourceConfig");
                throw null;
            }
            sb7.append(cVar3.f18684d);
            sb7.append(" error code: ");
            sb7.append(u0Var.f438078a.f438064b);
            cVar.e(sb7.toString());
        }
        return f0.f319900a;
    }
}
