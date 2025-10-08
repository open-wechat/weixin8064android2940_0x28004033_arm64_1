package wg;

import android.content.Intent;
import android.os.Looper;
import com.tencent.matrix.batterycanary.BatteryEventDelegate$startListening$receiver$1;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import xg.f0;

/* loaded from: classes11.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BatteryEventDelegate$startListening$receiver$1 f391872d;

    /* renamed from: e */
    public final /* synthetic */ String f391873e;

    /* renamed from: f */
    public final /* synthetic */ Intent f391874f;

    public s(BatteryEventDelegate$startListening$receiver$1 batteryEventDelegate$startListening$receiver$1, String str, Intent intent) {
        this.f391872d = batteryEventDelegate$startListening$receiver$1;
        this.f391873e = str;
        this.f391874f = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.matrix.batterycanary.stats.k kVar;
        com.tencent.matrix.batterycanary.stats.k kVar2;
        if (this.f391872d.f33969b.n(this.f391873e, false)) {
            t tVar = this.f391872d.f33969b;
            AtomicBoolean atomicBoolean = tVar.f391886i;
            kotlin.jvm.internal.o.d(atomicBoolean);
            t.a(tVar, atomicBoolean.get());
        }
        if (this.f391874f.getIntExtra("status", -1) == 5) {
            t tVar2 = this.f391872d.f33969b;
            tVar2.getClass();
            if (kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
                tVar2.f();
                return;
            } else {
                tVar2.m().post(new o(tVar2));
                return;
            }
        }
        int i16 = dh.m.i(this.f391872d.f33969b.f391878a);
        if (i16 >= 0 && i16 <= 1000) {
            long j16 = i16;
            if (Math.abs(j16 - this.f391872d.f33969b.f391883f) >= 5) {
                t tVar3 = this.f391872d.f33969b;
                tVar3.f391883f = j16;
                f0 f0Var = tVar3.f391887j;
                if (f0Var != null && (kVar2 = (com.tencent.matrix.batterycanary.stats.k) f0Var.i(com.tencent.matrix.batterycanary.stats.k.class)) != null) {
                    HashMap map = new HashMap();
                    map.put("battery-change", Boolean.TRUE);
                    map.put("battery-pct", Integer.valueOf(i16));
                    kVar2.k("BATTERY_STAT", 0, map);
                }
                t tVar4 = this.f391872d.f33969b;
                tVar4.getClass();
                if (kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
                    tVar4.g(i16);
                } else {
                    tVar4.m().post(new p(tVar4, i16));
                }
            }
        }
        try {
            int intExtra = this.f391874f.getIntExtra("temperature", -1);
            if (intExtra < 0 || i16 > 1000) {
                return;
            }
            long j17 = intExtra;
            if (Math.abs(j17 - this.f391872d.f33969b.f391884g) >= 15) {
                t tVar5 = this.f391872d.f33969b;
                tVar5.f391884g = j17;
                f0 f0Var2 = tVar5.f391887j;
                if (f0Var2 != null && (kVar = (com.tencent.matrix.batterycanary.stats.k) f0Var2.i(com.tencent.matrix.batterycanary.stats.k.class)) != null) {
                    int i17 = dh.m.i(kVar.f436284a.d());
                    HashMap map2 = new HashMap();
                    map2.put("battery-temp", Integer.valueOf(intExtra));
                    map2.put("battery-pct", Integer.valueOf(i17));
                    kVar.k("BATTERY_STAT", 0, map2);
                }
                t tVar6 = this.f391872d.f33969b;
                tVar6.getClass();
                if (kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
                    tVar6.i(intExtra);
                } else {
                    tVar6.m().post(new q(tVar6, intExtra));
                }
            }
        } catch (Exception e16) {
            vi.j.f("Matrix.battery.LifeCycle", "get EXTRA_TEMPERATURE failed: " + e16.getMessage(), new Object[0]);
        }
    }
}
