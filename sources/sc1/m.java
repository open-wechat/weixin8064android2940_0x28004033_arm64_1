package sc1;

import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;

/* loaded from: classes4.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoadMoreRecyclerView f354716d;

    public m(LoadMoreRecyclerView loadMoreRecyclerView) {
        this.f354716d = loadMoreRecyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f354716d.k1(true);
    }
}
