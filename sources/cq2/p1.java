package cq2;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.autogen.events.OpenFingerPrintAuthEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.rn;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class p1 extends a {
    @Override // fq2.a
    public boolean A7(boolean z16, boolean z17, Bundle bundle) {
        m2.j("MicroMsg.SoterAuthMgrImp", "hy: post pay. is fingerprint pay: %b, is pay ok: %b, extInfo: %s", Boolean.valueOf(z16), Boolean.valueOf(z17), bundle);
        this.f205266d.w8(z16, z17, d2.IML.f205294f, bundle);
        return false;
    }

    @Override // fq2.a
    public void D(OpenFingerPrintAuthEvent openFingerPrintAuthEvent, int i16) {
        m2.j("MicroMsg.SoterAuthMgrImp", "hy: soter onOpenFingerprintAuthSuccess", null);
        openFingerPrintAuthEvent.f51944h.f214002e = x9();
        rn rnVar = openFingerPrintAuthEvent.f51944h;
        rnVar.f213998a = x8.K0(rnVar.f214002e) ? 1 : 0;
        rn rnVar2 = openFingerPrintAuthEvent.f51944h;
        rnVar2.f214003f = 2;
        rnVar2.f213999b = "";
        rnVar2.f214000c = "";
        Runnable runnable = openFingerPrintAuthEvent.f51943g.f213934c;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // fq2.a
    public boolean D6() {
        return this.f205266d.H7();
    }

    @Override // fq2.a
    public boolean H6() {
        return this.f205266d.u8(a3.f181960a);
    }

    @Override // fq2.a
    public int L1(fq2.c cVar, int i16, int i17) {
        m2.j("MicroMsg.SoterAuthMgrImp", "start face auth: %s", Integer.valueOf(i16));
        e4 e4Var = new e4(new n1(this, i16, cVar), false);
        long j16 = i16;
        e4Var.c(j16, j16);
        this.f205266d.z5(a3.f181960a, new dq2.f(d2.IML.f205292d, i17 == 2 ? 3 : 1), new o1(this, e4Var, cVar));
        return 0;
    }

    @Override // fq2.a
    public void N7() {
        m2.j("MicroMsg.SoterAuthMgrImp", "hy: soter init fp. Do nothing?? Prepare ASK??", null);
        this.f205266d.prepare();
    }

    @Override // fq2.a
    public int f3(fq2.c cVar, int i16, boolean z16) {
        if (z16) {
            m2.j("MicroMsg.SoterAuthMgrImp", "hy: req restart after fail, but no need", null);
            return 0;
        }
        this.f205266d.k8(a3.f181960a, new dq2.f(d2.IML.f205292d, 1), new m1(this, cVar));
        return 0;
    }

    @Override // fq2.a
    public boolean h1() {
        boolean zT7 = this.f205266d.T7();
        m2.j("MicroMsg.SoterAuthMgrImp", "py: hasAuthKey: %b", Boolean.valueOf(zT7));
        if (!zT7 && this.f205266d.q9()) {
            ((dq2.a) this.f205266d).getClass();
            if ((m0.a() && this.f205266d.T4()) || (((dq2.a) this.f205266d).a() && this.f205266d.E0())) {
                tm4.i.f365905a.a("5", "4", "1", "key invalid when pay");
            }
        }
        return zT7;
    }

    @Override // fq2.a
    public boolean i6() {
        return this.f205266d.g8(a3.f181960a);
    }

    @Override // fq2.a
    public boolean isRoot() {
        return false;
    }

    @Override // fq2.a
    public boolean l0() {
        boolean zE0 = this.f205266d.E0();
        m2.j("MicroMsg.SoterAuthMgrImp", "isDeviceHasFaceID:%s", Boolean.valueOf(zE0));
        return zE0;
    }

    @Override // fq2.a
    public boolean r9() {
        boolean zT4 = this.f205266d.T4();
        m2.j("MicroMsg.SoterAuthMgrImp", "isDeviceHasFingerPrint:%s", Boolean.valueOf(zT4));
        return zT4;
    }

    @Override // fq2.a
    public Map t() {
        return this.f205266d.t();
    }

    @Override // fq2.a
    public int type() {
        return 2;
    }

    @Override // cq2.a, fq2.a
    public boolean u() {
        return this.f205266d.u();
    }

    @Override // fq2.a
    public void userCancel() {
        this.f205266d.cancel();
    }

    @Override // fq2.a
    public void v6(Context context) {
        m2.j("MicroMsg.SoterAuthMgrImp", "hy: start startRigesterSysFP", null);
    }

    @Override // fq2.a
    public boolean v9() {
        return false;
    }

    @Override // cq2.a, fq2.a
    public boolean w2() {
        return this.f205266d.f1();
    }

    @Override // cq2.a, fq2.a
    public String x9() throws JSONException {
        gd5.s sVar = d2.IML.f205295g;
        if (sVar == null) {
            m2.e("MicroMsg.SoterAuthMgrImp", "hy: signature result is null", null);
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("json", sVar.f237640j);
            jSONObject.put("signature", sVar.f237641k);
            jSONObject.put("soter_type", ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().G());
            return jSONObject.toString();
        } catch (JSONException e16) {
            m2.e("MicroMsg.SoterAuthMgrImp", "hy: error when convert to json: %s", e16.toString());
            m2.n("MicroMsg.SoterAuthMgrImp", e16, "", new Object[0]);
            return "";
        }
    }
}
