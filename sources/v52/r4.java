package v52;

import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;

/* loaded from: classes3.dex */
public final class r4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378637d;

    public r4(FinderLiveViewCallback finderLiveViewCallback) {
        this.f378637d = finderLiveViewCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveViewCallback finderLiveViewCallback = this.f378637d;
        androidx.recyclerview.widget.c2 adapter = finderLiveViewCallback.f105652q.getAdapter();
        if ((adapter != null ? adapter.getItemCount() : 0) > 1) {
            finderLiveViewCallback.u(1, 600);
        }
    }
}
