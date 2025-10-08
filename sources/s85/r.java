package s85;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f353974e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f353974e = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f353974e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353973d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f353973d = 1;
            int i17 = p0.f353941J;
            p0 p0Var = this.f353974e;
            p0Var.getClass();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new l0(p0Var, null), this);
            if (objG != aVar) {
                objG = f0Var;
            }
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
