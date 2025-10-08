package v64;

import android.os.HandlerThread;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f379477d;

    public m(n nVar) {
        this.f379477d = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jElapsedRealtime;
        n nVar = this.f379477d;
        long j16 = nVar.f379489v;
        if (this.f379477d.F > 0) {
            boolean z16 = x8.f182599a;
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.f379477d.F;
        } else {
            jElapsedRealtime = 33;
        }
        nVar.f379489v = j16 + jElapsedRealtime;
        n nVar2 = this.f379477d;
        di5.p pVar = nVar2.f379450g;
        if (pVar != null) {
            pVar.invoke(Long.valueOf(nVar2.f379489v), this.f379477d);
        }
        long j17 = this.f379477d.f379489v;
        n nVar3 = this.f379477d;
        if (j17 >= nVar3.f379479l) {
            if (!nVar3.f379490w || !nVar3.f379491x) {
                m2.j(this.f379477d.f379478k, "updateProgressTask play to end", null);
                n nVar4 = this.f379477d;
                q3 q3Var = nVar4.f379487t;
                if (q3Var != null) {
                    q3Var.removeCallbacksAndMessages(null);
                }
                HandlerThread handlerThread = nVar4.f379488u;
                if (handlerThread != null) {
                    handlerThread.quit();
                }
                nVar4.f379488u = null;
                nVar4.f379487t = null;
                synchronized (nVar4) {
                    if (!nVar4.A) {
                        m2.j(nVar4.f379478k, "invokeOnPlayFinished", null);
                        ah0.v.V(new e(nVar4));
                        nVar4.A = true;
                    }
                }
                return;
            }
            m2.j(this.f379477d.f379478k, "updateProgressTask loop to first", null);
            this.f379477d.f379489v = 0L;
        }
        if (this.f379477d.f379491x) {
            n nVar5 = this.f379477d;
            nVar5.getClass();
            boolean z17 = x8.f182599a;
            nVar5.F = SystemClock.elapsedRealtime();
            q3 q3Var2 = nVar5.f379487t;
            Runnable runnable = nVar5.E;
            if (q3Var2 != null) {
                q3Var2.removeCallbacks(runnable);
            }
            q3 q3Var3 = nVar5.f379487t;
            if (q3Var3 != null) {
                q3Var3.postDelayed(runnable, 33L);
            }
        }
    }
}
