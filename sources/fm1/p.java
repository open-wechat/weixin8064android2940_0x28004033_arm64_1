package fm1;

import android.content.IntentFilter;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.l2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.concurrent.ConcurrentHashMap;
import rg0.j1;
import tw4.e1;
import wq4.ql;

/* loaded from: classes10.dex */
public class p implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public MMActivity f231715d;

    /* renamed from: e */
    public cm1.j f231716e;

    /* renamed from: f */
    public String f231717f;

    /* renamed from: r */
    public ql f231726r;

    /* renamed from: s */
    public t f231727s;

    /* renamed from: g */
    public volatile boolean f231718g = false;

    /* renamed from: h */
    public volatile boolean f231719h = false;

    /* renamed from: i */
    public final Object f231720i = new Object();

    /* renamed from: m */
    public boolean f231721m = false;

    /* renamed from: n */
    public boolean f231722n = false;

    /* renamed from: o */
    public volatile float f231723o = -85.0f;

    /* renamed from: p */
    public volatile float f231724p = -1000.0f;

    /* renamed from: q */
    public boolean f231725q = false;

    /* renamed from: t */
    public int f231728t = 60;

    /* renamed from: u */
    public long f231729u = 0;

    /* renamed from: v */
    public long f231730v = 0;

    /* renamed from: w */
    public e4 f231731w = new e4(new q(this), false);

    public final void a(String str, byte[] bArr, float f16, float f17, int i16, boolean z16, boolean z17) {
        j1.n().f345592b.g(new gm1.p0(str, bArr, f16, f17, i16, z16, z17));
    }

    public void b(MMActivity mMActivity, String str, cm1.j jVar, float f16, float f17) {
        this.f231718g = true;
        this.f231715d = mMActivity;
        this.f231717f = str;
        this.f231716e = jVar;
        this.f231723o = f16;
        this.f231724p = f17;
        this.f231721m = jVar.x0().f397573p1;
        this.f231722n = jVar.q0().F;
        this.f231726r = jVar.x0().f397575q1;
        this.f231728t = jVar.x0().f397575q1 == null ? 60 : jVar.x0().f397575q1.f408378e;
        this.f231725q = (jVar.x0().f397575q1 == null || x8.K0(jVar.x0().f397575q1.f408377d)) ? false : true;
        m2.j("MicroMsg.CardLbsOrBluetooth", "init cardId:%s, needLocation:%b, isLocationAuth:%b needBluetooth:%b reportTime:%d", str, Boolean.valueOf(this.f231721m), Boolean.valueOf(this.f231722n), Boolean.valueOf(this.f231725q), Integer.valueOf(this.f231728t));
        if (this.f231721m && !this.f231722n) {
            String str2 = x8.K0(this.f231716e.x0().f397577r1) ? this.f231716e.x0().f397569n : this.f231716e.x0().f397577r1;
            MMActivity mMActivity2 = this.f231715d;
            e1.t(mMActivity2, mMActivity2.getString(R.string.aun, str2), this.f231715d.getString(R.string.yv), new r(this), new s(this));
        }
        if (this.f231725q) {
            m2.j("MicroMsg.CardLbsOrBluetooth", "initBluetoothHelper blueToothInfo.name:%s", this.f231726r.f408377d);
            t tVar = new t(this, null);
            this.f231727s = tVar;
            m2.j("MicroMsg.CardLbsOrBluetooth", "init bluetoothStateListener", null);
            tVar.f231744e = new v(tVar);
            a3.f181960a.registerReceiver(tVar.f231744e, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        }
        d();
        c();
    }

    public void c() {
        boolean z16;
        boolean z17;
        if (!(this.f231721m || this.f231725q)) {
            m2.j("MicroMsg.CardLbsOrBluetooth", "[report]not need report", null);
            return;
        }
        if (this.f231719h) {
            m2.j("MicroMsg.CardLbsOrBluetooth", "isReporting, return", null);
            return;
        }
        this.f231719h = true;
        if (this.f231725q) {
            t tVar = this.f231727s;
            if (tVar == null) {
                m2.e("MicroMsg.CardLbsOrBluetooth", "[needReportBluetooth]bluetoothHelper is null, return", null);
            } else if (!tVar.a().f231758a.equals("") && System.currentTimeMillis() - this.f231729u >= 10000) {
                z16 = true;
            }
            z16 = false;
        } else {
            z16 = false;
        }
        synchronized (this.f231720i) {
            z17 = this.f231722n && this.f231721m && (Float.compare(this.f231723o, -85.0f) != 0 && Float.compare(this.f231724p, -1000.0f) != 0) && (((System.currentTimeMillis() - this.f231730v) > 10000L ? 1 : ((System.currentTimeMillis() - this.f231730v) == 10000L ? 0 : -1)) >= 0);
        }
        Object[] objArr = new Object[5];
        objArr[0] = Boolean.valueOf(this.f231721m);
        objArr[1] = Boolean.valueOf(this.f231722n);
        t tVar2 = this.f231727s;
        objArr[2] = Boolean.valueOf(tVar2 == null ? false : tVar2.f231742c);
        objArr[3] = Boolean.valueOf(z16);
        objArr[4] = Boolean.valueOf(z17);
        m2.j("MicroMsg.CardLbsOrBluetooth", "report needLocation:%b, isLocationAuth:%b, isBluetoothEnable:%b, needReportBluetooth:%b needReportGps:%b", objArr);
        if (z16 && z17) {
            x xVarA = this.f231727s.a();
            m2.j("MicroMsg.CardLbsOrBluetooth", "reportBluetoothAndGps deviceInfo:%s", xVarA);
            a(this.f231717f, xVarA.f231761d, this.f231724p, this.f231723o, xVarA.f231759b, this.f231727s.f231742c, this.f231722n);
            this.f231730v = System.currentTimeMillis();
            this.f231729u = System.currentTimeMillis();
            ((ConcurrentHashMap) this.f231727s.f231743d).clear();
            return;
        }
        if (z16) {
            x xVarA2 = this.f231727s.a();
            m2.j("MicroMsg.CardLbsOrBluetooth", "reportBluetooth deviceInfo:%s", xVarA2);
            a(this.f231717f, xVarA2.f231761d, -1000.0f, -85.0f, xVarA2.f231759b, this.f231727s.f231742c, this.f231722n);
            this.f231729u = System.currentTimeMillis();
            ((ConcurrentHashMap) this.f231727s.f231743d).clear();
            return;
        }
        if (!z17) {
            m2.e("MicroMsg.CardLbsOrBluetooth", "not report", null);
            this.f231719h = false;
        } else {
            m2.j("MicroMsg.CardLbsOrBluetooth", "reportgps", null);
            a(this.f231717f, new byte[0], this.f231724p, this.f231723o, 0, false, this.f231722n);
            this.f231730v = System.currentTimeMillis();
        }
    }

    public void d() {
        if (this.f231721m || this.f231725q) {
            m2.j("MicroMsg.CardLbsOrBluetooth", "start", null);
            if (!this.f231718g) {
                m2.e("MicroMsg.CardLbsOrBluetooth", "isInit:%b", Boolean.valueOf(this.f231718g));
                return;
            }
            if (this.f231721m) {
                m2.j("MicroMsg.CardLbsOrBluetooth", "isGPSEnable:%b isNetworkEnable:%b", Boolean.valueOf(l2.a()), Boolean.valueOf(l2.b()));
            }
            t tVar = this.f231727s;
            if (tVar != null && this.f231725q) {
                tVar.b();
            }
            e();
            j1.n().f345592b.a(2574, this);
        }
    }

    public void e() {
        f();
        int i16 = this.f231728t;
        if (i16 <= 0) {
            m2.e("MicroMsg.CardLbsOrBluetooth", "not to start ReportTimer!", null);
            return;
        }
        long j16 = i16 * 1000;
        this.f231731w.c(j16, j16);
        m2.j("MicroMsg.CardLbsOrBluetooth", "start ReportTimer!", null);
    }

    public void f() {
        m2.j("MicroMsg.CardLbsOrBluetooth", "stop ReportTimer!", null);
        if (this.f231731w.e()) {
            return;
        }
        this.f231731w.d();
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.CardLbsOrBluetooth", "report success, onSceneEnd errType:%d, errCode:%d, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        this.f231719h = false;
    }
}
