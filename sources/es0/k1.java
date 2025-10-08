package es0;

import j1.u2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class k1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f223422d;

    /* renamed from: e */
    public final /* synthetic */ u2 f223423e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f223423e = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k1(this.f223423e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f223422d;
        if (i16 != 0 && i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        do {
            u2 u2Var = this.f223423e;
            u2Var.setValue(Integer.valueOf(((Number) u2Var.getValue()).intValue() + 1));
            this.f223422d = 1;
        } while (kotlinx.coroutines.j1.b(100L, this) != aVar);
        return aVar;
    }
}
