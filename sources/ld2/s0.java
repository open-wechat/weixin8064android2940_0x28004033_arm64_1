package ld2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class s0 extends vh5.l implements di5.l {

    /* renamed from: d */
    public int f297787d;

    /* renamed from: e */
    public final /* synthetic */ v0 f297788e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(v0 v0Var, Continuation continuation) {
        super(1, continuation);
        this.f297788e = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new s0(this.f297788e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((s0) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f297787d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f297787d = 1;
            obj = v0.N3(this.f297788e, 1, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
