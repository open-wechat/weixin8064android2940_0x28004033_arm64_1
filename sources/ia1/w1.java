package ia1;

import android.net.ConnectivityManager;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public final class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y1 f268873d;

    public w1(y1 y1Var) {
        this.f268873d = y1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jUptimeMillis = this.f268873d.f268898f - SystemClock.uptimeMillis();
        m2.j("MicroMsg.NetworkProvider", "run#unregisterNetworkCallbackTask, timeToUnregisterMs: " + jUptimeMillis, null);
        if (jUptimeMillis > 0) {
            ((rd5.t0) rd5.t0.f344539d).j((Runnable) ((oh5.n) this.f268873d.f268899g).getValue(), jUptimeMillis);
            return;
        }
        m2.j("MicroMsg.NetworkProvider", "run#unregisterNetworkCallbackTask, unregisterNetworkCallback", null);
        try {
            ((ConnectivityManager) ((oh5.n) this.f268873d.f268895c).getValue()).unregisterNetworkCallback((t1) ((oh5.n) this.f268873d.f268897e).getValue());
        } catch (Exception e16) {
            m2.e("MicroMsg.NetworkProvider", "run#unregisterNetworkCallbackTask, unregisterNetworkCallback fail since " + e16, null);
        }
        this.f268873d.f268896d.set(false);
        this.f268873d.f268894b = null;
    }
}
