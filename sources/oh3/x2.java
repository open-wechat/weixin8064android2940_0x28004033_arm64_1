package oh3;

import android.util.Base64;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import wq4.a96;
import wq4.al0;
import wq4.bl0;
import wq4.em0;
import wq4.fc2;
import wq4.hl0;
import wq4.il0;
import wq4.jl0;
import wq4.lm0;
import wq4.ln2;
import wq4.m52;
import wq4.nm2;
import wq4.om2;
import wq4.po0;
import wq4.qm2;
import wq4.rh4;
import wq4.rm2;
import wq4.s12;
import wq4.sl0;
import wq4.sm2;
import wq4.tm2;
import wq4.um2;
import wq4.vp3;
import wq4.wk0;
import wq4.wm2;
import wq4.zj4;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class x2 {
    public static final void a(xn4.w infoItem) {
        xn4.w wVarK;
        kotlin.jvm.internal.o.g(infoItem, "infoItem");
        for (xn4.h hVar : infoItem.k()) {
            if (hVar.getString(hVar.f329097d + 3).length() < 32) {
                String string = hVar.toString();
                int i16 = hVar.f329097d;
                String strP = g2.p(string, hVar.getInteger(i16 + 2));
                kotlin.jvm.internal.o.f(strP, "genDataId(...)");
                hVar.set(i16 + 3, strP);
            }
            xn4.h0 h0VarL = hVar.L();
            if (h0VarL != null && (wVarK = h0VarL.k()) != null) {
                a(wVarK);
            }
        }
    }

    public static final zk0 b(xn4.h hVar) {
        kotlin.jvm.internal.o.g(hVar, "<this>");
        zk0 zk0Var = new zk0();
        int i16 = hVar.f329097d;
        zk0Var.h0(hVar.getString(i16 + 3));
        zk0Var.R0(hVar.getString(i16 + 0));
        zk0Var.k0(hVar.getInteger(i16 + 2));
        zk0Var.l0(hVar.p());
        zk0Var.j0(hVar.r());
        zk0Var.p0(hVar.getString(i16 + 1));
        zk0Var.J0(hVar.Q());
        zk0Var.f0(hVar.getString(i16 + 5));
        zk0Var.g0(hVar.getString(i16 + 4));
        zk0Var.d0(hVar.getString(i16 + 9));
        zk0Var.e0(hVar.getString(i16 + 8));
        zk0Var.W1 = hVar.d0();
        zk0Var.Y1 = hVar.f0();
        zk0Var.U1 = hVar.g0();
        zk0Var.V1 = hVar.c0();
        zk0Var.X1 = hVar.e0();
        zk0Var.t0(hVar.getString(i16 + 10));
        zk0Var.u0(hVar.getLong(i16 + 11));
        zk0Var.Q0(hVar.getString(i16 + 6));
        zk0Var.O0(hVar.getLong(i16 + 7));
        return zk0Var;
    }

    public static final xn4.v c(wm2 wm2Var) {
        kotlin.jvm.internal.o.g(wm2Var, "<this>");
        xn4.v vVar = new xn4.v();
        String string = wm2Var.getString(0);
        if (string == null) {
            string = "";
        }
        vVar.u(string);
        vVar.y(wm2Var.getInteger(1));
        String string2 = wm2Var.getString(2);
        if (string2 == null) {
            string2 = "";
        }
        vVar.s(string2);
        String string3 = wm2Var.getString(3);
        if (string3 == null) {
            string3 = "";
        }
        vVar.r(string3);
        String string4 = wm2Var.getString(5);
        if (string4 == null) {
            string4 = "";
        }
        vVar.t(string4);
        rm2 rm2Var = (rm2) wm2Var.getCustom(4);
        if (rm2Var != null) {
            xn4.u uVar = new xn4.u();
            String string5 = rm2Var.getString(0);
            if (string5 == null) {
                string5 = "";
            }
            uVar.o(string5);
            uVar.m(rm2Var.getFloat(1));
            uVar.k(rm2Var.getFloat(2));
            vVar.x(uVar);
        }
        po0 po0Var = (po0) wm2Var.getCustom(6);
        if (po0Var != null) {
            xn4.t tVar = new xn4.t();
            String string6 = po0Var.getString(0);
            if (string6 == null) {
                string6 = "";
            }
            tVar.u(string6);
            String string7 = po0Var.getString(1);
            if (string7 == null) {
                string7 = "";
            }
            tVar.s(string7);
            String string8 = po0Var.getString(2);
            if (string8 == null) {
                string8 = "";
            }
            tVar.p(string8);
            tVar.r(po0Var.getLong(4));
            String string9 = po0Var.getString(5);
            tVar.t(string9 != null ? string9 : "");
            vVar.w(tVar);
        }
        return vVar;
    }

    public static final xn4.h d(zk0 zk0Var) {
        om2 om2VarE;
        hl0 hl0VarP;
        a96 a96VarX;
        rh4 rh4VarU;
        wk0 wk0VarB;
        em0 em0VarY;
        sl0 sl0VarW;
        jl0 jl0VarT;
        nm2 nm2VarF;
        tm2 tm2VarK;
        wm2 wm2VarO;
        wm2 wm2VarD;
        ln2 ln2VarM;
        m52 m52VarJ;
        s12 s12VarI;
        um2 um2VarG;
        lm0 lm0VarZ;
        jl0 jl0VarS;
        il0 il0VarR;
        bl0 bl0VarC;
        String strGa;
        com.tencent.mm.modelavatar.q0 q0VarQ0;
        kotlin.jvm.internal.o.g(zk0Var, "<this>");
        xn4.h hVar = new xn4.h();
        int iM = zk0Var.m();
        int i16 = hVar.f329097d;
        hVar.set(i16 + 2, Integer.valueOf(iM));
        hVar.s0(zk0Var.Q());
        String strI = zk0Var.i();
        if (strI == null) {
            strI = "";
        }
        hVar.set(i16 + 3, strI);
        String strB = zk0Var.B();
        if (strB == null) {
            strB = "";
        }
        hVar.H0(strB);
        hVar.o0(zk0Var.p());
        String strK = zk0Var.k();
        if (strK == null) {
            strK = "";
        }
        hVar.p0(strK);
        String strO = zk0Var.o();
        if (strO == null) {
            strO = "";
        }
        hVar.n0(strO);
        String title = zk0Var.getTitle();
        if (title == null) {
            title = "";
        }
        hVar.set(i16 + 0, title);
        String strU = zk0Var.u();
        if (strU == null) {
            strU = "";
        }
        hVar.set(i16 + 1, strU);
        String strG = zk0Var.g();
        if (strG == null) {
            strG = "";
        }
        hVar.set(i16 + 4, strG);
        hVar.f1(zk0Var.getThumbWidth());
        hVar.e1(zk0Var.getThumbHeight());
        String strD = zk0Var.d();
        if (strD == null) {
            strD = "";
        }
        hVar.set(i16 + 8, strD);
        String strF = zk0Var.f();
        if (strF == null) {
            strF = "";
        }
        hVar.set(i16 + 5, strF);
        String strC = zk0Var.c();
        if (strC == null) {
            strC = "";
        }
        hVar.set(i16 + 9, strC);
        hVar.m0(zk0Var.e());
        hVar.t0(zk0Var.w());
        String strP = zk0Var.P();
        if (strP == null) {
            strP = "";
        }
        hVar.c1(strP);
        String strM = zk0Var.M();
        if (strM == null) {
            strM = "";
        }
        hVar.Z0(strM);
        String strO2 = zk0Var.O();
        if (strO2 == null) {
            strO2 = "";
        }
        hVar.a1(strO2);
        String strX = zk0Var.x();
        if (strX == null) {
            strX = "";
        }
        hVar.set(i16 + 12, strX);
        String strY = zk0Var.y();
        if (strY == null) {
            strY = "";
        }
        hVar.set(i16 + 10, strY);
        String strA = zk0Var.A();
        if (strA == null) {
            strA = "";
        }
        hVar.G0(strA);
        hVar.set(i16 + 11, Long.valueOf(zk0Var.z()));
        String strU2 = zk0Var.U();
        if (strU2 == null) {
            strU2 = "";
        }
        hVar.set(i16 + 6, strU2);
        String strS = zk0Var.S();
        if (strS == null) {
            strS = "";
        }
        hVar.d1(strS);
        hVar.set(i16 + 7, Long.valueOf(zk0Var.R()));
        String strX2 = zk0Var.X();
        if (strX2 == null) {
            strX2 = "";
        }
        hVar.j1(strX2);
        String strW = zk0Var.W();
        if (strW == null) {
            strW = "";
        }
        hVar.i1(strW);
        String strY2 = zk0Var.Y();
        if (strY2 == null) {
            strY2 = "";
        }
        hVar.k1(strY2);
        String strZ = zk0Var.Z();
        if (strZ == null) {
            strZ = "";
        }
        hVar.l1(strZ);
        String strA0 = zk0Var.a0();
        if (strA0 == null) {
            strA0 = "";
        }
        hVar.m1(strA0);
        String strB0 = zk0Var.b0();
        if (strB0 == null) {
            strB0 = "";
        }
        hVar.b1(strB0);
        String strT = zk0Var.t();
        if (strT == null) {
            strT = "";
        }
        hVar.V0(strT);
        String strR = zk0Var.r();
        if (strR == null) {
            strR = "";
        }
        hVar.T0(strR);
        String strJ = zk0Var.J();
        if (strJ == null) {
            strJ = "";
        }
        hVar.R0(strJ);
        String strK2 = zk0Var.K();
        if (strK2 == null) {
            strK2 = "";
        }
        hVar.S0(strK2);
        String strS2 = zk0Var.s();
        if (strS2 == null) {
            strS2 = "";
        }
        hVar.U0(strS2);
        hVar.X0(h2.a(zk0Var));
        String strL = zk0Var.L();
        if (strL == null) {
            strL = "";
        }
        hVar.Y0(strL);
        String strG2 = zk0Var.G();
        if (strG2 == null) {
            strG2 = "";
        }
        hVar.P0(strG2);
        String strH = zk0Var.H();
        if (strH == null) {
            strH = "";
        }
        hVar.Q0(strH);
        String strE = zk0Var.E();
        if (strE != null) {
            if (!(strE.length() > 0)) {
                strE = null;
            }
            if (strE != null) {
                xn4.w wVar = new xn4.w();
                wVar.fromXml(strE);
                xn4.h0 h0Var = new xn4.h0();
                h0Var.m(wVar);
                hVar.O0(h0Var);
            }
        }
        String strD2 = zk0Var.D();
        if (strD2 == null) {
            strD2 = "";
        }
        hVar.L0(strD2);
        hVar.E0(zk0Var.C());
        al0 al0VarJ = zk0Var.j();
        if (al0VarJ != null && (bl0VarC = al0VarJ.c()) != null) {
            String appId = bl0VarC.getAppId();
            if (appId == null) {
                appId = "";
            }
            hVar.j0(appId);
            String link = bl0VarC.getLink();
            if (link == null) {
                link = "";
            }
            hVar.I0(link);
            String strB2 = bl0VarC.b();
            if (strB2 == null) {
                strB2 = "";
            }
            hVar.k0(strB2);
            xn4.i iVar = new xn4.i();
            if (!x8.K0(bl0VarC.c()) && !x8.K0(bl0VarC.e())) {
                if (kotlin.jvm.internal.o.b(bl0VarC.c(), bl0VarC.e())) {
                    strGa = bl0VarC.c();
                    kotlin.jvm.internal.o.d(strGa);
                } else {
                    strGa = bl0VarC.e();
                    kotlin.jvm.internal.o.d(strGa);
                }
                String strDa = ((vx2.q) ((wx2.e) bv4.n0.c(wx2.e.class))).da(strGa, 3);
                if (strDa == null) {
                    strDa = "";
                }
                iVar.r(strDa);
            } else if (!x8.K0(bl0VarC.c())) {
                strGa = bl0VarC.c();
                kotlin.jvm.internal.o.f(strGa, "getFromUser(...)");
                String strDa2 = ((vx2.q) ((wx2.e) bv4.n0.c(wx2.e.class))).da(strGa, 3);
                if (strDa2 == null) {
                    strDa2 = "";
                }
                iVar.r(strDa2);
            } else if (!x8.K0(bl0VarC.e())) {
                strGa = bl0VarC.e();
                kotlin.jvm.internal.o.f(strGa, "getRealChatName(...)");
                String strDa3 = ((vx2.q) ((wx2.e) bv4.n0.c(wx2.e.class))).da(strGa, 3);
                if (strDa3 == null) {
                    strDa3 = "";
                }
                iVar.r(strDa3);
            } else if (x8.K0(bl0VarC.d())) {
                strGa = "";
            } else {
                strGa = ((vx2.q) ((wx2.e) bv4.n0.c(wx2.e.class))).ga(bl0VarC.d(), 3);
                if (strGa == null) {
                    strGa = "";
                }
                String strD3 = bl0VarC.d();
                if (strD3 == null) {
                    strD3 = "";
                }
                iVar.r(strD3);
            }
            if (!zk0Var.f416076c2 && (!wk5.n0.K(strGa)) && (q0VarQ0 = ((com.tencent.mm.modelavatar.r0) ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).Ca()).q0(strGa)) != null) {
                String strD4 = q0VarQ0.d();
                if (strD4 == null) {
                    strD4 = "";
                }
                hVar.S0(strD4);
            }
            if (!x8.K0(bl0VarC.c())) {
                if (((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ga(bl0VarC.c())) {
                    String strC2 = bl0VarC.c();
                    kotlin.jvm.internal.o.f(strC2, "getFromUser(...)");
                    iVar.p(strC2);
                    String strBa = ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).Ba(bl0VarC.c());
                    String strNa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(strBa, ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ya(bl0VarC.c()));
                    if (strNa == null) {
                        strNa = "";
                    }
                    if (kotlin.jvm.internal.o.b("3552365301", strBa)) {
                        strNa = "@".concat(strNa);
                    }
                    hVar.R0(strNa);
                }
            }
            hVar.r0(iVar);
        }
        al0 al0VarJ2 = zk0Var.j();
        if (al0VarJ2 != null && (il0VarR = al0VarJ2.r()) != null) {
            xn4.y yVar = new xn4.y();
            String strE2 = il0VarR.e();
            if (strE2 == null) {
                strE2 = "";
            }
            yVar.w(strE2);
            yVar.x(il0VarR.f());
            yVar.y(il0VarR.g());
            yVar.G(il0VarR.r());
            String strP2 = il0VarR.p();
            if (strP2 == null) {
                strP2 = "";
            }
            yVar.B(strP2);
            String strO3 = il0VarR.o();
            if (strO3 == null) {
                strO3 = "";
            }
            yVar.E(strO3);
            String strJ2 = il0VarR.j();
            if (strJ2 == null) {
                strJ2 = "";
            }
            yVar.A(strJ2);
            String strI2 = il0VarR.i();
            if (strI2 == null) {
                strI2 = "";
            }
            yVar.z(strI2);
            String strK3 = il0VarR.k();
            if (strK3 == null) {
                strK3 = "";
            }
            yVar.C(strK3);
            yVar.D(il0VarR.m());
            yVar.u(il0VarR.d());
            String strB3 = il0VarR.b();
            if (strB3 == null) {
                strB3 = "";
            }
            yVar.s(strB3);
            String strC3 = il0VarR.c();
            if (strC3 == null) {
                strC3 = "";
            }
            yVar.t(strC3);
            hVar.K0(yVar);
        }
        al0 al0VarJ3 = zk0Var.j();
        if (al0VarJ3 != null && (lm0VarZ = al0VarJ3.z()) != null) {
            xn4.g0 g0Var = new xn4.g0();
            String strB4 = lm0VarZ.b();
            if (strB4 == null) {
                strB4 = "";
            }
            g0Var.x(strB4);
            String strD5 = lm0VarZ.d();
            if (strD5 == null) {
                strD5 = "";
            }
            g0Var.t(strD5);
            String thumbUrl = lm0VarZ.getThumbUrl();
            if (thumbUrl == null) {
                thumbUrl = "";
            }
            g0Var.A(thumbUrl);
            String title2 = lm0VarZ.getTitle();
            if (title2 == null) {
                title2 = "";
            }
            g0Var.B(title2);
            g0Var.y(lm0VarZ.g());
            g0Var.s(lm0VarZ.c());
            g0Var.w(lm0VarZ.f());
            if (x8.K0(lm0VarZ.e()) && !x8.K0(zk0Var.b())) {
                lm0VarZ.k(((com.tencent.mm.pluginsdk.model.j0) ((vz1.d3) bv4.n0.c(vz1.d3.class))).aa(zk0Var.b()));
            }
            String strE3 = lm0VarZ.e();
            if (strE3 == null) {
                strE3 = "";
            }
            g0Var.u(strE3);
            if (!x8.K0(zk0Var.b())) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1898, 14);
            }
            al0 al0VarJ4 = zk0Var.j();
            if (al0VarJ4 != null && (jl0VarS = al0VarJ4.s()) != null) {
                xn4.f fVar = new xn4.f();
                String str = jl0VarS.f402509m;
                if (str == null) {
                    str = "";
                }
                fVar.A(str);
                String str2 = jl0VarS.f402510n;
                if (str2 == null) {
                    str2 = "";
                }
                fVar.z(str2);
                String str3 = jl0VarS.f402511o;
                if (str3 == null) {
                    str3 = "";
                }
                fVar.y(str3);
                String str4 = jl0VarS.f402514r;
                if (str4 == null) {
                    str4 = "";
                }
                fVar.p(str4);
                fVar.t(jl0VarS.f402503d);
                fVar.w(jl0VarS.f402517u);
                fVar.u(jl0VarS.f402504e);
                fVar.C(jl0VarS.f402505f);
                fVar.B(jl0VarS.f402506g);
                fVar.x(jl0VarS.f402507h);
                fVar.r(jl0VarS.f402508i);
                fVar.s(jl0VarS.f402512p);
                g0Var.z(fVar);
            }
            hVar.o1(g0Var);
        }
        al0 al0VarJ5 = zk0Var.j();
        if (al0VarJ5 != null && (um2VarG = al0VarJ5.g()) != null) {
            xn4.m mVar = new xn4.m();
            String string = um2VarG.getString(0);
            mVar.d0(string == null ? "" : string);
            String string2 = um2VarG.getString(8);
            if (string2 == null) {
                string2 = "";
            }
            mVar.e0(string2);
            mVar.S(um2VarG.getInteger(5));
            String string3 = um2VarG.getString(2);
            if (string3 == null) {
                string3 = "";
            }
            mVar.c0(string3);
            String string4 = um2VarG.getString(1);
            if (string4 == null) {
                string4 = "";
            }
            mVar.g0(string4);
            String string5 = um2VarG.getString(3);
            if (string5 == null) {
                string5 = "";
            }
            mVar.E(string5);
            String string6 = um2VarG.getString(4);
            if (string6 == null) {
                string6 = "";
            }
            mVar.R(string6);
            mVar.Y(um2VarG.getInteger(6));
            mVar.X(um2VarG.getLong(9));
            mVar.C(um2VarG.getInteger(13));
            String string7 = um2VarG.getString(14);
            if (string7 == null) {
                string7 = "";
            }
            mVar.D(string7);
            LinkedList<sm2> list = um2VarG.getList(7);
            kotlin.jvm.internal.o.f(list, "getMediaList(...)");
            for (sm2 sm2Var : list) {
                LinkedList linkedListX = mVar.x();
                xn4.n nVar = new xn4.n();
                nVar.r(sm2Var.getInteger(0));
                String string8 = sm2Var.getString(1);
                if (string8 == null) {
                    string8 = "";
                }
                nVar.t(string8);
                String string9 = sm2Var.getString(2);
                if (string9 == null) {
                    string9 = "";
                }
                nVar.s(string9);
                String string10 = sm2Var.getString(6);
                if (string10 == null) {
                    string10 = "";
                }
                nVar.o(string10);
                String string11 = sm2Var.getString(7);
                nVar.m(string11 == null ? "" : string11);
                nVar.w(sm2Var.getFloat(3));
                nVar.p(sm2Var.getFloat(4));
                nVar.u(sm2Var.getInteger(5));
                linkedListX.add(nVar);
            }
            xn4.o oVar = new xn4.o();
            String string12 = um2VarG.getString(10);
            if (string12 == null) {
                string12 = "";
            }
            oVar.m(string12);
            String string13 = um2VarG.getString(11);
            if (string13 == null) {
                string13 = "";
            }
            oVar.o(string13);
            mVar.a0(oVar);
            String string14 = um2VarG.getString(12);
            if (string14 == null) {
                string14 = "";
            }
            mVar.L(string14);
            String string15 = um2VarG.getString(15);
            if (string15 == null) {
                string15 = "";
            }
            mVar.K(string15);
            String string16 = um2VarG.getString(16);
            if (string16 == null) {
                string16 = "";
            }
            mVar.J(string16);
            String string17 = um2VarG.getString(17);
            if (string17 == null) {
                string17 = "";
            }
            mVar.M(string17);
            mVar.G(um2VarG.getInteger(18));
            String string18 = um2VarG.getString(19);
            if (string18 == null) {
                string18 = "";
            }
            mVar.H(string18);
            mVar.Q(um2VarG.getInteger(20));
            String string19 = um2VarG.getString(21);
            if (string19 == null) {
                string19 = "";
            }
            mVar.P(string19);
            String string20 = um2VarG.getString(22);
            if (string20 == null) {
                string20 = "";
            }
            mVar.U(string20);
            String string21 = um2VarG.getString(23);
            if (string21 == null) {
                string21 = "";
            }
            mVar.O(string21);
            zj4 zj4Var = (zj4) um2VarG.getCustom(28);
            if (zj4Var != null) {
                xn4.d dVar = new xn4.d();
                dVar.m(zj4Var.getInteger(0));
                fc2 fc2Var = (fc2) zj4Var.getCustom(2);
                if (fc2Var != null) {
                    xn4.b bVar = new xn4.b();
                    bVar.fromJson(fc2Var.toJSON());
                    dVar.o(bVar);
                }
                mVar.b0(dVar);
            }
            mVar.f0(um2VarG.getInteger(29));
            qm2 qm2Var = (qm2) um2VarG.getCustom(30);
            mVar.W(String.valueOf(qm2Var != null ? qm2Var.toJSON() : null));
            hVar.x0(mVar);
        }
        al0 al0VarJ6 = zk0Var.j();
        if (al0VarJ6 != null && (s12VarI = al0VarJ6.i()) != null) {
            xn4.p pVar = new xn4.p();
            String string22 = s12VarI.getString(0);
            if (string22 == null) {
                string22 = "";
            }
            pVar.G(string22);
            String string23 = s12VarI.getString(1);
            if (string23 == null) {
                string23 = "";
            }
            pVar.K(string23);
            String string24 = s12VarI.getString(2);
            if (string24 == null) {
                string24 = "";
            }
            pVar.J(string24);
            String string25 = s12VarI.getString(3);
            if (string25 == null) {
                string25 = "";
            }
            pVar.X(string25);
            String string26 = s12VarI.getString(4);
            if (string26 == null) {
                string26 = "";
            }
            pVar.x(string26);
            String string27 = s12VarI.getString(12);
            if (string27 == null) {
                string27 = "";
            }
            pVar.H(string27);
            String string28 = s12VarI.getString(11);
            if (string28 == null) {
                string28 = "";
            }
            pVar.L(string28);
            pVar.E(s12VarI.getInteger(14));
            dn4.n nVar2 = new dn4.n();
            String string29 = s12VarI.getString(5);
            if (string29 == null) {
                string29 = "";
            }
            nVar2.k(string29);
            nVar2.m(s12VarI.getFloat(7));
            nVar2.o(s12VarI.getFloat(6));
            pVar.W(nVar2);
            pVar.S(s12VarI.getInteger(13));
            pVar.c0(s12VarI.getInteger(15));
            pVar.R(s12VarI.getInteger(15));
            String string30 = s12VarI.getString(16);
            if (string30 == null) {
                string30 = "";
            }
            pVar.y(string30);
            pVar.k(s12VarI.getInteger(18));
            String string31 = s12VarI.getString(17);
            if (string31 == null) {
                string31 = "";
            }
            pVar.m(string31);
            pVar.o(s12VarI.getInteger(19));
            String string32 = s12VarI.getString(20);
            if (string32 == null) {
                string32 = "";
            }
            pVar.r(string32);
            String string33 = s12VarI.getString(21);
            if (string33 == null) {
                string33 = "";
            }
            pVar.p(string33);
            pVar.t(s12VarI.getInteger(22));
            String string34 = s12VarI.getString(25);
            if (string34 == null) {
                string34 = "";
            }
            pVar.Q(string34);
            String string35 = s12VarI.getString(26);
            if (string35 == null) {
                string35 = "";
            }
            pVar.U(string35);
            String string36 = s12VarI.getString(27);
            if (string36 == null) {
                string36 = "";
            }
            pVar.s(string36);
            String string37 = s12VarI.getString(28);
            if (string37 == null) {
                string37 = "";
            }
            pVar.Z(string37);
            String string38 = s12VarI.getString(29);
            if (string38 == null) {
                string38 = "";
            }
            pVar.C(string38);
            String string39 = s12VarI.getString(30);
            if (string39 == null) {
                string39 = "";
            }
            pVar.A(string39);
            String string40 = s12VarI.getString(31);
            if (string40 == null) {
                string40 = "";
            }
            pVar.B(string40);
            String string41 = s12VarI.getString(32);
            if (string41 == null) {
                string41 = "";
            }
            pVar.Y(string41);
            String string42 = s12VarI.getString(33);
            if (string42 == null) {
                string42 = "";
            }
            pVar.D(string42);
            String string43 = s12VarI.getString(34);
            if (string43 == null) {
                string43 = "";
            }
            pVar.d0(string43);
            pVar.w(s12VarI.getInteger(35));
            String string44 = s12VarI.getString(36);
            if (string44 == null) {
                string44 = "";
            }
            pVar.u(string44);
            pVar.a0(s12VarI.getInteger(39));
            String string45 = s12VarI.getString(40);
            if (string45 == null) {
                string45 = "";
            }
            pVar.e0(string45);
            pVar.P(s12VarI.getInteger(38));
            String string46 = s12VarI.getString(41);
            if (string46 == null) {
                string46 = "";
            }
            pVar.O(string46);
            String string47 = s12VarI.getString(42);
            if (string47 == null) {
                string47 = "";
            }
            pVar.z(string47);
            pVar.b0(s12VarI.getInteger(44));
            vp3 vp3Var = (vp3) s12VarI.getCustom(43);
            if (vp3Var != null) {
                dn4.o oVar2 = new dn4.o();
                oVar2.o(vp3Var.getString(0));
                oVar2.p(vp3Var.getString(1));
                pVar.M(oVar2);
            }
            hVar.y0(pVar);
        }
        al0 al0VarJ7 = zk0Var.j();
        if (al0VarJ7 != null && (m52VarJ = al0VarJ7.j()) != null) {
            xn4.a aVar = new xn4.a();
            String string48 = m52VarJ.getString(0);
            if (string48 == null) {
                string48 = "";
            }
            aVar.p(string48);
            String string49 = m52VarJ.getString(1);
            if (string49 == null) {
                string49 = "";
            }
            aVar.r(string49);
            String string50 = m52VarJ.getString(2);
            if (string50 == null) {
                string50 = "";
            }
            aVar.o(string50);
            String string51 = m52VarJ.getString(3);
            if (string51 == null) {
                string51 = "";
            }
            aVar.s(string51);
            hVar.A0(aVar);
        }
        al0 al0VarJ8 = zk0Var.j();
        if (al0VarJ8 != null && (ln2VarM = al0VarJ8.m()) != null) {
            xn4.s sVar = new xn4.s();
            String string52 = ln2VarM.getString(1);
            if (string52 == null) {
                string52 = "";
            }
            sVar.x(string52);
            String string53 = ln2VarM.getString(2);
            if (string53 == null) {
                string53 = "";
            }
            sVar.D(string53);
            String string54 = ln2VarM.getString(3);
            if (string54 == null) {
                string54 = "";
            }
            sVar.y(string54);
            String string55 = ln2VarM.getString(4);
            if (string55 == null) {
                string55 = "";
            }
            sVar.u(string55);
            String string56 = ln2VarM.getString(5);
            if (string56 == null) {
                string56 = "";
            }
            sVar.E(string56);
            String string57 = ln2VarM.getString(6);
            if (string57 == null) {
                string57 = "";
            }
            sVar.w(string57);
            String string58 = ln2VarM.getString(7);
            if (string58 == null) {
                string58 = "";
            }
            sVar.G(string58);
            String string59 = ln2VarM.getString(8);
            if (string59 == null) {
                string59 = "";
            }
            sVar.A(string59);
            String string60 = ln2VarM.getString(9);
            if (string60 == null) {
                string60 = "";
            }
            sVar.B(string60);
            String string61 = ln2VarM.getString(10);
            if (string61 == null) {
                string61 = "";
            }
            sVar.C(string61);
            String string62 = ln2VarM.getString(0);
            if (string62 == null) {
                string62 = "";
            }
            sVar.z(string62);
            hVar.C0(sVar);
        }
        al0 al0VarJ9 = zk0Var.j();
        if (al0VarJ9 != null && (wm2VarD = al0VarJ9.d()) != null) {
            hVar.u0(c(wm2VarD));
        }
        al0 al0VarJ10 = zk0Var.j();
        if (al0VarJ10 != null && (wm2VarO = al0VarJ10.o()) != null) {
            hVar.D0(c(wm2VarO));
        }
        al0 al0VarJ11 = zk0Var.j();
        if (al0VarJ11 != null && (tm2VarK = al0VarJ11.k()) != null) {
            xn4.r rVar = new xn4.r();
            String string63 = tm2VarK.getString(0);
            if (string63 == null) {
                string63 = "";
            }
            rVar.x(string63);
            String string64 = tm2VarK.getString(1);
            if (string64 == null) {
                string64 = "";
            }
            rVar.w(string64);
            String string65 = tm2VarK.getString(2);
            if (string65 == null) {
                string65 = "";
            }
            rVar.t(string65);
            String string66 = tm2VarK.getString(3);
            if (string66 == null) {
                string66 = "";
            }
            rVar.s(string66);
            rVar.r(tm2VarK.getInteger(4));
            String string67 = tm2VarK.getString(7);
            if (string67 == null) {
                string67 = "";
            }
            rVar.u(string67);
            hVar.B0(rVar);
        }
        al0 al0VarJ12 = zk0Var.j();
        if (al0VarJ12 != null && (nm2VarF = al0VarJ12.f()) != null) {
            xn4.l lVar = new xn4.l();
            String string68 = nm2VarF.getString(0);
            if (string68 == null) {
                string68 = "";
            }
            lVar.m(string68);
            String string69 = nm2VarF.getString(1);
            if (string69 == null) {
                string69 = "";
            }
            lVar.w(string69);
            String string70 = nm2VarF.getString(2);
            if (string70 == null) {
                string70 = "";
            }
            lVar.u(string70);
            LinkedList list2 = nm2VarF.getList(3);
            kotlin.jvm.internal.o.f(list2, "getThumbUrls(...)");
            int i17 = 0;
            for (Object obj : list2) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                String str5 = (String) obj;
                if (i17 == 0) {
                    if (str5 == null) {
                        str5 = "";
                    }
                    lVar.p(str5);
                } else if (i17 == 1) {
                    if (str5 == null) {
                        str5 = "";
                    }
                    lVar.r(str5);
                } else if (i17 == 2) {
                    if (str5 == null) {
                        str5 = "";
                    }
                    lVar.s(str5);
                } else if (i17 == 3) {
                    if (str5 == null) {
                        str5 = "";
                    }
                    lVar.t(str5);
                }
                i17 = i18;
            }
            com.tencent.mm.protobuf.g byteString = nm2VarF.getByteString(5);
            if (byteString != null) {
                byte[] bArrEncode = Base64.encode(byteString.g(), 0);
                kotlin.jvm.internal.o.f(bArrEncode, "encode(...)");
                lVar.o(new String(bArrEncode, wk5.c.f393260a));
            }
            hVar.w0(lVar);
        }
        al0 al0VarJ13 = zk0Var.j();
        if (al0VarJ13 != null && (jl0VarT = al0VarJ13.t()) != null) {
            xn4.g gVar = new xn4.g();
            String str6 = jl0VarT.f402509m;
            if (str6 == null) {
                str6 = "";
            }
            gVar.z(str6);
            String str7 = jl0VarT.f402516t;
            if (str7 == null) {
                str7 = "";
            }
            gVar.A(str7);
            String str8 = jl0VarT.f402515s;
            if (str8 == null) {
                str8 = "";
            }
            gVar.u(str8);
            String str9 = jl0VarT.f402510n;
            if (str9 == null) {
                str9 = "";
            }
            gVar.s(str9);
            String str10 = jl0VarT.f402511o;
            if (str10 == null) {
                str10 = "";
            }
            gVar.r(str10);
            String str11 = jl0VarT.f402514r;
            if (str11 == null) {
                str11 = "";
            }
            gVar.x(str11);
            gVar.y(jl0VarT.f402505f);
            gVar.w(jl0VarT.f402506g);
            gVar.t(jl0VarT.f402508i);
            hVar.l0(gVar);
        }
        al0 al0VarJ14 = zk0Var.j();
        if (al0VarJ14 != null && (sl0VarW = al0VarJ14.w()) != null) {
            xn4.b0 b0Var = new xn4.b0();
            b0Var.r(sl0VarW.getType());
            String title3 = sl0VarW.getTitle();
            if (title3 == null) {
                title3 = "";
            }
            b0Var.p(title3);
            String strB5 = sl0VarW.b();
            if (strB5 == null) {
                strB5 = "";
            }
            b0Var.k(strB5);
            String thumbUrl2 = sl0VarW.getThumbUrl();
            if (thumbUrl2 == null) {
                thumbUrl2 = "";
            }
            b0Var.o(thumbUrl2);
            String strC4 = sl0VarW.c();
            if (strC4 == null) {
                strC4 = "";
            }
            b0Var.m(strC4);
            hVar.N0(b0Var);
        }
        al0 al0VarJ15 = zk0Var.j();
        if (al0VarJ15 != null && (em0VarY = al0VarJ15.y()) != null) {
            xn4.d0 d0Var = new xn4.d0();
            String title4 = em0VarY.getTitle();
            if (title4 == null) {
                title4 = "";
            }
            d0Var.o(title4);
            String strB6 = em0VarY.b();
            if (strB6 == null) {
                strB6 = "";
            }
            d0Var.k(strB6);
            String thumbUrl3 = em0VarY.getThumbUrl();
            if (thumbUrl3 == null) {
                thumbUrl3 = "";
            }
            d0Var.m(thumbUrl3);
            String strC5 = em0VarY.c();
            if (strC5 == null) {
                strC5 = "";
            }
            d0Var.p(strC5);
            hVar.n1(d0Var);
        }
        al0 al0VarJ16 = zk0Var.j();
        if (al0VarJ16 != null && (wk0VarB = al0VarJ16.b()) != null) {
            xn4.e eVar = new xn4.e();
            String str12 = wk0VarB.f413500d;
            if (str12 == null) {
                str12 = "";
            }
            eVar.D(str12);
            String str13 = wk0VarB.f413501e;
            if (str13 == null) {
                str13 = "";
            }
            eVar.s(str13);
            eVar.y(wk0VarB.f413502f);
            String str14 = wk0VarB.f413503g;
            if (str14 == null) {
                str14 = "";
            }
            eVar.u(str14);
            eVar.C(wk0VarB.f413504h);
            String str15 = wk0VarB.f413505i;
            if (str15 == null) {
                str15 = "";
            }
            eVar.x(str15);
            String str16 = wk0VarB.f413506m;
            if (str16 == null) {
                str16 = "";
            }
            eVar.A(str16);
            eVar.E(wk0VarB.f413507n);
            eVar.t(wk0VarB.f413508o);
            eVar.z(wk0VarB.f413512s);
            String str17 = wk0VarB.f413510q;
            if (str17 == null) {
                str17 = "";
            }
            eVar.w(str17);
            eVar.B(wk0VarB.f413511r);
            hVar.i0(eVar);
        }
        al0 al0VarJ17 = zk0Var.j();
        if (al0VarJ17 != null && (rh4VarU = al0VarJ17.u()) != null) {
            xn4.z zVar = new xn4.z();
            String string71 = rh4VarU.getString(0);
            if (string71 == null) {
                string71 = "";
            }
            zVar.J(string71);
            String string72 = rh4VarU.getString(1);
            if (string72 == null) {
                string72 = "";
            }
            zVar.H(string72);
            String string73 = rh4VarU.getString(2);
            if (string73 == null) {
                string73 = "";
            }
            zVar.A(string73);
            String string74 = rh4VarU.getString(3);
            if (string74 == null) {
                string74 = "";
            }
            zVar.E(string74);
            String string75 = rh4VarU.getString(4);
            if (string75 == null) {
                string75 = "";
            }
            zVar.L(string75);
            String string76 = rh4VarU.getString(5);
            if (string76 == null) {
                string76 = "";
            }
            zVar.z(string76);
            String string77 = rh4VarU.getString(7);
            if (string77 == null) {
                string77 = "";
            }
            zVar.G(string77);
            zVar.D(rh4VarU.getLong(8));
            String string78 = rh4VarU.getString(9);
            if (string78 == null) {
                string78 = "";
            }
            zVar.C(string78);
            zVar.y(rh4VarU.getInteger(10));
            String string79 = rh4VarU.getString(6);
            if (string79 == null) {
                string79 = "";
            }
            zVar.B(string79);
            String string80 = rh4VarU.getString(12);
            if (string80 == null) {
                string80 = "";
            }
            zVar.K(string80);
            String string81 = rh4VarU.getString(11);
            if (string81 == null) {
                string81 = "";
            }
            zVar.x(string81);
            String string82 = rh4VarU.getString(17);
            if (string82 == null) {
                string82 = "";
            }
            zVar.w(string82);
            hVar.M0(zVar);
            xn4.f0 f0Var = new xn4.f0();
            f0Var.r(rh4VarU.getInteger(18));
            String string83 = rh4VarU.getString(19);
            if (string83 == null) {
                string83 = "";
            }
            f0Var.p(string83);
            String string84 = rh4VarU.getString(20);
            if (string84 == null) {
                string84 = "";
            }
            f0Var.o(string84);
            hVar.h1(f0Var);
        }
        al0 al0VarJ18 = zk0Var.j();
        if (al0VarJ18 != null && (a96VarX = al0VarJ18.x()) != null) {
            xn4.e0 e0Var = new xn4.e0();
            e0Var.p(a96VarX.f394557d);
            String str18 = a96VarX.f394558e;
            if (str18 == null) {
                str18 = "";
            }
            e0Var.o(str18);
            String str19 = a96VarX.f394559f;
            if (str19 == null) {
                str19 = "";
            }
            e0Var.m(str19);
            hVar.g1(e0Var);
        }
        al0 al0VarJ19 = zk0Var.j();
        if (al0VarJ19 != null && (hl0VarP = al0VarJ19.p()) != null) {
            xn4.x xVar = new xn4.x();
            String str20 = hl0VarP.f400872o;
            if (str20 == null) {
                str20 = "";
            }
            xVar.u(str20);
            String str21 = hl0VarP.f400873p;
            if (str21 == null) {
                str21 = "";
            }
            xVar.w(str21);
            String str22 = hl0VarP.f400874q;
            if (str22 == null) {
                str22 = "";
            }
            xVar.p(str22);
            xVar.x(hl0VarP.f400875r);
            hVar.J0(xVar);
        }
        al0 al0VarJ20 = zk0Var.j();
        if (al0VarJ20 != null && (om2VarE = al0VarJ20.e()) != null) {
            xn4.k kVar = new xn4.k();
            kVar.B(om2VarE.getInteger(4));
            kVar.A(om2VarE.getInteger(5));
            kVar.D(om2VarE.getInteger(6));
            kVar.E(om2VarE.getInteger(7));
            String string85 = om2VarE.getString(1);
            if (string85 == null) {
                string85 = "";
            }
            kVar.H(string85);
            String strA2 = w2.a(om2VarE.getLong(0));
            kotlin.jvm.internal.o.f(strA2, "toUnsignedString(...)");
            kVar.z(strA2);
            String string86 = om2VarE.getString(3);
            if (string86 == null) {
                string86 = "";
            }
            kVar.G(string86);
            String string87 = om2VarE.getString(2);
            if (string87 == null) {
                string87 = "";
            }
            kVar.y(string87);
            String string88 = om2VarE.getString(8);
            if (string88 == null) {
                string88 = "";
            }
            kVar.w(string88);
            String string89 = om2VarE.getString(9);
            if (string89 == null) {
                string89 = "";
            }
            kVar.C(string89);
            String string90 = om2VarE.getString(10);
            if (string90 == null) {
                string90 = "";
            }
            kVar.x(string90);
            String string91 = om2VarE.getString(11);
            kVar.u(string91 != null ? string91 : "");
            kVar.t(om2VarE.getInteger(12));
            hVar.v0(kVar);
        }
        return hVar;
    }

    public static final qn4.c e(rn0.q qVar) {
        kotlin.jvm.internal.o.g(qVar, "<this>");
        qn4.c cVar = new qn4.c();
        bn4.b bVar = new bn4.b();
        String str = qVar.f347415d;
        if (str == null) {
            str = "";
        }
        int i16 = bVar.f437858d;
        bVar.set(i16 + 0, str);
        bVar.set(i16 + 1, Integer.valueOf(qVar.f347419e));
        String str2 = qVar.f347423f;
        if (str2 == null) {
            str2 = "";
        }
        bVar.set(i16 + 2, str2);
        String str3 = qVar.f347427g;
        if (str3 == null) {
            str3 = "";
        }
        bVar.set(i16 + 3, str3);
        String str4 = qVar.f347448l0;
        if (str4 == null) {
            str4 = "";
        }
        bVar.set(i16 + 4, str4);
        String str5 = qVar.f347431h;
        if (str5 == null) {
            str5 = "";
        }
        bVar.set(i16 + 5, str5);
        bVar.set(i16 + 6, Integer.valueOf(qVar.f347435i));
        bVar.set(i16 + 7, Integer.valueOf(qVar.I));
        String str6 = qVar.f347451m;
        if (str6 == null) {
            str6 = "";
        }
        bVar.set(i16 + 8, str6);
        String str7 = qVar.f347439j;
        if (str7 == null) {
            str7 = "";
        }
        bVar.set(i16 + 9, str7);
        String str8 = qVar.f347428g0;
        bVar.set(bVar.f17155e + 43, str8 != null ? str8 : "");
        cVar.r(bVar);
        return cVar;
    }

    public static final String f(int i16, String str, boolean z16, String str2) {
        String str3;
        String str4 = "";
        if ((str2 == null || wk5.n0.K(str2)) || str == null) {
            return "";
        }
        try {
            if (!com.tencent.mm.storage.d3.E4(str) || z16) {
                str3 = str2;
            } else {
                List listE = new wk5.t("\n").e(str2, 2);
                str4 = ((String) listE.get(0)) + '\n';
                str3 = (String) listE.get(1);
            }
            return str4 + g(i16, str3);
        } catch (Exception e16) {
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(i16);
            int length = str2.length();
            if (length > 500) {
                length = 500;
            }
            objArr[1] = str2.subSequence(0, length);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Xml.RecordSerializeUtil", e16, "trimMsgContentRecordXml source:%s originXml:%s", objArr);
            return str2;
        }
    }

    public static final String g(int i16, String str) {
        long jC = kc.c();
        if (str == null || wk5.n0.K(str)) {
            return "";
        }
        int length = str.length();
        bn4.b bVar = new bn4.b();
        bVar.fromXml(str);
        xn4.w wVar = new xn4.w();
        int i17 = bVar.f17155e + 43;
        wVar.fromXml(bVar.getString(i17));
        a(wVar);
        Iterator it = wVar.k().iterator();
        while (it.hasNext()) {
            xn4.j jVarU = ((xn4.h) it.next()).u();
            if (jVarU != null) {
                ((com.tencent.mm.feature.emoji.q0) ((z5) bv4.n0.c(z5.class))).sa(jVarU);
            }
        }
        bVar.set(i17, wVar.toXml());
        String xml = bVar.toXml();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Xml.RecordSerializeUtil", "trim record xml source:" + i16 + " before:" + length + " after:" + xml.length() + " trimPer: %.02f cost:" + (kc.c() - jC), Float.valueOf(((length - r3) * 100.0f) / length));
        return xml;
    }
}
