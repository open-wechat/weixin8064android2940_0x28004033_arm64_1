package h;

import di5.p;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes15.dex */
public final class h extends l implements p {
    public final /* synthetic */ di5.l L;
    public final /* synthetic */ List M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(di5.l lVar, List list, Continuation continuation) {
        super(2, continuation);
        this.L = lVar;
        this.M = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.L, this.M, continuation);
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
        Result.Companion companion = Result.INSTANCE;
        this.L.invoke(Result.m310boximpl(Result.m311constructorimpl(this.M)));
        return f0.f319900a;
    }
}
