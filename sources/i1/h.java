package i1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.p2;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f266117d;

    /* renamed from: e */
    public /* synthetic */ Object f266118e;

    /* renamed from: f */
    public final /* synthetic */ y0.n f266119f;

    /* renamed from: g */
    public final /* synthetic */ w f266120g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(y0.n nVar, w wVar, Continuation continuation) {
        super(2, continuation);
        this.f266119f = nVar;
        this.f266120g = wVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f266119f, this.f266120g, continuation);
        hVar.f266118e = obj;
        return hVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f266117d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f266118e;
            h2 h2Var = ((y0.p) this.f266119f).f428560a;
            g gVar = new g(this.f266120g, x0Var);
            this.f266117d = 1;
            p2 p2Var = (p2) h2Var;
            p2Var.getClass();
            if (p2.k(p2Var, gVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
