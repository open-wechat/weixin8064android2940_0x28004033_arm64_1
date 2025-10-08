package x03;

import android.hardware.SensorManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class f0 {

    /* renamed from: j, reason: collision with root package name */
    public ru0.e f419215j;

    /* renamed from: b, reason: collision with root package name */
    public final e0 f419207b = new e0(this);

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f419208c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public double f419209d = 900.0d;

    /* renamed from: e, reason: collision with root package name */
    public double f419210e = 900.0d;

    /* renamed from: f, reason: collision with root package name */
    public double f419211f = -1000.0d;

    /* renamed from: g, reason: collision with root package name */
    public double f419212g = -1000.0d;

    /* renamed from: h, reason: collision with root package name */
    public double f419213h = 0.0d;

    /* renamed from: i, reason: collision with root package name */
    public boolean f419214i = false;

    /* renamed from: k, reason: collision with root package name */
    public final ru0.c f419216k = new c0(this);

    /* renamed from: a, reason: collision with root package name */
    public final SensorManager f419206a = (SensorManager) a3.f181960a.getSystemService("sensor");

    public void a(d0 d0Var) {
        HashSet hashSet = this.f419208c;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() != null && ((d0) weakReference.get()).equals(d0Var)) {
                return;
            }
        }
        hashSet.add(new WeakReference(d0Var));
        m2.j("MicroMsg.OrientationSensorMgr", "registerSensorListener %d", Integer.valueOf(hashSet.size()));
        if (hashSet.size() == 1) {
            m2.j("MicroMsg.OrientationSensorMgr", "registerSensor ", null);
            if (this.f419215j == null) {
                ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
                this.f419215j = ru0.p.d();
            }
            ((ru0.p) this.f419215j).h(this.f419216k, true);
            SensorManager sensorManager = this.f419206a;
            sensorManager.registerListener(this.f419207b, sensorManager.getDefaultSensor(3), 1);
        }
    }

    public final void b() {
        m2.j("MicroMsg.OrientationSensorMgr", "unregisterSensor ", null);
        this.f419206a.unregisterListener(this.f419207b);
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().k(this.f419216k);
    }

    public void c(d0 d0Var) {
        HashSet hashSet = this.f419208c;
        if (hashSet == null || d0Var == null) {
            return;
        }
        Iterator it = hashSet.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference != null && weakReference.get() != null && ((d0) weakReference.get()).equals(d0Var)) {
                hashSet.remove(weakReference);
                break;
            }
        }
        m2.j("MicroMsg.OrientationSensorMgr", "unregisterSensorListener %d", Integer.valueOf(hashSet.size()));
        if (hashSet.size() == 0) {
            b();
        }
    }
}
