package qi2;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;
import com.tencent.mm.sdk.platformtools.m2;
import sf2.q6;

/* loaded from: classes2.dex */
public final class e implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ l f337303a;

    /* renamed from: b */
    public final /* synthetic */ FinderRefreshLayout f337304b;

    public e(l lVar, FinderRefreshLayout finderRefreshLayout) {
        this.f337303a = lVar;
        this.f337304b = finderRefreshLayout;
    }

    @Override // k75.c
    public void a(boolean z16) {
        l lVar = this.f337303a;
        lVar.getClass();
        m2.j("Finder.FinderCoursePreviewItemUIC", "requestInit CgiFinderGetTopicFeed", null);
        q6 q6Var = new q6(null, 0, 0L, 0L, 0, null, 63, null);
        q6Var.f355544b = 16;
        m mVar = lVar.f337383m;
        q6Var.f355546d = mVar != null ? mVar.m() : 0L;
        kotlinx.coroutines.l.d(lVar.f337379f, null, null, new h(lVar, q6Var, this.f337304b, null), 3, null);
    }

    @Override // k75.c
    public boolean onLoadMore() {
        l lVar = this.f337303a;
        lVar.getClass();
        m2.j("Finder.FinderCoursePreviewItemUIC", "requestLoadMore CgiFinderGetTopicFeed", null);
        q6 q6Var = new q6(null, 0, 0L, 0L, 0, null, 63, null);
        q6Var.f355544b = 16;
        m mVar = lVar.f337383m;
        q6Var.f355546d = mVar != null ? mVar.m() : 0L;
        q6Var.f355543a = lVar.f337384n;
        kotlinx.coroutines.l.d(lVar.f337379f, null, null, new k(lVar, q6Var, this.f337304b, null), 3, null);
        return true;
    }
}
