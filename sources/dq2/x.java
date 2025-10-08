package dq2;

import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import cq2.p1;
import cq2.w1;
import i14.g0;
import java.util.HashMap;
import java.util.Map;
import rd5.t0;
import rg0.j1;
import vn.v1;

/* loaded from: classes10.dex */
public class x extends a {

    /* renamed from: d */
    public z00.q f215502d;

    @Override // dq2.o
    public boolean E0() {
        boolean zO = dd5.a.o(a3.f181960a, 2);
        ((t0) t0.f344539d).g(new q(this, zO));
        return zO;
    }

    @Override // dq2.o
    public fq2.d L0() {
        return new w1();
    }

    @Override // dq2.o
    public void P0(Object... objArr) {
        if (dd5.a.i(g0.a())) {
            dd5.a.s(g0.a(), false);
            m2.j("MicroMsg.SoterBiometricPayManager", "change to new authkey name", null);
            md5.d.b().a().put(1, g0.d(1));
        }
    }

    @Override // dq2.o
    public void S4(Context context, f fVar, d dVar) {
        m2.j("MicroMsg.SoterBiometricPayManager", "request fingerprint authorize for pay", null);
        if (dVar == null) {
            return;
        }
        k8(context, fVar, new s(this, dVar));
    }

    @Override // dq2.o
    public boolean T4() {
        boolean zO = dd5.a.o(a3.f181960a, 1);
        ((t0) t0.f344539d).g(new r(this, zO));
        m2.j("MicroMsg.SoterBiometricPayManager", "isDeviceHasFingerPrint:%s", Boolean.valueOf(zO));
        return zO;
    }

    @Override // dq2.o
    public boolean T7() {
        boolean zI = dd5.a.i(g0.a());
        m2.j("MicroMsg.SoterBiometricPayManager", "py: hasAuthKey: %b", Boolean.valueOf(zI));
        return zI;
    }

    @Override // dq2.o
    public int W7() {
        return 2;
    }

    public final z00.q b() {
        if (this.f215502d == null) {
            ((u90.o) ((v90.j) n0.c(v90.j.class))).getClass();
            this.f215502d = new e14.m();
        }
        return this.f215502d;
    }

    @Override // dq2.o
    public void cancel() {
        z00.q qVar = this.f215502d;
        if (qVar != null) {
            ((e14.m) qVar).a();
        }
    }

    @Override // dq2.o
    public boolean f1() {
        return dd5.a.k(a3.f181960a, 1);
    }

    @Override // dq2.o
    public boolean g8(Context context) {
        boolean z16 = (v1.f384940h.f384923b & 2) > 0;
        boolean zA = ze4.a.a("MMKV_KEY_SUPPORT_FACE_ID", dd5.a.m(context, 2));
        m2.j("MicroMsg.SoterBiometricPayManager", "is support face: %s, %s", Boolean.valueOf(z16), Boolean.valueOf(zA));
        return z16 && zA;
    }

    @Override // dq2.o
    public void k8(Context context, f fVar, b bVar) {
        z00.n nVar;
        m2.j("MicroMsg.SoterBiometricPayManager", "request fingerprint authorize: %s, %s", Integer.valueOf(fVar.f215476b), fVar.f215475a);
        if (x8.K0(fVar.f215478d)) {
            nVar = null;
        } else {
            nVar = new z00.n();
            nVar.f440921a = fVar.f215478d;
            nVar.f440922b = fVar.f215479e;
            nVar.f440923c = fVar.f215480f;
        }
        z00.n nVar2 = nVar;
        ((e14.m) b()).c(new t(this, bVar), context, fVar.f215476b, 1, fVar.f215475a, nVar2);
    }

    @Override // dq2.o
    public void prepare() {
        m2.j("MicroMsg.SoterBiometricPayManager", "prepare", null);
        fq2.a aVar = (fq2.a) j1.s(fq2.a.class);
        if (aVar.type() != 2) {
            m2.j("MicroMsg.SoterBiometricPayManager", "set soter manager", null);
            p1 p1Var = new p1();
            p1Var.c(this);
            j1.q(fq2.a.class, p1Var);
        } else {
            ((cq2.a) aVar).c(this);
        }
        if (((String) md5.d.b().a().get(1)).equals("WechatAuthKeyPay&null")) {
            m2.j("MicroMsg.SoterBiometricPayManager", "init error, reinit", null);
            md5.d dVarB = md5.d.b();
            dVarB.getClass();
            synchronized (md5.d.class) {
                dVarB.f304368b = false;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1104, 46);
            v90.i iVar = (v90.i) n0.c(v90.i.class);
            p pVar = new p(this);
            ((u90.m) iVar).getClass();
            j14.h.a(true, true, pVar);
        }
    }

    @Override // dq2.o
    public boolean q9() {
        boolean z16 = v1.f384938f.f384979a == 1;
        boolean z17 = v1.f384940h.f384922a;
        boolean zC = jd5.b.c();
        m2.j("MicroMsg.SoterBiometricPayManager", "is support: %s, %s, %s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(zC));
        return (z16 || z17) && zC;
    }

    @Override // dq2.o
    public Map t() {
        HashMap map = new HashMap();
        i14.v vVarA = i14.u.a();
        map.put("cpu_id", vVarA.f266270a);
        map.put("uid", vVarA.f266271b);
        return map;
    }

    @Override // dq2.o
    public boolean u() {
        return dd5.a.k(a3.f181960a, 2);
    }

    @Override // dq2.o
    public boolean u8(Context context) {
        boolean z16 = (v1.f384940h.f384923b & 1) > 0;
        boolean zA = ze4.a.a("MMKV_KEY_SUPPORT_FINGER", dd5.a.m(context, 1));
        m2.j("MicroMsg.SoterBiometricPayManager", "is support finger: %s, %s", Boolean.valueOf(z16), Boolean.valueOf(zA));
        return z16 && zA;
    }

    @Override // dq2.o
    public void w8(boolean z16, boolean z17, boolean z18, Bundle bundle) {
        m2.j("MicroMsg.SoterBiometricPayManager", "on post pay: %s, %s, %s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(z18));
        if (z17 && !z16 && z18) {
            String string = bundle != null ? bundle.getString("pwd") : "";
            int i16 = bundle != null ? bundle.getInt("key_open_biometric_type") : 0;
            if (x8.K0(string)) {
                m2.e("MicroMsg.SoterBiometricPayManager", "no pwd. can not change auth key", null);
            } else {
                tm4.i.f365905a.a("5", "4", "2", "update authkey after pay");
                ((t0) t0.f344539d).j(new w(this, string, i16), 500L);
            }
        }
    }

    @Override // dq2.o
    public void z5(Context context, f fVar, b bVar) {
        m2.j("MicroMsg.SoterBiometricPayManager", "request faceid authorize: %s, %s", Integer.valueOf(fVar.f215476b), fVar.f215475a);
        ((e14.m) b()).c(new u(this, bVar), context, fVar.f215476b, 2, fVar.f215475a, null);
    }
}
