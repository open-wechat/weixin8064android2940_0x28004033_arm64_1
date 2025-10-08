package kn1;

import android.os.BatteryManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public long f291721a;

    /* renamed from: b, reason: collision with root package name */
    public q3 f291722b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f291723c;

    /* renamed from: d, reason: collision with root package name */
    public final BatteryManager f291724d;

    public b() {
        Object systemService = a3.f181960a.getSystemService("batterymanager");
        o.e(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
        this.f291724d = (BatteryManager) systemService;
        this.f291721a = 0L;
        this.f291722b = new q3("ScreenCast_batteryCounter");
    }

    public final void a() {
        this.f291723c = true;
        q3 q3Var = this.f291722b;
        if ((q3Var != null && q3Var.isQuit()) || !this.f291723c) {
            this.f291721a = 0L;
            this.f291722b = new q3("ScreenCast_batteryCounter");
            a();
        } else {
            q3 q3Var2 = this.f291722b;
            if (q3Var2 != null) {
                q3Var2.postDelayed(new a(this), 1000L);
            }
        }
    }
}
