package hg1;

import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f261451d;

    /* renamed from: e */
    public final /* synthetic */ String f261452e;

    /* renamed from: f */
    public final /* synthetic */ Consumer f261453f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(String str, Consumer consumer, Continuation continuation) {
        super(2, continuation);
        this.f261452e = str;
        this.f261453f = consumer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f261452e, this.f261453f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261451d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z zVar = z.f261454a;
            this.f261451d = 1;
            obj = zVar.f(this.f261452e, this);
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
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        x xVar = new x(this.f261453f, (j) obj, null);
        this.f261451d = 2;
        if (kotlinx.coroutines.l.g(f3Var, xVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
