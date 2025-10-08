package gu;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f256048d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g2 f256049e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(g2 g2Var, Continuation continuation) {
        super(2, continuation);
        this.f256049e = g2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s1(this.f256049e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f256048d;
        g2 g2Var = this.f256049e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.p1 p1Var = g2Var.f255921g;
            if (p1Var != null) {
                this.f256048d = 1;
                if (p1Var.h(g2Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        g2Var.f255921g = null;
        return oh5.f0.f319900a;
    }
}
