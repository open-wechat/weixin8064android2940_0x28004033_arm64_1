package af1;

import com.tencent.mm.plugin.appbrand.jsruntime.h0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public final class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s f2869d;

    /* renamed from: e */
    public final /* synthetic */ int f2870e;

    public r(s sVar, int i16) {
        this.f2869d = sVar;
        this.f2870e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f2869d;
        AtomicInteger atomicInteger = sVar.f2889y;
        int i16 = this.f2870e;
        if (atomicInteger.compareAndSet(i16, 0)) {
            m2.j(sVar.f2873f, "stopCustomVideoCaptureIfNeed, release the existBuffer", null);
            h0 h0VarR = sVar.r();
            if (h0VarR != null) {
                ((com.tencent.mm.plugin.appbrand.jsruntime.n) h0VarR).Z(i16);
            }
        }
    }
}
