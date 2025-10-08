package nl;

import android.os.SystemClock;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes11.dex */
public class x extends com.tencent.matrix.lifecycle.g {

    /* renamed from: b, reason: collision with root package name */
    public long f312631b = 0;

    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        m2.j("MicroMsg.NotifyPowerInspector", "bg", null);
        this.f312631b = SystemClock.uptimeMillis();
        ((t0) t0.f344539d).h(new Runnable() { // from class: nl.x$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f312632d.getClass();
                synchronized ("MicroMsg.NotifyPowerInspector") {
                    ((t0) t0.f344539d).A("MicroMsg.NotifyPowerInspector");
                    w.a();
                }
            }
        }, "MicroMsg.NotifyPowerInspector");
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        m2.j("MicroMsg.NotifyPowerInspector", "fg", null);
        ((t0) t0.f344539d).h(new Runnable() { // from class: nl.x$$b
            @Override // java.lang.Runnable
            public final void run() {
                x xVar = this.f312633d;
                xVar.getClass();
                synchronized ("MicroMsg.NotifyPowerInspector") {
                    ((t0) t0.f344539d).A("MicroMsg.NotifyPowerInspector");
                }
                final long jUptimeMillis = xVar.f312631b > 0 ? SystemClock.uptimeMillis() - xVar.f312631b : 0L;
                ((t0) t0.f344539d).k(new Runnable() { // from class: nl.x$$c
                    @Override // java.lang.Runnable
                    public final void run() {
                        long j16 = jUptimeMillis;
                        synchronized ("MicroMsg.NotifyPowerInspector") {
                            if (!AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
                                if (j16 > 0) {
                                    long jMax = Math.max(1L, j16 / 60000);
                                    if (vs4.c.a() || jMax > 10) {
                                        w.j(jMax, false);
                                    }
                                }
                                w.a();
                            }
                        }
                    }
                }, 10000L, "MicroMsg.NotifyPowerInspector");
            }
        }, "MicroMsg.NotifyPowerInspector");
    }
}
