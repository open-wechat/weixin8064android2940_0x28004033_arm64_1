package a1;

import j1.p4;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import x0.p2;

/* loaded from: classes12.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f152d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f153e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f154f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(f1 f1Var, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f152d = f1Var;
        this.f153e = i16;
        this.f154f = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f152d, this.f153e, this.f154f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d1 d1Var = (d1) create((p2) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        f1 f1Var = this.f152d;
        z0 z0Var = f1Var.f192a;
        z0Var.a(this.f153e, this.f154f);
        z0Var.f349f = null;
        q qVar = (q) ((p4) f1Var.f203l).getValue();
        if (qVar != null) {
            ((LinkedHashMap) qVar.f288c).clear();
            qVar.f289d = ph5.q0.f327432d;
            qVar.f290e = -1;
            qVar.f291f = 0;
            qVar.f292g = -1;
            qVar.f293h = 0;
        }
        o2.p1 p1Var = f1Var.f201j;
        if (p1Var != null) {
            ((q2.w) p1Var).i();
        }
        return oh5.f0.f319900a;
    }
}
