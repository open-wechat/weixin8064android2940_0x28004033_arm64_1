package y0;

import j1.u2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f428566d;

    /* renamed from: e */
    public final /* synthetic */ n f428567e;

    /* renamed from: f */
    public final /* synthetic */ u2 f428568f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(n nVar, u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f428567e = nVar;
        this.f428568f = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f428567e, this.f428568f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f428566d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            h2 h2Var = ((p) this.f428567e).f428560a;
            t tVar = new t(arrayList, this.f428568f);
            this.f428566d = 1;
            p2 p2Var = (p2) h2Var;
            p2Var.getClass();
            if (p2.k(p2Var, tVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
