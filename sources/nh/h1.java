package nh;

import android.app.Application;
import android.os.Build;
import android.os.PowerManager;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public final class h1 extends yg.a {

    /* renamed from: b, reason: collision with root package name */
    public final Map f311253b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public Application.ActivityLifecycleCallbacks f311254c;

    /* renamed from: d, reason: collision with root package name */
    public Object f311255d;

    @Override // yg.e3
    public int b() {
        return 0;
    }

    @Override // yg.a, yg.e3
    public void c() {
        PowerManager powerManager;
        super.c();
        this.f311254c = new j1(this);
        com.tencent.mm.sdk.platformtools.i.a().registerActivityLifecycleCallbacks(this.f311254c);
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                if (!qy1.d.g().j("clicfg_battery_thermal_alert", "1", false, true).equals("1") || (powerManager = (PowerManager) this.f436284a.d().getSystemService("power")) == null) {
                    return;
                }
                Object obj = this.f311255d;
                if (obj != null) {
                    try {
                        powerManager.removeThermalStatusListener((PowerManager.OnThermalStatusChangedListener) obj);
                    } catch (Throwable unused) {
                    }
                }
                PowerManager.OnThermalStatusChangedListener onThermalStatusChangedListener = new PowerManager.OnThermalStatusChangedListener() { // from class: nh.h1$$e
                    @Override // android.os.PowerManager.OnThermalStatusChangedListener
                    public final void onThermalStatusChanged(final int i16) {
                        final h1 h1Var = this.f311266a;
                        h1Var.f436284a.f423266f.post(new Runnable() { // from class: nh.h1$$f
                            @Override // java.lang.Runnable
                            public final void run() {
                                h1Var.getClass();
                                StringBuilder sb6 = new StringBuilder("ThermalStatus = ");
                                int i17 = i16;
                                sb6.append(i17);
                                m2.j("Matrix.battery.ModuleJiffiesMonitor", sb6.toString(), null);
                                if (Build.VERSION.SDK_INT < 29) {
                                    List list = yh.p.f436776a;
                                    return;
                                }
                                int i18 = yh.p.f436777b;
                                yh.p.f436777b = i17;
                                if (a3.q()) {
                                    boolean zC = nl.o.c();
                                    boolean z16 = i17 >= 4 && i17 <= 6 && i18 < i17;
                                    if (zC || z16) {
                                        ArrayList arrayList = new ArrayList();
                                        if (zC) {
                                            arrayList.add(Boolean.FALSE);
                                        }
                                        if (z16) {
                                            arrayList.add(Boolean.TRUE);
                                        }
                                        long jCurrentTimeMillis = yh.p.f436778c != 0 ? (System.currentTimeMillis() - yh.p.f436778c) / 60000 : 0L;
                                        xg.b bVarA = xg.b.a();
                                        String strG = yh.i.g();
                                        String strA = yh.t.a();
                                        int iM = dh.m.m(a3.f181960a);
                                        m2.j("Matrix.battery.BatteryReporter", "#reportThermalStatus", null);
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            boolean zBooleanValue = ((Boolean) it.next()).booleanValue();
                                            SparseArray sparseArray = yh.s.f436821a;
                                            yh.s.b(zBooleanValue ? 1 : 0, 5, strG, "duringMin", bVarA.c(), bVarA.d(), "thermalStatus".concat(zBooleanValue ? "Exception" : "Stat"), i17, "lastStatus", i18, "duringMin", jCurrentTimeMillis, strA, "", iM, 0L, 0L, "");
                                            yh.p.f436778c = System.currentTimeMillis();
                                            iM = iM;
                                        }
                                    }
                                }
                            }
                        });
                    }
                };
                this.f311255d = onThermalStatusChangedListener;
                powerManager.addThermalStatusListener(onThermalStatusChangedListener);
            } catch (Exception unused2) {
            }
        }
    }

    @Override // yg.a, yg.e3
    public void e() {
        super.e();
        if (this.f311254c != null) {
            com.tencent.mm.sdk.platformtools.i.a().unregisterActivityLifecycleCallbacks(this.f311254c);
        }
        ((HashMap) this.f311253b).clear();
        if (Build.VERSION.SDK_INT < 29 || this.f311255d == null) {
            return;
        }
        try {
            PowerManager powerManager = (PowerManager) this.f436284a.d().getSystemService("power");
            if (powerManager != null) {
                powerManager.removeThermalStatusListener((PowerManager.OnThermalStatusChangedListener) this.f311255d);
            }
        } catch (Throwable unused) {
        }
        this.f311255d = null;
    }

    @Override // yg.a
    public String i() {
        return "Matrix.battery.ModuleJiffiesMonitor";
    }

    public final void k(l1 l1Var, boolean z16) {
        m2.j("Matrix.battery.ModuleJiffiesMonitor", "traceEnd: " + l1Var.hashCode(), null);
        yg.c1 c1Var = l1Var.f311283c;
        synchronized (l1Var) {
            l1Var.f311284d = true;
            if (!z16) {
                c1Var.l();
            } else if (c1Var instanceof w0) {
                ((w0) c1Var).a();
                c1Var.b();
            }
        }
    }
}
