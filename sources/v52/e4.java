package v52;

import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;

/* loaded from: classes3.dex */
public final class e4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378460d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f378461e;

    public e4(FinderLiveViewCallback finderLiveViewCallback, boolean z16) {
        this.f378460d = finderLiveViewCallback;
        this.f378461e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t1 t1Var = this.f378460d.f105646h;
        if (t1Var != null) {
            ((r2) t1Var).r(this.f378461e);
        }
    }
}
