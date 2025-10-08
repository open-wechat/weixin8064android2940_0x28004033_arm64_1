package l41;

import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.jsapi.bluetooth.sdk.scan.ScanSettingsCompat;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class i {

    /* renamed from: b */
    public final Context f295654b;

    /* renamed from: c */
    public x f295655c;

    /* renamed from: d */
    public Map f295656d;

    /* renamed from: h */
    public List f295660h;

    /* renamed from: j */
    public BroadcastReceiver f295662j;

    /* renamed from: o */
    public volatile k41.l f295667o;

    /* renamed from: a */
    public final String f295653a = "MicroMsg.Ble.BleScanWorker#" + hashCode();

    /* renamed from: e */
    public final AtomicBoolean f295657e = new AtomicBoolean(false);

    /* renamed from: f */
    public final AtomicBoolean f295658f = new AtomicBoolean(false);

    /* renamed from: g */
    public final Handler f295659g = new Handler();

    /* renamed from: i */
    public final Runnable f295661i = new c(this);

    /* renamed from: k */
    public volatile h f295663k = null;

    /* renamed from: l */
    public final Runnable f295664l = new d(this);

    /* renamed from: m */
    public int f295665m = -1;

    /* renamed from: n */
    public volatile v f295666n = p.f295673a;

    public i(Context context) {
        this.f295654b = context;
    }

    public static ScanSettingsCompat a(String str) {
        str.getClass();
        switch (str) {
            case "medium":
                return new ScanSettingsCompat(1, 1, 0L, null);
            case "low":
                return new ScanSettingsCompat(0, 1, 0L, null);
            case "high":
                return new ScanSettingsCompat(2, 1, 0L, null);
            default:
                return a(oa.b.MEDIUM);
        }
    }

    public final synchronized void b() {
        if (this.f295654b == null) {
            m2.s(this.f295653a, "initBroadcaseListener, context is null", null);
            return;
        }
        if (this.f295662j == null) {
            m2.j(this.f295653a, "bluetoothStateListener init", null);
            this.f295662j = new f(this);
            this.f295654b.registerReceiver(this.f295662j, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0092  */
    /* JADX WARN: Type inference failed for: r2v20, types: [l41.u] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(l41.h r25) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l41.i.c(l41.h):void");
    }

    public synchronized k41.m d() {
        if (this.f295658f.get() && this.f295655c != null) {
            if (!this.f295657e.get()) {
                m2.s(this.f295653a, "not scan", new Object[0]);
                return k41.m.f286144e;
            }
            BluetoothAdapter bluetoothAdapterD = m41.b.d();
            if (bluetoothAdapterD != null && m41.b.b()) {
                m2.s(this.f295653a, "stopBleScan, stopScan", new Object[0]);
                this.f295657e.set(false);
                x xVar = this.f295655c;
                ((j) m.f295670a).getClass();
                k kVar = (k) j.f295668a.remove(xVar);
                if (kVar != null) {
                    if (bluetoothAdapterD.getBluetoothLeScanner() == null) {
                        m2.e("MicroMsg.ble.BleScannerCompat", "bluetoothscanner is null, return", null);
                    } else {
                        bluetoothAdapterD.getBluetoothLeScanner().stopScan(kVar);
                    }
                }
                if (g41.b.a().f236001e) {
                    u uVar = (u) n0.c(u.class);
                    if (uVar == null) {
                        uVar = o.f295672d;
                    }
                    uVar.v8(this.f295665m);
                    this.f295665m = -1;
                    this.f295659g.removeCallbacks(this.f295664l);
                }
                return k41.m.f286144e;
            }
            m2.e(this.f295653a, "BluetoothAdapter is null, err", new Object[0]);
            return k41.m.f286148i;
        }
        return k41.m.f286147h;
    }
}
