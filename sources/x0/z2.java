package x0;

import j1.d5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class z2 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ float f419056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f419057e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d5 f419058f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(j1.u2 u2Var, d5 d5Var, Continuation continuation) {
        super(3, continuation);
        this.f419057e = u2Var;
        this.f419058f = d5Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj2).floatValue();
        z2 z2Var = new z2(this.f419057e, this.f419058f, (Continuation) obj3);
        z2Var.f419056d = fFloatValue;
        oh5.f0 f0Var = oh5.f0.f319900a;
        z2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.l.d(((k2.e) this.f419057e.getValue()).d(), null, null, new y2(this.f419058f, this.f419056d, null), 3, null);
        return oh5.f0.f319900a;
    }
}
