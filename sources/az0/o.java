package az0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f10411d;

    /* renamed from: e */
    public final /* synthetic */ p f10412e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, Continuation continuation) {
        super(2, continuation);
        this.f10412e = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f10412e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f10411d;
        p pVar = this.f10412e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = ((w) pVar.a(w.class)).f10442g;
            StringBuilder sb6 = new StringBuilder("first play no wait parse to check loadBitmapJob: ");
            sb6.append(q2Var != null ? Boolean.valueOf(((kotlinx.coroutines.a) q2Var).a()) : null);
            pVar.f(sb6.toString());
            if (q2Var != null) {
                this.f10411d = 1;
                if (((b3) q2Var).S(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        n nVar = new n(pVar, null);
        this.f10411d = 2;
        if (kotlinx.coroutines.l.g(f3Var, nVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
