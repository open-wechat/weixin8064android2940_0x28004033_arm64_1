package a1;

import j1.r4;
import j1.u2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f332e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f333f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f1 f1Var, u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f332e = f1Var;
        this.f333f = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f332e, this.f333f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f331d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVarF = r4.f(new v(this.f332e));
            w wVar = new w(this.f333f);
            this.f331d = 1;
            if (((kotlinx.coroutines.flow.b) jVarF).a(wVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
