package qu0;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.p8;
import rg0.j1;
import rg0.m;
import ti1.g1;
import tq4.lf;
import tq4.pf;
import tq4.tg;
import tq4.ug;
import wq4.f36;
import wq4.ft5;
import wq4.hs6;
import wq4.nh5;
import wq4.vg;
import wq4.wg;

/* loaded from: classes7.dex */
public class g extends n1 implements l0, ot.f {

    /* renamed from: m */
    public static e f340165m;

    /* renamed from: d */
    public final v0 f340166d;

    /* renamed from: e */
    public u0 f340167e;

    /* renamed from: f */
    public String f340168f;

    /* renamed from: g */
    public String f340169g;

    /* renamed from: h */
    public String f340170h;

    /* renamed from: i */
    public int f340171i;

    public g(String str, int i16, String str2, int i17, String str3, String str4) {
        this(str, i16, str2, i17, str3);
        ((tg) this.f340166d.getReqObj()).f366669a.f412480m = str4;
    }

    public int K() {
        return ((f) this.f340166d).f340164b.f366672a.f413356z;
    }

    public int L() {
        LinkedList linkedList;
        ft5 ft5Var = ((f) this.f340166d).f340164b.f366672a.f413352v;
        if (ft5Var == null || (linkedList = ft5Var.f399371e) == null || linkedList.size() <= 0) {
            return 30;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f36 f36Var = (f36) it.next();
            if (f36Var.f398751d == 4) {
                return x8.O(f36Var.f398752e, 30);
            }
        }
        return 30;
    }

    public int M() {
        LinkedList linkedList;
        ft5 ft5Var = ((f) this.f340166d).f340164b.f366672a.f413352v;
        if (ft5Var == null || (linkedList = ft5Var.f399371e) == null || linkedList.size() <= 0) {
            return 0;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f36 f36Var = (f36) it.next();
            if (f36Var.f398751d == 5) {
                return x8.O(f36Var.f398752e, 0);
            }
        }
        return 0;
    }

