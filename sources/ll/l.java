package ll;

import java.util.HashSet;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ o f298661d;

    /* renamed from: e */
    public final /* synthetic */ i73.j f298662e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(o oVar, i73.j jVar, Continuation continuation) {
        super(2, continuation);
        this.f298661d = oVar;
        this.f298662e = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f298661d, this.f298662e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l lVar = (l) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ((HashSet) ((oh5.n) this.f298661d.f298666n).getValue()).remove(new zs4.c(this.f298662e));
        return f0.f319900a;
    }
}
