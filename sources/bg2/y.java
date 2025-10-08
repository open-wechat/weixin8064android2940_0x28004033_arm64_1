package bg2;

import com.tencent.mm.view.refreshLayout.WxRefreshLayout;

/* loaded from: classes9.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRefreshLayout f15667d;

    public y(WxRefreshLayout wxRefreshLayout) {
        this.f15667d = wxRefreshLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f15667d.c();
    }
}
