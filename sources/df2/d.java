package df2;

import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;

/* loaded from: classes2.dex */
public final class d implements k75.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f210913a;

    public d(k kVar) {
        this.f210913a = kVar;
    }

    @Override // k75.c
    public void a(boolean z16) {
        this.f210913a.B3().requestRefresh();
    }

    @Override // k75.c
    public boolean onLoadMore() {
        return BaseFeedLoader.requestLoadMore$default(this.f210913a.B3(), false, 1, null);
    }
}
