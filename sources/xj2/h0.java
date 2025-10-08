package xj2;

import com.tencent.mm.plugin.finder.live.plugin.xb0;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;

/* loaded from: classes3.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveThumbPlayerProxy f424141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveReplayPluginLayout f424142e;

    public h0(FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy, FinderLiveReplayPluginLayout finderLiveReplayPluginLayout) {
        this.f424141d = finderLiveThumbPlayerProxy;
        this.f424142e = finderLiveReplayPluginLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr = new int[2];
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424141d;
        finderLiveThumbPlayerProxy.getLocationOnScreen(iArr);
        int height = iArr[1] + finderLiveThumbPlayerProxy.getHeight();
        xb0 xb0Var = (xb0) this.f424142e.getPlugin(xb0.class);
        if (xb0Var != null) {
            xb0.v1(xb0Var, height, 0, 2, null);
        }
    }
}
