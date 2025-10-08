package uy2;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.SensorController;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.s7;
import com.tencent.mm.sdk.platformtools.u7;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class l implements s7 {

    /* renamed from: f, reason: collision with root package name */
    public long f376905f = -1;

    /* renamed from: g, reason: collision with root package name */
    public boolean f376906g = false;

    /* renamed from: h, reason: collision with root package name */
    public k f376907h = null;

    /* renamed from: d, reason: collision with root package name */
    public final SensorController f376903d = new SensorController(a3.f181960a);

    /* renamed from: e, reason: collision with root package name */
    public final u7 f376904e = new u7(a3.f181960a);

    @Override // com.tencent.mm.sdk.platformtools.s7
    public void l1(boolean z16) {
        StringBuilder sb6 = new StringBuilder("onSensorEvent, isON:");
        sb6.append(z16);
        sb6.append("  hasSkip:");
        sb6.append(this.f376906g);
        sb6.append(" tick:");
        long j16 = this.f376905f;
        boolean z17 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime() - j16);
        sb6.append("  lt:");
        sb6.append(this.f376905f);
        m2.j("MicroMsg.IPCallSensorManager", sb6.toString(), null);
        if (this.f376906g) {
            this.f376906g = !z16;
            return;
        }
        if (!z16) {
            long j17 = this.f376905f;
            if (j17 != -1 && SystemClock.elapsedRealtime() - j17 > 400) {
                this.f376906g = true;
                return;
            }
        }
        this.f376906g = false;
        m2.j("MicroMsg.IPCallSensorManager", "onSensorEvent, isNeedOffScreen: %b", Boolean.valueOf(z16));
        new e4(new j(this, z16), false).c(50L, 50L);
    }
}
