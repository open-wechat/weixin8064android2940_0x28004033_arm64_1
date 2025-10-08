package hg1;

import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f261442d;

    /* renamed from: e */
    public final /* synthetic */ String f261443e;

    /* renamed from: f */
    public final /* synthetic */ Consumer f261444f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, Consumer consumer, Continuation continuation) {
        super(2, continuation);
        this.f261443e = str;
        this.f261444f = consumer;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f261443e, this.f261444f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261442d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z zVar = z.f261454a;
            this.f261442d = 1;
            obj = zVar.e(this.f261443e, this);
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
        u uVar = new u(this.f261444f, (j) obj, null);
        this.f261442d = 2;
        if (kotlinx.coroutines.l.g(f3Var, uVar, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
