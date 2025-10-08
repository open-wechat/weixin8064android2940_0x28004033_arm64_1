package qi2;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderRefreshLayout f337345d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(FinderRefreshLayout finderRefreshLayout, Continuation continuation) {
        super(2, continuation);
        this.f337345d = finderRefreshLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f337345d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j jVar = (j) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        this.f337345d.f(false);
        return oh5.f0.f319900a;
    }
}
