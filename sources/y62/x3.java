package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class x3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f432120d;

    /* renamed from: e */
    public final /* synthetic */ y3 f432121e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(y3 y3Var, Continuation continuation) {
        super(2, continuation);
        this.f432121e = y3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x3(this.f432121e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432120d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            sd5.a aVar2 = sd5.a.f354954f;
            w3 w3Var = new w3(this.f432121e, null);
            this.f432120d = 1;
            if (kotlinx.coroutines.l.g(aVar2, w3Var, this) == aVar) {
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
