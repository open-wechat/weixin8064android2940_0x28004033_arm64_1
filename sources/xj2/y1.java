package xj2;

import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;

/* loaded from: classes14.dex */
public final class y1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveThumbPlayerProxy f424262d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f424263e;

    public y1(FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy, String str) {
        this.f424262d = finderLiveThumbPlayerProxy;
        this.f424263e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = this.f424262d;
        if (finderLiveThumbPlayerProxy.isViewFocused) {
            finderLiveThumbPlayerProxy.f118005s = true;
            com.tencent.mm.pluginsdk.ui.h1 videoViewCallback = finderLiveThumbPlayerProxy.getVideoViewCallback();
            if (videoViewCallback != null) {
                videoViewCallback.H5("", this.f424263e, Boolean.FALSE);
            }
        }
    }
}
