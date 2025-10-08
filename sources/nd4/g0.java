package nd4;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f310414d;

    public g0(m0 m0Var) {
        this.f310414d = m0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m0 m0Var = this.f310414d;
        m0Var.f310456d = jElapsedRealtime;
        m2.j("MicroMsg.VoIP.VoIPAudioManager", "device happened shake in time,%s", Long.valueOf(m0Var.f310456d));
    }
}
