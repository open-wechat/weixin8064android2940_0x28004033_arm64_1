package v52;

import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;

/* loaded from: classes3.dex */
public final class i4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveViewCallback f378508d;

    /* renamed from: e */
    public final /* synthetic */ int f378509e;

    public i4(FinderLiveViewCallback finderLiveViewCallback, int i16) {
        this.f378508d = finderLiveViewCallback;
        this.f378509e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f378508d.u(this.f378509e, -1);
    }
}
