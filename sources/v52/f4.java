package v52;

import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;

/* loaded from: classes3.dex */
public final class f4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f378468d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveViewCallback f378469e;

    public f4(int i16, FinderLiveViewCallback finderLiveViewCallback) {
        this.f378468d = i16;
        this.f378469e = finderLiveViewCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("lxltest onSelectLive step2 pos:");
        int i16 = this.f378468d;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveViewCallback", sb6.toString(), null);
        this.f378469e.u(i16, -1);
    }
}
