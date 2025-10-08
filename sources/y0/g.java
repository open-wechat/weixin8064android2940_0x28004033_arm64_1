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
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f428551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f428552e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f428553f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(n nVar, u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f428552e = nVar;
        this.f428553f = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f428552e, this.f428553f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f428551d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ArrayList arrayList = new ArrayList();
            h2 h2Var = ((p) this.f428552e).f428560a;
            f fVar = new f(arrayList, this.f428553f);
            this.f428551d = 1;
            p2 p2Var = (p2) h2Var;
            p2Var.getClass();
            if (p2.k(p2Var, fVar, this) == aVar) {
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
