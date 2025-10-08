package ir0;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f272081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f272082e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f272082e = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f272082e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f272081d;
        d0 d0Var = this.f272082e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i iVar = d0Var.f272090f;
            hi3.q qVar = d0Var.f272089e;
            this.f272081d = 1;
            obj = iVar.a(qVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        b0 b0Var = new b0(d0Var, (List) obj, null);
        this.f272081d = 2;
        if (kotlinx.coroutines.l.g(f3Var, b0Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
