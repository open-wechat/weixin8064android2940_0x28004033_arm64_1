package xm2;

import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;

/* loaded from: classes13.dex */
public final class fa implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LiveFeedPlayerView f424913d;

    public fa(LiveFeedPlayerView liveFeedPlayerView) {
        this.f424913d = liveFeedPlayerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y72.m mVar = y72.m.f432745a;
        LiveFeedPlayerView liveFeedPlayerView = this.f424913d;
        y72.r rVarF = mVar.f(liveFeedPlayerView.C);
        if (rVarF instanceof y72.i) {
            ((y72.i) rVarF).c();
        }
        liveFeedPlayerView.f122981x = true;
        di5.a aVar = liveFeedPlayerView.f122972o;
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
