package ll;

import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ o f298654d;

    /* renamed from: e */
    public final /* synthetic */ i73.j f298655e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(o oVar, i73.j jVar, Continuation continuation) {
        super(2, continuation);
        this.f298654d = oVar;
        this.f298655e = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f298654d, this.f298655e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h hVar = (h) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        hVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((HashSet) ((oh5.n) this.f298654d.f298666n).getValue()).add(new zs4.c(this.f298655e));
        return f0.f319900a;
    }
}
