package j52;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f277315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f277316e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f277317f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(v1 v1Var, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f277316e = v1Var;
        this.f277317f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f277316e, this.f277317f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f277315d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f277315d = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        v1 v1Var = this.f277316e;
        boolean zIsFinishing = v1Var.getActivity().isFinishing();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zIsFinishing && !v1Var.getActivity().isDestroyed()) {
            ah0.v.V(new y0(this.f277317f, v1Var));
        }
        return f0Var;
    }
}
