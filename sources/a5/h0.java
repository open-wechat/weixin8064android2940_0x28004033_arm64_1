package a5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f1047d;

    /* renamed from: e */
    public int f1048e;

    /* renamed from: f */
    public final /* synthetic */ k0 f1049f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(k0 k0Var, Continuation continuation) {
        super(2, continuation);
        this.f1049f = k0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation completion) {
        kotlin.jvm.internal.o.g(completion, "completion");
        h0 h0Var = new h0(this.f1049f, completion);
        h0Var.f1047d = obj;
        return h0Var;
    }

    @Override // di5.p
    public final Object invoke(Object obj, Object obj2) {
        return ((h0) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f1048e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.f1047d;
            Object obj3 = k0.f1064d;
            Object obj4 = k0.f1064d;
            k0 k0Var = this.f1049f;
            if (obj2 == obj4) {
                k0.a(k0Var);
            } else {
                this.f1048e = 1;
                i iVar = (i) k0Var;
                iVar.getClass();
                if (iVar.h((q) obj2, this) == aVar) {
                    return aVar;
                }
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
