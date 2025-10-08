package x03;

import android.os.Looper;
import com.tencent.mm.plugin.location.model.LocationInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import nt0.w1;
import rg0.j1;
import wq4.lj6;
import wq4.py4;
import wq4.xa6;
import wq4.xh0;

/* loaded from: classes13.dex */
public class v0 implements com.tencent.mm.modelbase.u0, xv0.b {

    /* renamed from: f */
    public ru0.e f419278f;

    /* renamed from: g */
    public f0 f419279g;

    /* renamed from: i */
    public String f419281i;

    /* renamed from: n */
    public int f419283n;

    /* renamed from: o */
    public lj6 f419284o;

    /* renamed from: d */
    public int f419276d = 0;

    /* renamed from: e */
    public int f419277e = 1000;

    /* renamed from: h */
    public final HashSet f419280h = new HashSet();

    /* renamed from: m */
    public int f419282m = 1;

    /* renamed from: p */
    public LocationInfo f419285p = new LocationInfo(false);

    /* renamed from: q */
    public boolean f419286q = false;

    /* renamed from: r */
    public boolean f419287r = false;

    /* renamed from: s */
    public boolean f419288s = false;

    /* renamed from: t */
    public int f419289t = this.f419282m;

    /* renamed from: u */
    public String f419290u = "";

    /* renamed from: v */
    public boolean f419291v = false;

    /* renamed from: w */
    public boolean f419292w = false;

    /* renamed from: x */
    public t0 f419293x = null;

    /* renamed from: y */
    public int f419294y = -1;

    /* renamed from: z */
    public boolean f419295z = true;
    public long A = 0;
    public long B = 0;
    public double C = -1000.0d;
    public double D = -1000.0d;
    public int E = -1;
    public final q3 F = new q0(this, Looper.getMainLooper());
    public final ru0.c G = new r0(this);
    public final d0 H = new s0(this);

    public void a(int i16) {
        w03.a aVarC;
        m2.j("MicorMsg.TrackRefreshManager", "track endTrack", null);
        if (c()) {
            a13.a aVar = new a13.a(this.f419281i);
            ((xh0) aVar.f551e.f66620a.f66594a).f414327e = i16;
            j1.d().g(aVar);
            this.f419281i = "";
        }
        if (!x8.K0(this.f419290u) && (aVarC = j0.ya().c(this.f419290u)) != null) {
            aVarC.f388247e.remove(w1.s());
            j0.ya().g(this.f419290u, aVarC.f388247e, aVarC.f388249g, aVarC.f388248f, aVarC.f388250h, null, null);
        }
        x0 x0VarYa = j0.ya();
        w03.b bVar = x0VarYa.f419305b;
        if (bVar != null) {
            bVar.f388253e = "";
        }
        x0VarYa.d(bVar);
        this.f419281i = "";
        this.f419290u = "";
        this.f419286q = false;
        this.f419287r = false;
        this.C = -1000.0d;
        this.D = -1000.0d;
        this.E = -1;
        this.f419294y = -1;
    }

    public boolean b() {
        return c() && this.f419286q;
    }

    public boolean c() {
        return !x8.K0(this.f419281i);
    }

    public final void d() {
        if (!this.f419288s || !this.f419286q || this.f419285p == null) {
            StringBuilder sb6 = new StringBuilder("error to exit refresh isStart: ");
            sb6.append(this.f419288s);
            sb6.append(" isShared: ");
            sb6.append(this.f419286q);
            sb6.append(" ");
            sb6.append(this.f419285p == null);
            m2.e("MicorMsg.TrackRefreshManager", sb6.toString(), null);
            return;
        }
        lj6 lj6Var = this.f419284o;
        if (lj6Var != null) {
            py4 py4Var = lj6Var.f404112e;
            if (py4Var.f407788d != -1000.0d && py4Var.f407789e != -1000.0d) {
                String strS = w1.s();
                xa6 xa6Var = new xa6();
                LocationInfo locationInfo = this.f419285p;
                xa6Var.f414176g = locationInfo.f135918h;
                xa6Var.f414173d = locationInfo.f135915e;
                xa6Var.f414174e = locationInfo.f135916f;
                xa6Var.f414175f = strS;
                lj6 lj6Var2 = this.f419284o;
                lj6Var2.f404111d = strS;
                py4 py4Var2 = lj6Var2.f404112e;
                f0 f0VarFa = j0.fa();
                py4Var2.f407790f = f0VarFa.f419214i ? f0VarFa.f419209d : f0VarFa.f419213h;
                StringBuilder sb7 = new StringBuilder("refreshLoopImpl, [trackRoomId:");
                sb7.append(this.f419281i);
                sb7.append("]");
                int i16 = this.f419282m;
                if (i16 != 0 && i16 != 1 && i16 != 2 && i16 == 3) {
                    StringBuilder sb8 = new StringBuilder("[ trackItem ");
                    sb8.append(xa6Var.f414173d);
                    sb8.append(" ");
                    sb8.append(xa6Var.f414174e);
                    sb8.append(" ]");
                }
                StringBuilder sb9 = new StringBuilder("[ mMyPosiItem ");
                sb9.append(this.f419284o.f404112e.f407788d);
                sb9.append(" ");
                sb9.append(this.f419284o.f404112e.f407789e);
                sb9.append(" ");
                sb9.append(this.f419284o.f404112e.f407790f);
                sb9.append(" ]");
                String str = this.f419281i;
                int i17 = this.f419282m;
                lj6 lj6Var3 = this.f419284o;
                int i18 = this.f419283n + 1;
                this.f419283n = i18;
                j1.d().g(new a13.c(str, i17, lj6Var3, i18, xa6Var));
                return;
            }
        }
        m2.e("MicorMsg.TrackRefreshManager", "error to get my location ", null);
        this.F.sendEmptyMessageDelayed(1, this.f419277e);
    }

    public void e() {
        this.f419292w = false;
        if (c()) {
            ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
            ru0.p pVarD = ru0.p.d();
            this.f419278f = pVarD;
            pVarD.h(this.G, true);
            if (this.f419279g == null) {
                this.f419279g = j0.fa();
            }
            this.f419279g.a(this.H);
            d();
        }
    }

    public void f() {
        m2.j("MicorMsg.TrackRefreshManager", "stop location", null);
        ru0.e eVar = this.f419278f;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.G);
        }
        f0 f0Var = this.f419279g;
        if (f0Var != null) {
            f0Var.c(this.H);
        }
        j1.d().s(q51.o.CTRL_INDEX, this);
        j1.d().s(490, this);
        j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.sensor.q.CTRL_INDEX, this);
        this.f419282m = 1;
        this.f419288s = false;
        this.f419294y = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:659:0x0555  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v2 */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r27, int r28, java.lang.String r29, com.tencent.mm.modelbase.n1 r30) {
        /*
            Method dump skipped, instructions count: 1897
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x03.v0.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
