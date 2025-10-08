package com.tencent.mm.modelsimple;

import android.os.Process;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ManualAuthEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.g7;
import nt0.l8;
import nt0.p8;
import org.xmlpull.v1.XmlPullParserException;
import tq4.hg;
import tq4.ig;
import tq4.pf;
import wq4.ab;
import wq4.bd;
import wq4.f36;
import wq4.ft5;
import wq4.ji4;
import wq4.nh5;
import wq4.qe6;
import wq4.s74;
import wq4.t74;

/* loaded from: classes11.dex */
public class v0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67280d;

    /* renamed from: e */
    public final com.tencent.mm.network.v0 f67281e;

    /* renamed from: f */
    public String f67282f;

    /* renamed from: g */
    public String f67283g;

    /* renamed from: h */
    public final String f67284h;

    /* renamed from: i */
    public int f67285i;

    /* renamed from: m */
    public int f67286m;

    /* renamed from: n */
    public int f67287n;

    /* renamed from: o */
    public int f67288o;

    /* renamed from: p */
    public final String f67289p;

    /* renamed from: q */
    public String f67290q;

    /* renamed from: r */
    public String f67291r;

    /* renamed from: s */
    public String f67292s;

    /* renamed from: t */
    public boolean f67293t;

    public v0(int i16, String str, String str2, String str3) {
        this("", "", i16, str, str2, str3, 0, "", false, false);
    }

    public String K() {
        com.tencent.mm.network.v0 v0Var = this.f67281e;
        return ((ig) ((p8) v0Var).f314421c).f366612a.f408226e == null ? "" : ((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394584s;
    }

    public String L() {
        return ((ig) ((p8) this.f67281e).f314421c).f366612a.f408226e.f394586u;
    }

    public String M() {
        ft5 ft5Var;
        LinkedList linkedList;
        com.tencent.mm.network.v0 v0Var = this.f67281e;
        if (((ig) ((p8) v0Var).f314421c).f366612a.f408226e != null && (ft5Var = ((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394585t) != null && (linkedList = ft5Var.f399371e) != null && linkedList.size() > 0) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                f36 f36Var = (f36) it.next();
                if (f36Var.f398751d == 16) {
                    return f36Var.f398752e;
                }
            }
        }
        return "";
    }

    public byte[] N() {
        com.tencent.mm.network.v0 v0Var = this.f67281e;
        if (((ig) ((p8) v0Var).f314421c).f366612a.f408226e == null) {
            return new byte[0];
        }
        int iQ = Q();
        if (iQ == 3) {
            if (((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394579n != null) {
                return yy0.j1.e(((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394579n.f407840e, new byte[0]);
            }
        } else if (iQ == 1) {
            if (((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394578m != null) {
                return yy0.j1.e(((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394578m.f414623g, new byte[0]);
            }
        } else if (iQ == 2 && ((hg) v0Var.getReqObj()).f366603b.f409664d != null) {
            rg0.j1.b().l().f(x8.U(((hg) v0Var.getReqObj()).f366603b.f409664d.f410534f, 0L), yy0.j1.d(((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394577i));
            return rg0.j1.b().l().e(x8.U(((hg) v0Var.getReqObj()).f366603b.f409664d.f410534f, 0L));
        }
        return new byte[0];
    }

    public String O() {
        com.tencent.mm.network.v0 v0Var = this.f67281e;
        if (((ig) ((p8) v0Var).f314421c).f366612a.f408226e == null || Q() != 1 || ((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394578m == null) {
            return "";
        }
        if (((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394578m.f414620d != null) {
            return ((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394578m.f414620d;
        }
        return null;
    }

    public String P() {
        com.tencent.mm.network.v0 v0Var = this.f67281e;
        if (((ig) ((p8) v0Var).f314421c).f366612a.f408226e == null) {
            return "";
        }
        int iQ = Q();
        if (iQ == 3) {
            if (((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394579n == null) {
                return "";
            }
            String str = ((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394579n.f407839d;
            boolean z16 = x8.f182599a;
            return str == null ? "" : str;
        }
        if (iQ != 1 || ((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394578m == null) {
            return "";
        }
        String str2 = ((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394578m.f414622f;
        boolean z17 = x8.f182599a;
        return str2 == null ? "" : str2;
    }

    public int Q() {
        if (((ig) ((p8) this.f67281e).f314421c).f366612a.f408226e == null) {
            m2.e("MicroMsg.NetSceneManualAuth", "getSecCodeType ERROR AuthSectResp or WxVerifyCodeRespInfo is null", null);
            return 0;
        }
        int i16 = this.f67285i;
        if (i16 != 4) {
            m2.e("MicroMsg.NetSceneManualAuth", "getSecCodeType ERROR errType :%d", Integer.valueOf(i16));
            return 0;
        }
        int i17 = this.f67286m;
        if (i17 == -311) {
            return 2;
        }
        if (i17 == -6) {
            return 1;
        }
        return i17 == -310 ? 3 : 0;
    }

    public int R() {
        ft5 ft5Var;
        LinkedList linkedList;
        com.tencent.mm.network.v0 v0Var = this.f67281e;
        if (((ig) ((p8) v0Var).f314421c).f366612a.f408226e == null || (ft5Var = ((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394585t) == null || (linkedList = ft5Var.f399371e) == null || linkedList.size() <= 0) {
            return 0;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f36 f36Var = (f36) it.next();
            if (f36Var.f398751d == 11) {
                return x8.O(f36Var.f398752e, 0);
            }
        }
        return 0;
    }

    public int S() {
        ft5 ft5Var;
        LinkedList linkedList;
        com.tencent.mm.network.v0 v0Var = this.f67281e;
        if (((ig) ((p8) v0Var).f314421c).f366612a.f408226e == null || (ft5Var = ((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394585t) == null || (linkedList = ft5Var.f399371e) == null || linkedList.size() <= 0) {
            return 0;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f36 f36Var = (f36) it.next();
            if (f36Var.f398751d == 13) {
                return x8.O(f36Var.f398752e, 0);
            }
        }
        return 0;
    }

    public BindWordingContent T() {
        String str;
        LinkedList linkedList;
        com.tencent.mm.network.v0 v0Var = this.f67281e;
        if (((ig) ((p8) v0Var).f314421c).f366612a.f408226e == null) {
            return null;
        }
        ft5 ft5Var = ((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394585t;
        if (ft5Var == null || (linkedList = ft5Var.f399371e) == null || linkedList.size() <= 0) {
            str = null;
        } else {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                f36 f36Var = (f36) it.next();
                if (f36Var.f398751d == 12) {
                    str = f36Var.f398752e;
                    break;
                }
            }
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            return new f().a(str);
        } catch (IOException e16) {
            m2.n("MicroMsg.NetSceneManualAuth", e16, "", new Object[0]);
            return null;
        } catch (XmlPullParserException e17) {
            m2.n("MicroMsg.NetSceneManualAuth", e17, "", new Object[0]);
            return null;
        }
    }

    public String U() {
        return ((ig) ((p8) this.f67281e).f314421c).f366612a.f408227f.f401234h;
    }

    public boolean V() {
        return (((ig) ((p8) this.f67281e).f314421c).f366612a.f408226e.f394589x & 16) != 0;
    }

    public void W(String str) {
        s74 s74Var = ((hg) this.f67281e.getReqObj()).f366603b;
        t74 t74Var = s74Var.f409664d;
        t74Var.f410535g = str;
        t74Var.f410536h = str;
        bd bdVar = s74Var.f409665e.f408810d;
        nh5 nh5Var = new nh5();
        nh5Var.d(new byte[0]);
        bdVar.f395454d = nh5Var;
        this.f67282f = str;
        this.f67283g = str;
    }

    public v0 X(boolean z16) {
        this.f67293t = z16;
        return this;
    }

    public boolean Y() {
        ft5 ft5Var;
        LinkedList linkedList;
        com.tencent.mm.network.v0 v0Var = this.f67281e;
        if (((ig) ((p8) v0Var).f314421c).f366612a.f408226e != null && (ft5Var = ((ig) ((p8) v0Var).f314421c).f366612a.f408226e.f394585t) != null && (linkedList = ft5Var.f399371e) != null && linkedList.size() > 0) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                f36 f36Var = (f36) it.next();
                if (f36Var.f398751d == 18) {
                    if (x8.O(f36Var.f398752e, 0) == 1) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.network.v0 v0Var = this.f67281e;
        s74 s74Var = ((hg) v0Var.getReqObj()).f366603b;
        t74 t74Var = s74Var.f409664d;
        t74Var.f410537i = this.f67290q;
        t74Var.f410538m = this.f67291r;
        s74Var.f409665e.E = this.f67292s;
        this.f67280d = u0Var;
        return dispatch(sVar, v0Var, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return pf.f366649a ? 252 : 701;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws SecurityException, IllegalArgumentException {
        int i19;
        int i26;
        Object[] objArr;
        ab abVar;
        hg hgVar = (hg) v0Var.getReqObj();
        ig igVar = (ig) v0Var.getRespObj();
        qe6 qe6Var = igVar.f366612a;
        if (qe6Var == null || (abVar = qe6Var.f408226e) == null) {
            m2.j("MicroMsg.NetSceneManualAuth", "summerauth mmtls manual not set as ret:%s", Integer.valueOf(igVar.getRetCode()));
        } else {
            int i27 = abVar.f394591z;
            m2.j("MicroMsg.NetSceneManualAuth", "summerauth mmtls manual:%s", Integer.valueOf(i27));
            rg0.j1.i();
            rg0.j1.u().f345454a.f(47, Integer.valueOf(i27));
            com.tencent.mm.network.s sVar = rg0.j1.n().f345592b.f66669d;
            if (sVar != null) {
                sVar.d1((i27 & 1) == 0);
            }
        }
        this.f67285i = i17;
        this.f67286m = i18;
        qe6 qe6Var2 = igVar.f366612a;
        if (qe6Var2 == null) {
            m2.s("MicroMsg.NetSceneManualAuth", "summerauth error unifyAuthResp is null!", null);
            this.f67280d.onSceneEnd(4, -1, "", this);
            ql3.f.INSTANCE.idkeyStat(148L, 3L, 1L, false);
            return;
        }
        int i28 = qe6Var2.f408225d;
        Object[] objArr2 = new Object[11];
        objArr2[0] = this.f67284h;
        objArr2[1] = Integer.valueOf(i17);
        objArr2[2] = Integer.valueOf(i18);
        objArr2[3] = str;
        objArr2[4] = qe6Var2;
        objArr2[5] = Integer.valueOf(i28);
        ab abVar2 = qe6Var2.f408226e;
        objArr2[6] = abVar2;
        objArr2[7] = qe6Var2.f408227f;
        objArr2[8] = qe6Var2.f408228g;
        objArr2[9] = abVar2 == null ? -1 : abVar2.B;
        ab abVar3 = qe6Var2.f408226e;
        objArr2[10] = abVar3 == null ? -1 : abVar3.C;
        m2.j("MicroMsg.NetSceneManualAuth", "summerauth account %s, errType:%d, errCode:%d, errMsg:%s unifyAuthResp:%s, unifyFlag:%d, auth:%s, acct:%s, network:%s  clientSessionKey[%s], serverSessionKey[%s]", objArr2);
        if (i17 == 0 && i18 == 0) {
            if ((i28 & 2) == 0) {
                m2.s("MicroMsg.NetSceneManualAuth", "summerauth acct resp is null and return false!", null);
                this.f67280d.onSceneEnd(4, -1, "", this);
                return;
            }
            wq4.i1 i1Var = qe6Var2.f408227f;
            if (i1Var == null || x8.K0(i1Var.f401230d)) {
                m2.s("MicroMsg.NetSceneManualAuth", "summerauth UserName is null and return false!", null);
                this.f67280d.onSceneEnd(4, -1, "", this);
                return;
            }
            if (p8.a(v0Var) == 2) {
                ql3.f.INSTANCE.idkeyStat(148L, 7L, 1L, false);
                int i29 = this.f67288o + 1;
                this.f67288o = i29;
                if (i29 > 1) {
                    this.f67280d.onSceneEnd(4, -1, "", this);
                    return;
                } else {
                    ((hg) getReqResp().getReqObj()).f366603b.f409665e.f408810d.f395459i = 1;
                    doScene(dispatcher(), this.f67280d);
                    return;
                }
            }
            rg0.j1.e().n();
            Thread.currentThread().getName();
            Process.getThreadPriority(Process.myTid());
            g7.b(igVar.f366612a, false);
            ((sf1.i) bv4.n0.c(sf1.i.class)).f355233d.onAuthResponse(hgVar, igVar, false);
            if (!x8.K0(this.f67284h)) {
                rg0.j1.u().d().x(y2.USERINFO_LAST_LOGIN_USERNAME_STRING, this.f67284h);
                l8.f314322c.d("login_user_name", this.f67284h);
            }
            if (x8.q1((Integer) rg0.j1.u().d().l(15, null)) != 0) {
                ((com.tencent.mm.plugin.zero.y0) ((eo4.f) bv4.n0.c(eo4.f.class))).da().h(10);
            }
            if (i17 == 0 && i18 == 0) {
                m2.j("MicroMsg.NetSceneManualAuth", "publishManualAuthEvent", null);
                ManualAuthEvent manualAuthEvent = new ManualAuthEvent();
                manualAuthEvent.f51837g.f213769a = true;
                manualAuthEvent.e();
            }
            rg0.j1.e().o();
            this.f67280d.onSceneEnd(i17, i18, str, this);
            return;
        }
        if (i17 == 4 && i18 == -301) {
            ql3.f.INSTANCE.idkeyStat(148L, 4L, 1L, false);
            ji4 ji4Var = qe6Var2.f408228g;
            if (ji4Var != null) {
                i26 = 1;
                p8.c(ji4Var.f402404f, ji4Var.f402403e, ji4Var.f402402d, true, ji4Var.f402405g);
                objArr = null;
            } else {
                i26 = 1;
                objArr = null;
                m2.s("MicroMsg.NetSceneManualAuth", "summerauth RedirectIDC but NetworkSectResp is null", null);
            }
            int i36 = this.f67287n - i26;
            this.f67287n = i36;
            if (i36 > 0) {
                m2.j("MicroMsg.NetSceneManualAuth", "summerauth RedirectIDC do scene again redirectCount:%d", Integer.valueOf(i36));
                doScene(dispatcher(), this.f67280d);
                return;
            }
            m2.s("MicroMsg.NetSceneManualAuth", "summerauth err and return with no try!", objArr);
            co.a.makeText(a3.f181960a, a3.f181964e.getString(R.string.a6q) + "(" + i17 + ", " + i18 + ")", 0).show();
            this.f67280d.onSceneEnd(3, -1, "", this);
            return;
        }
        if (this.f67293t) {
            i19 = 4;
        } else {
            i19 = 4;
            if (i17 == 4) {
                if (i18 == -102) {
                    ql3.f.INSTANCE.idkeyStat(148L, 5L, 1L, false);
                    int i37 = v0Var.getReqObj().getRsaInfo().f366586c;
                    m2.j("MicroMsg.NetSceneManualAuth", "summerauth auth MM_ERR_CERT_EXPIRED  getcert now  old ver:%d", Integer.valueOf(i37));
                    rg0.j1.e().j(new t0(this, i37));
                    return;
                }
                i19 = 4;
            }
        }
        if (i17 == i19) {
            if (i18 == -305 || i18 == -306) {
                m2.j("MicroMsg.NetSceneManualAuth", "summerauth auth MM_ERR_CERT_SWITCH or MM_ERR_ECDHFAIL_ROLLBACK errCode:%d ver:%d", Integer.valueOf(i18), Integer.valueOf(pf.a()));
                ql3.f.INSTANCE.idkeyStat(148L, i18 == -305 ? 108L : 109L, 1L, true);
                doScene(dispatcher(), this.f67280d);
                return;
            }
            i19 = 4;
        }
        if (i17 == i19) {
            if (i18 == -217) {
                this.f67280d.onSceneEnd(i17, i18, str, this);
                ql3.f.INSTANCE.idkeyStat(148L, 47L, 1L, false);
                return;
            }
            i19 = 4;
        }
        if (i17 == i19) {
            if (i18 == -218) {
                this.f67280d.onSceneEnd(i17, i18, str, this);
                ql3.f.INSTANCE.idkeyStat(148L, 53L, 1L, false);
                return;
            }
            i19 = 4;
        }
        if (i17 == i19 && i18 == -240) {
            m2.j("MicroMsg.NetSceneManualAuth", "summerauth auth MM_ERR_AUTO_RETRY_REQUEST redirectCount:%s", Integer.valueOf(this.f67287n));
            int i38 = this.f67287n - 1;
            this.f67287n = i38;
            if (i38 <= 0) {
                this.f67280d.onSceneEnd(3, -1, "", this);
                return;
            } else {
                ql3.f.INSTANCE.idkeyStat(148L, 57L, 1L, false);
                doScene(dispatcher(), this.f67280d);
                return;
            }
        }
        m2.s("MicroMsg.NetSceneManualAuth", "summerauth Failed. callback and return now ! [%d ,%d ,%s]", Integer.valueOf(i18), Integer.valueOf(i17), str);
        this.f67280d.onSceneEnd(i17, i18, str, this);
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.idkeyStat(148L, 6L, 1L, false);
        if (!pf.f366649a || i18 == -106) {
            return;
        }
        fVar.idkeyStat(148L, 110L, 1L, false);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 5;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(com.tencent.mm.modelbase.o1 o1Var) {
    }

    public v0(String str, String str2, String str3, int i16) {
        this(str, str2, 0, "", "", "", i16, str3, false, false);
    }

    public v0(String str, String str2, String str3, boolean z16, String str4, int i16) {
        this(str2, str3, 0, "", "", "", i16, str4, z16, false);
        this.f67289p = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x0236  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public v0(java.lang.String r29, java.lang.String r30, int r31, java.lang.String r32, java.lang.String r33, java.lang.String r34, int r35, java.lang.String r36, boolean r37, boolean r38) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.modelsimple.v0.<init>(java.lang.String, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, int, java.lang.String, boolean, boolean):void");
    }
}
