package bg2;

import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveFeedLoader;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class i1 implements k75.c {

    /* renamed from: a */
    public final /* synthetic */ q1 f15536a;

    public i1(q1 q1Var) {
        this.f15536a = q1Var;
    }

    @Override // k75.c
    public void a(boolean z16) {
        ((v0) this.f15536a.f15598f).onRefresh();
    }

    @Override // k75.c
    public boolean onLoadMore() {
        v0 v0Var = (v0) this.f15536a.f15598f;
        ph2.b bVar = v0Var.f15652r;
        if (bVar != null && bVar.f327333h) {
            m2.j("Finder.NearbyLivePresenter", "onLoadMore return for is preloading.", null);
        } else {
            m2.j("Finder.NearbyLivePresenter", "onLoadMore.", null);
            NearbyLiveFeedLoader nearbyLiveFeedLoader = v0Var.f15657w;
            if (nearbyLiveFeedLoader != null) {
                nearbyLiveFeedLoader.requestLoadMore(v0Var.f15648n);
            }
        }
        return true;
    }
}
