package xm2;

import com.tencent.mm.plugin.finder.video.FinderLivePlayView;

/* loaded from: classes13.dex */
public final class p3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePlayView f425114d;

    public p3(FinderLivePlayView finderLivePlayView) {
        this.f425114d = finderLivePlayView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        y72.r rVarF = y72.m.f432745a.f(this.f425114d.f122845y);
        if (rVarF instanceof y72.i) {
            ((y72.i) rVarF).c();
        }
    }
}
