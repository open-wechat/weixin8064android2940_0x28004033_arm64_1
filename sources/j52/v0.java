package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f277245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f277246e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f277247f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(v1 v1Var, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f277246e = v1Var;
        this.f277247f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f277246e, this.f277247f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f277245d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f277245d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        v1 v1Var = this.f277246e;
        boolean zIsFinishing = v1Var.getActivity().isFinishing();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zIsFinishing && !v1Var.getActivity().isDestroyed()) {
            ah0.v.V(new u0(this.f277247f, v1Var));
        }
        return f0Var;
    }
}
