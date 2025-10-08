package com.tencent.mm.modelsimple;

import android.os.Build;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.jd;
import nt0.l8;
import nt0.p8;
import nt0.s8;
import r53.i3;
import tq4.pf;
import tq4.qh;
import tq4.rh;
import wq4.f36;
import wq4.ft5;
import wq4.lk4;
import wq4.mk4;

/* loaded from: classes11.dex */
public class z0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67309d;

    /* renamed from: e */
    public final com.tencent.mm.network.v0 f67310e;

    /* renamed from: f */
    public final String f67311f;

    /* renamed from: g */
    public final String f67312g;

    /* renamed from: h */
    public final String f67313h;

    /* renamed from: i */
    public final String f67314i;

    /* renamed from: m */
    public final String f67315m;

    /* renamed from: n */
    public final int f67316n;

    /* renamed from: o */
    public final int f67317o;

    /* renamed from: p */
    public final boolean f67318p;

    /* renamed from: q */
    public int f67319q = 2;

    public z0(String str, String str2, String str3, int i16, String str4, String str5, String str6, String str7, String str8, int i17, String str9, String str10, String str11, boolean z16, boolean z17) {
        this.f67318p = true;
        m2.j("MicroMsg.NetSceneReg", "init: use:%s pwd:%s nick:%s bindqq:%d email:%s mobile:%s [%s,%s,%s] regmode:%d alias:%s [%s,%s] force:%b avatar:%b", str, x8.G1(str2), str3, Integer.valueOf(i16), str4, str5, str6, str7, str8, Integer.valueOf(i17), str9, str11, str10, Boolean.valueOf(z16), Boolean.valueOf(z17));
        this.f67317o = i17;
        s8 s8Var = new s8();
        this.f67310e = s8Var;
        qh qhVar = (qh) s8Var.getReqObj();
        boolean z18 = false;
        qhVar.setUin(0);
        lk4 lk4Var = qhVar.f366657a;
        lk4Var.f404158d = str;
        lk4Var.f404159e = x8.A(str2);
        if (i17 == 4) {
            lk4Var.f404159e = str8;
            m2.s("MicroMsg.NetSceneReg", "dkreg rand:" + str8 + " reqMd5:" + lk4Var.f404159e, null);
        }
        lk4Var.f404160f = str3;
        lk4Var.f404161g = i16;
        lk4Var.f404162h = str4;
        lk4Var.f404163i = str5;
        lk4Var.f404164m = str8;
        lk4Var.f404167p = i17;
        lk4Var.f404168q = "" + x8.j0();
        lk4Var.f404171t = vn.w0.o();
        lk4Var.f404169r = k2.d();
        lk4Var.f404165n = 0;
        lk4Var.f404173v = str9;
        lk4Var.f404175x = str11;
        lk4Var.f404174w = str10;
        lk4Var.f404170s = z16 ? 1 : 0;
        lk4Var.f404176y = z17 ? 1 : 0;
        lk4Var.A = rg0.m.e();
        lk4Var.C = vn.w0.c();
        lk4Var.D = vn.w0.i();
        lk4Var.E = a3.f181960a.getSharedPreferences(a3.e(), 0).getString("installreferer", "");
        lk4Var.F = xc3.r.INSTANCE.d3(2);
        lk4Var.H = a3.f181960a.getSharedPreferences(a3.e() + "_google_aid", 4).getString("getgoogleaid", "");
        lk4Var.U = a3.f181961b;
        this.f67311f = str;
        this.f67312g = str3;
        this.f67313h = str4;
        this.f67314i = str5;
        this.f67316n = i16;
        this.f67315m = str9;
        if ((str8 == null || str8.length() <= 0) && (str4 == null || str4.length() <= 0)) {
            z18 = true;
        }
        this.f67318p = z18;
        m2.j("MicroMsg.NetSceneReg", "reg json=%s", lk4Var.toJSON());
    }

    public String K() {
        LinkedList linkedList;
        ft5 ft5Var = ((s8) this.f67310e).f314452b.f366661a.G;
        if (ft5Var != null && (linkedList = ft5Var.f399371e) != null && linkedList.size() > 0) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                f36 f36Var = (f36) it.next();
                if (f36Var.f398751d == 2) {
                    return f36Var.f398752e;
                }
            }
        }
        return "";
    }

    public int L() {
        LinkedList linkedList;
        ft5 ft5Var = ((s8) this.f67310e).f314452b.f366661a.G;
        if (ft5Var == null || (linkedList = ft5Var.f399371e) == null || linkedList.size() <= 0) {
            return 2;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            f36 f36Var = (f36) it.next();
            if (f36Var.f398751d == 3) {
                return x8.O(f36Var.f398752e, 2);
            }
        }
        return 2;
    }

    public String M() {
        LinkedList linkedList;
        ft5 ft5Var = ((s8) this.f67310e).f314452b.f366661a.G;
        if (ft5Var != null && (linkedList = ft5Var.f399371e) != null && linkedList.size() > 0) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                f36 f36Var = (f36) it.next();
                if (f36Var.f398751d == 17) {
                    return f36Var.f398752e;
                }
            }
        }
        return null;
    }

    public String N() {
        return ((s8) this.f67310e).f314452b.f366661a.D;
    }

    public void O(String str) {
        if (x8.K0(str)) {
            return;
        }
        ((qh) this.f67310e.getReqObj()).f366657a.P = str;
        m2.j("MicroMsg.NetSceneReg", "setRegSessionId %s", str);
    }

    public void P(String str) {
        if (x8.K0(str)) {
            return;
        }
        ((qh) this.f67310e.getReqObj()).f366657a.R = str;
        m2.j("MicroMsg.NetSceneReg", "thirdAppTicket %s", str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67309d = u0Var;
        return dispatch(sVar, this.f67310e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 126;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        int i19;
        rh rhVar;
        boolean z16;
        z0 z0Var = this;
        rh rhVar2 = (rh) v0Var.getRespObj();
        mk4 mk4Var = rhVar2.f366661a;
        if (mk4Var != null) {
            int i26 = mk4Var.K;
            m2.j("MicroMsg.NetSceneReg", "summerauth mmtls reg json:%s", mk4Var.toJSON());
            rg0.j1.i();
            rg0.j1.u().f345454a.f(47, Integer.valueOf(i26));
            com.tencent.mm.network.s sVar = rg0.j1.n().f345592b.f66669d;
            if (sVar != null) {
                sVar.d1((i26 & 1) == 0);
            }
        } else {
            m2.j("MicroMsg.NetSceneReg", "summerauth mmtls reg not set as ret:%s", Integer.valueOf(rhVar2.getRetCode()));
        }
        if (i17 == 4 && i18 == -301) {
            mk4 mk4Var2 = rhVar2.f366661a;
            p8.c(mk4Var2.f404978p, mk4Var2.f404982t, mk4Var2.A, true, 0);
            int i27 = z0Var.f67319q - 1;
            z0Var.f67319q = i27;
            if (i27 <= 0) {
                z0Var.f67309d.onSceneEnd(3, -1, "", z0Var);
                return;
            } else {
                z0Var.doScene(dispatcher(), z0Var.f67309d);
                return;
            }
        }
        if (i17 == 4 && i18 == -240) {
            m2.j("MicroMsg.NetSceneReg", "summerauth auth MM_ERR_AUTO_RETRY_REQUEST redirectCount:%s", Integer.valueOf(z0Var.f67319q));
            int i28 = z0Var.f67319q - 1;
            z0Var.f67319q = i28;
            if (i28 <= 0) {
                z0Var.f67309d.onSceneEnd(3, -1, "", z0Var);
                return;
            } else {
                z0Var.doScene(dispatcher(), z0Var.f67309d);
                return;
            }
        }
        if (i17 == 4 && i18 == -102) {
            int i29 = v0Var.getReqObj().getRsaInfo().f366586c;
            m2.j("MicroMsg.NetSceneReg", "summerauth auth MM_ERR_CERT_EXPIRED  getcert now  old ver:%d", Integer.valueOf(i29));
            rg0.j1.e().j(new y0(z0Var, i29));
            return;
        }
        if (i17 == 4 && (i18 == -305 || i18 == -306)) {
            m2.j("MicroMsg.NetSceneReg", "summerauth newreg MM_ERR_CERT_SWITCH or MM_ERR_ECDHFAIL_ROLLBACK errCode:%d ver:%d", Integer.valueOf(i18), Integer.valueOf(pf.a()));
            z0Var.doScene(dispatcher(), z0Var.f67309d);
            return;
        }
        if (i17 != 0 || i18 != 0) {
            z0Var.f67309d.onSceneEnd(i17, i18, str, z0Var);
            return;
        }
        qh qhVar = (qh) v0Var.getReqObj();
        mk4 mk4Var3 = rhVar2.f366661a;
        String str2 = mk4Var3.f404987y;
        int i36 = mk4Var3.f404984v;
        int i37 = qhVar.f366657a.f404167p;
        if (mk4Var3.f404969d == 0 || z0Var.f67318p) {
            i19 = 21;
        } else {
            rg0.j1.i().k(rhVar2.f366661a.f404969d);
            rg0.j1.u().d().w(2, qhVar.f366657a.f404158d);
            rg0.j1.u().d().w(16, 1);
            rg0.j1.u().d().w(52, Integer.valueOf(rhVar2.f366661a.f404984v));
            rg0.j1.u().d().w(340240, Long.valueOf(System.currentTimeMillis()));
            rg0.j1.u().d().w(340241, Boolean.TRUE);
            jd.p(rhVar2.f366661a.M);
            jd.n(rhVar2.f366661a.N);
            jd.j(rhVar2.f366661a.P);
            String str3 = z0Var.f67311f;
            if (str3 != null && str3.length() > 0 && z0Var.f67317o != 1) {
                rhVar2.f366661a.f404980r = str3;
            }
            mk4 mk4Var4 = rhVar2.f366661a;
            mk4Var4.f404974i = z0Var.f67313h;
            mk4Var4.f404981s = 0;
            if (!rg0.j1.a() || rg0.j1.u().d() == null) {
                rhVar = rhVar2;
                z16 = true;
                i19 = 21;
                m2.e("MicroMsg.NetSceneReg", "dkwt ERR: updateProfile acc:%b uin:%s userConfigStg:%s", Boolean.valueOf(rg0.j1.a()), rj.v.a(rg0.j1.b().h()), rg0.j1.u().d());
            } else {
                String str4 = z0Var.f67315m;
                String str5 = z0Var.f67312g;
                String str6 = z0Var.f67314i;
                mk4 mk4Var5 = rhVar2.f366661a;
                String selfUsername = mk4Var5.f404980r;
                String str7 = mk4Var5.f404974i;
                int i38 = mk4Var5.f404981s;
                String str8 = mk4Var5.f404971f;
                rhVar = rhVar2;
                String str9 = mk4Var5.f404972g;
                int i39 = mk4Var5.f404975m;
                int i46 = mk4Var5.f404976n;
                String str10 = mk4Var5.f404970e;
                String str11 = mk4Var5.f404979q;
                String str12 = mk4Var5.f404985w;
                String str13 = mk4Var5.f404973h;
                int i47 = z0Var.f67316n;
                z16 = true;
                m2.j("MicroMsg.HandleAuthResponse", "dkwt updateProfile user:%s alias:%s qq:%s nick:%s email:%s mobile:%s status:%d offuser:%s offnick:%s pushmail:%d sendCard:%d session:%s fsurl:%s pluginFlag:%d atuhkey:%s a2:%s newa2:%s kisd:%s safedev:%d MicroBlog:%s emailpwd:%d", selfUsername, str4, rj.v.a(i47), str5, str7, str6, Integer.valueOf(i38), str8, str9, Integer.valueOf(i39), Integer.valueOf(i46), x8.G1(str10), str11, 0, x8.G1(str12), x8.G1(null), x8.G1(null), x8.G1(null), -1, str13, 0);
                r2 r2VarD = rg0.j1.u().d();
                l8 l8Var = l8.f314322c;
                l8Var.d("login_weixin_username", selfUsername);
                l8Var.d("last_login_nick_name", str5);
                l8Var.c(str6, i47, str7);
                r2VarD.w(2, selfUsername);
                r2VarD.w(42, str4);
                r2VarD.w(9, Integer.valueOf(i47));
                r2VarD.w(4, str5);
                r2VarD.w(5, str7);
                r2VarD.w(6, str6);
                r2VarD.w(7, Integer.valueOf(i38));
                i19 = 21;
                r2VarD.w(21, str8);
                r2VarD.w(22, str9);
                r2VarD.w(57, 0);
                r2VarD.w(17, Integer.valueOf(i39));
                r2VarD.w(25, Integer.valueOf(i46));
                r2VarD.w(1, str10);
                r2VarD.w(29, str11);
                r2VarD.w(34, 0);
                r2VarD.w(256, Boolean.FALSE);
                m2.j("MicroMsg.HandleAuthResponse", "summerstatus USERINFO_FORCE_UPDATE_AUTH set false", null);
                r2VarD.w(-1535680990, str12);
                r2VarD.w(46, null);
                r2VarD.w(72, null);
                r2VarD.w(64, -1);
                r2VarD.i(true);
                kotlin.jvm.internal.o.g(selfUsername, "selfUsername");
                mh0.g.f304931a.h("USERINFO_USERNAME", selfUsername);
                z0Var = this;
                ((sf1.i) bv4.n0.c(sf1.i.class)).f355233d.onRegResponse(rhVar, z0Var.f67315m, z0Var.f67316n, z0Var.f67312g, z0Var.f67314i, 0);
            }
            rg0.j1.u().d().i(z16);
            int i48 = rhVar.f366661a.f404983u;
        }
        LinkedList linkedList = new LinkedList();
        linkedList.add(new lv0.p(i19, "android-" + Build.VERSION.SDK_INT + "-" + vn.w0.m()));
        ((lv0.b0) ((u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new lv0.q(linkedList));
        z0Var.f67309d.onSceneEnd(i17, i18, str, z0Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 3;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public void setSecurityCheckError(com.tencent.mm.modelbase.o1 o1Var) {
    }
}
