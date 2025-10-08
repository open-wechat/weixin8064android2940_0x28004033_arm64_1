package v52;

import com.tencent.mm.plugin.finder.live.FinderLiveViewCallback;

/* loaded from: classes3.dex */
public final class v3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveViewCallback f378688d;

    /* renamed from: e */
    public final /* synthetic */ Integer f378689e;

    /* renamed from: f */
    public final /* synthetic */ int f378690f;

    public v3(FinderLiveViewCallback finderLiveViewCallback, Integer num, int i16) {
        this.f378688d = finderLiveViewCallback;
        this.f378689e = num;
        this.f378690f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.f378688d.q(this.f378689e.intValue(), "bindCheckPrepareLive", this.f378690f);
    }
}
