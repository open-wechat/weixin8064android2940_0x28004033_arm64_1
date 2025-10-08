package jm0;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ l f280975d;

    public i(l lVar) {
        this.f280975d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = x8.f182599a;
        SystemClock.elapsedRealtime();
        l lVar = this.f280975d;
        synchronized (lVar.f280963i) {
            if (!lVar.f280962h && !lVar.f280961g) {
                l.f(this.f280975d);
                String str = this.f280975d.f280978j;
                SystemClock.elapsedRealtime();
                this.f280975d.hashCode();
                return;
            }
            m2.j(lVar.f280978j, "encodeFrame() stop encodeFrame " + lVar.hashCode() + ", isRelease:" + lVar.f280962h + ", isFinishEncode:" + lVar.f280961g, null);
        }
    }
}
