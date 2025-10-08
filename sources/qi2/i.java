package qi2;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f337331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f337332e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f337333f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderRefreshLayout f337334g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, int i16, List list, FinderRefreshLayout finderRefreshLayout, Continuation continuation) {
        super(2, continuation);
        this.f337331d = lVar;
        this.f337332e = i16;
        this.f337333f = list;
        this.f337334g = finderRefreshLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f337331d, this.f337332e, this.f337333f, this.f337334g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        l lVar = this.f337331d;
        WxRecyclerAdapter wxRecyclerAdapter = lVar.f337381h;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyItemRangeInserted(this.f337332e, this.f337333f.size());
        }
        lVar.getClass();
        FinderRefreshLayout finderRefreshLayout = this.f337334g;
        finderRefreshLayout.f(true);
        if (!lVar.f337380g) {
            finderRefreshLayout.E(true);
        }
        return oh5.f0.f319900a;
    }
}
