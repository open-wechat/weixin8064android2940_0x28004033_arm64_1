package qi2;

import com.tencent.mm.sdk.platformtools.m2;
import sf2.q6;

/* loaded from: classes2.dex */
public final class z0 implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i1 f337458a;

    public z0(i1 i1Var) {
        this.f337458a = i1Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
    }

    @Override // k75.c
    public boolean onLoadMore() {
        i1 i1Var = this.f337458a;
        i1Var.getClass();
        m2.j("Finder.FinderPaidCollectionPresenter", "requestLoadMore CgiFinderGetTopicFeed", null);
        q6 q6Var = new q6(null, 0, 0L, 0L, 0, null, 63, null);
        q6Var.f355544b = 16;
        m mVar = i1Var.f337341f;
        q6Var.f355546d = mVar != null ? mVar.m() : 0L;
        q6Var.f355543a = i1Var.f337342g;
        kotlinx.coroutines.l.d(i1Var.f337340e, null, null, new g1(i1Var, q6Var, null), 3, null);
        return true;
    }
}
