package si3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import tw4.u7;

/* loaded from: classes3.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f356550d;

    /* renamed from: e */
    public final /* synthetic */ n0 f356551e;

    /* renamed from: f */
    public final /* synthetic */ String f356552f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(n0 n0Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f356551e = n0Var;
        this.f356552f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f356551e, this.f356552f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f356550d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        n0 n0Var = this.f356551e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f356550d = 1;
            n0Var.getClass();
            kotlinx.coroutines.o0 o0Var = p1.f293214a;
            Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new m0(false, n0Var, null), this);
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
        u7.g(n0Var.f356593d.getContext(), this.f356552f);
        return f0Var;
    }
}
