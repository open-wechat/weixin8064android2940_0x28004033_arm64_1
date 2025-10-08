package sf2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k5 f355597d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.l f355598e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(k5 k5Var, oh5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f355597d = k5Var;
        this.f355598e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s5(this.f355597d, this.f355598e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s5 s5Var = (s5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.l lVar = this.f355598e;
        this.f355597d.a("", 0, ((Number) lVar.f319907d).intValue(), (String) lVar.f319908e);
        return oh5.f0.f319900a;
    }
}
