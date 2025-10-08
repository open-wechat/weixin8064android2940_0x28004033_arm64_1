package qi2;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f337315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderRefreshLayout f337316e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, FinderRefreshLayout finderRefreshLayout, Continuation continuation) {
        super(2, continuation);
        this.f337315d = lVar;
        this.f337316e = finderRefreshLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f337315d, this.f337316e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        g gVar = (g) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        gVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        l lVar = this.f337315d;
        if (!lVar.f337378e.isEmpty()) {
            WxRecyclerAdapter wxRecyclerAdapter = lVar.f337381h;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
            if (!lVar.f337380g) {
                this.f337316e.l();
            }
        }
        return oh5.f0.f319900a;
    }
}
