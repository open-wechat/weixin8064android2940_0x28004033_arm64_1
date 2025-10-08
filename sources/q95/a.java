package q95;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f334005d;

    public a(e eVar) {
        this.f334005d = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        e eVar = this.f334005d;
        eVar.f334010b = jElapsedRealtime;
        m2.j("MicroMsg.VoIPMPSensorController", "device happened shake in time,%s", Long.valueOf(eVar.f334010b));
    }
}