    public boolean N() {
        int iO;
        LinkedList linkedList;
        ft5 ft5Var = ((f) this.f340166d).f340164b.f366672a.f413352v;
        if (ft5Var == null || (linkedList = ft5Var.f399371e) == null || linkedList.size() <= 0) {
            iO = 0;
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                f36 f36Var = (f36) it.next();
                if (f36Var.f398751d == 7) {
                    iO = x8.O(f36Var.f398752e, 0);
                    break;
                }
            }
            iO = 0;
        }
        return iO > 0;
    }

    public int O() {
        LinkedList linkedList;
        ft5 ft5Var = ((f) this.f340166d).f340164b.f366672a.f413352v;
        if (ft5Var == null || (linkedList = ft5Var.f399371e) == null || linkedList.size() <= 0) {
            return 3;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f36 f36Var = (f36) it.next();
            if (f36Var.f398751d == 6) {
                return x8.O(f36Var.f398752e, 3);
            }
        }
        return 3;
    }

    public int P() {
        return ((tg) this.f340166d.getReqObj()).f366669a.f412476f;
    }

    public String Q() {
        LinkedList linkedList;
        ft5 ft5Var = ((f) this.f340166d).f340164b.f366672a.f413352v;
        if (ft5Var != null && (linkedList = ft5Var.f399371e) != null && linkedList.size() > 0) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                f36 f36Var = (f36) it.next();
                if (f36Var.f398751d == 14) {
                    return f36Var.f398752e;
                }
            }
        }
        return null;
    }

    public String R() {
        LinkedList linkedList;
        ft5 ft5Var = ((f) this.f340166d).f340164b.f366672a.f413352v;
        if (ft5Var != null && (linkedList = ft5Var.f399371e) != null && linkedList.size() > 0) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                f36 f36Var = (f36) it.next();
                if (f36Var.f398751d == 15) {
                    return f36Var.f398752e;
                }
            }
        }
        return null;
    }

    public String S() {
        return ((f) this.f340166d).f340164b.f366672a.f413340g;
    }

    public String T() {
        return ((f) this.f340166d).f340164b.f366672a.f413341h;
    }

    public void U(hs6 hs6Var) {
        if (hs6Var != null) {
            try {
                vg vgVar = ((tg) this.f340166d.getReqObj()).f366669a;
                nh5 nh5Var = new nh5();
                nh5Var.d(hs6Var.toByteArray());
                vgVar.f412492y = nh5Var;
            } catch (Throwable unused) {
            }
        }
    }

    public void V(String str) {
        ((tg) this.f340166d.getReqObj()).f366669a.f412490w = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        String str;
        this.f340167e = u0Var;
        v0 v0Var = this.f340166d;
        tg tgVar = (tg) v0Var.getReqObj();
        String str2 = tgVar.f366669a.f412475e;
        vg vgVar = tgVar.f366669a;
        if (str2 == null || str2.length() <= 0) {
            m2.e("MicroMsg.NetSceneBindMobileForReg", "doScene getMobile Error: " + vgVar.f412475e, null);
            return -1;
        }
        int i16 = vgVar.f412476f;
        if ((i16 == 6 || i16 == 9) && ((str = vgVar.f412477g) == null || str.length() <= 0)) {
            m2.e("MicroMsg.NetSceneBindMobileForReg", "doScene getVerifyCode Error: " + vgVar.f412475e, null);
            return -1;
        }
        vgVar.G = this.f340168f;
        vgVar.H = this.f340169g;
        vgVar.I = this.f340170h;
        return dispatch(sVar, v0Var, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 145;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        wg wgVar;
        m2.j("MicroMsg.NetSceneBindMobileForReg", "dkidc onGYNetEnd  errType:%d errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
        ug ugVar = (ug) v0Var.getRespObj();
        if (ugVar == null || (wgVar = ugVar.f366672a) == null) {
            m2.j("MicroMsg.NetSceneBindMobileForReg", "summerauth mmtls bindopreg not set as ret:%s", ugVar);
        } else {
            m2.j("MicroMsg.NetSceneBindMobileForReg", "summerauth mmtls bindopreg json:%s", wgVar.toJSON());
            int i19 = ugVar.f366672a.f413353w;
            j1.i();
            j1.u().f345454a.f(47, Integer.valueOf(i19));
            s sVar = j1.n().f345592b.f66669d;
            if (sVar != null) {
                sVar.d1((i19 & 1) == 0);
            }
        }
        if (i17 == 4 && i18 == -301) {
            wg wgVar2 = ugVar.f366672a;
            p8.c(wgVar2.f413343m, wgVar2.f413344n, wgVar2.f413342i, true, wgVar2.D);
            int i26 = this.f340171i - 1;
            this.f340171i = i26;
            if (i26 <= 0) {
                this.f340167e.onSceneEnd(3, -1, "", this);
                return;
            } else {
                doScene(dispatcher(), this.f340167e);
                return;
            }
        }
        if (i17 == 4 && i18 == -240) {
            m2.j("MicroMsg.NetSceneBindMobileForReg", "summerauth bindopreg MM_ERR_AUTO_RETRY_REQUEST redirectCount:%s", Integer.valueOf(this.f340171i));
            int i27 = this.f340171i - 1;
            this.f340171i = i27;
            if (i27 <= 0) {
                this.f340167e.onSceneEnd(3, -1, "", this);
                return;
            } else {
                doScene(dispatcher(), this.f340167e);
                return;
            }
        }
        if (i17 == 4 && i18 == -102) {
            j1.e().j(new d(this, v0Var.getReqObj().getRsaInfo().f366586c));
            return;
        }
        if (i17 == 4 && (i18 == -305 || i18 == -306)) {
            m2.j("MicroMsg.NetSceneBindMobileForReg", "summerauth bindmobilereg MM_ERR_CERT_SWITCH or MM_ERR_ECDHFAIL_ROLLBACK errCode:%d ver:%d", Integer.valueOf(i18), Integer.valueOf(pf.a()));
            doScene(dispatcher(), this.f340167e);
        } else {
            if (i17 != 0 || i18 != 0) {
                this.f340167e.onSceneEnd(i17, i18, str, this);
                return;
            }
            wg wgVar3 = ugVar.f366672a;
            p8.c(wgVar3.f413343m, wgVar3.f413344n, wgVar3.f413342i, false, 0);
            this.f340167e.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(o1 o1Var) {
    }

    public g(String str, int i16, String str2, int i17, String str3) {
        this(str, i16, str2, i17, str3, 0);
    }

    public g(String str, int i16, String str2, int i17, String str3, int i18) {
        String string;
        this.f340167e = null;
        String str4 = "";
        this.f340168f = "";
        this.f340169g = "";
        this.f340170h = "";
        this.f340171i = 2;
        f fVar = new f();
        this.f340166d = fVar;
        tg tgVar = (tg) fVar.getReqObj();
        vg vgVar = tgVar.f366669a;
        vgVar.f412476f = i16;
        vgVar.f412475e = str;
        vgVar.f412477g = str2;
        vgVar.f412489v = i18;
        vgVar.f412478h = i17;
        vgVar.f412479i = str3;
        vgVar.f412485r = k2.d();
        String strE = m.e();
        vg vgVar2 = tgVar.f366669a;
        vgVar2.f412488u = strE;
        if (x8.K0(vgVar2.f412482o) && x8.K0(vgVar2.f412483p)) {
            e eVar = f340165m;
            if (eVar != null) {
                ((g1) eVar).getClass();
                if (a0.f181956k) {
                    string = a3.f181960a.getString(R.string.i7d);
                } else {
                    string = a3.f181960a.getString(R.string.i7c);
                }
                str4 = string;
            }
            vgVar2.f412482o = str4;
            vgVar2.f412483p = lf.f366623d;
        }
        m2.j("MicroMsg.NetSceneBindMobileForReg", "req json %s", vgVar2.toJSON());
    }
}
