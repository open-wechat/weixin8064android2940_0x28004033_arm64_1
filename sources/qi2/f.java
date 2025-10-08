package qi2;

import com.tencent.mm.plugin.finder.view.FinderRefreshLayout;

/* loaded from: classes2.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderRefreshLayout f337311d;

    public f(FinderRefreshLayout finderRefreshLayout) {
        this.f337311d = finderRefreshLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f337311d.c();
    }
}
