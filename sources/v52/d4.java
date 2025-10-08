package v52;

import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;

/* loaded from: classes3.dex */
public final class d4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f378450e;

    public d4(FinderLiveViewCallback finderLiveViewCallback, boolean z16) {
        this.f378449d = finderLiveViewCallback;
        this.f378450e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t1 t1Var = this.f378449d.f105646h;
        if (t1Var != null) {
            ((r2) t1Var).r(this.f378450e);
        }
    }
}
