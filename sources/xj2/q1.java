package xj2;

import com.tencent.mm.plugin.finder.replay.FinderLiveReplayViewCallback;

/* loaded from: classes3.dex */
public final class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveReplayViewCallback f424217d;

    public q1(FinderLiveReplayViewCallback finderLiveReplayViewCallback) {
        this.f424217d = finderLiveReplayViewCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f424217d.f117986g.P(0);
    }
}
