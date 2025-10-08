package xm2;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes14.dex */
public final class j6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f424991d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f424992e;

    public j6(FinderThumbPlayerProxy finderThumbPlayerProxy, String str) {
        this.f424991d = finderThumbPlayerProxy;
        this.f424992e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f424991d;
        if (finderThumbPlayerProxy.isViewFocused) {
            finderThumbPlayerProxy.setBuffering(true);
            pp2.ma videoViewCallback = this.f424991d.getVideoViewCallback();
            if (videoViewCallback != null) {
                videoViewCallback.H5("", this.f424992e, Boolean.valueOf(this.f424991d.isSeeking));
            }
            if (this.f424992e != null) {
                ((rd5.t0) rd5.t0.f344539d).j(new i6(this.f424992e), 20L);
            }
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().f445028a.B();
            FinderThumbPlayerProxy finderThumbPlayerProxy2 = this.f424991d;
            finderThumbPlayerProxy2.G = null;
            t playerBufferController = finderThumbPlayerProxy2.getPlayerBufferController();
            if (playerBufferController != null) {
                AtomicInteger atomicInteger = t.f425178n;
                atomicInteger.incrementAndGet();
                com.tencent.mm.sdk.platformtools.m2.j("FinderBufCtr", "onBufferingStart bufferCount:" + atomicInteger.get(), null);
                playerBufferController.a(playerBufferController.f425186h, "onBufferingStart");
            }
        }
    }
}
