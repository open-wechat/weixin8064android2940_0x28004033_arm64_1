package p62;

import com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC;

/* loaded from: classes3.dex */
public final class w1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAnchorUIC f325186d;

    public w1(FinderLiveAnchorUIC finderLiveAnchorUIC) {
        this.f325186d = finderLiveAnchorUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderLiveAnchorUIC finderLiveAnchorUIC = this.f325186d;
        if (finderLiveAnchorUIC.f105698q) {
            return;
        }
        finderLiveAnchorUIC.F3();
        finderLiveAnchorUIC.f105698q = true;
    }
}
