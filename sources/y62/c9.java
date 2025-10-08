package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f430358d;

    /* renamed from: e */
    public final /* synthetic */ l9 f430359e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(l9 l9Var, Continuation continuation) {
        super(2, continuation);
        this.f430359e = l9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c9(this.f430359e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430358d;
        l9 l9Var = this.f430359e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (((zd2.v0) l9Var.business(zd2.v0.class)).W4()) {
                this.f430358d = 1;
                if (l9.O3(l9Var, this) == aVar) {
                    return aVar;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        l9.N3(l9Var, "checkDataPanel");
        return oh5.f0.f319900a;
    }
}
