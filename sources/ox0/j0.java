package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import r53.i3;
import wq4.go4;
import wq4.ho4;
import wq4.j50;
import wq4.lo4;
import wq4.pa3;

/* loaded from: classes7.dex */
public abstract class j0 {
    public static d3 a(go4 go4Var) {
        d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(go4Var.f400107d, true);
        if (d3VarN == null) {
            d3VarN = new d3();
        }
        d3VarN.c2(go4Var.f400107d);
        d3VarN.U1(go4Var.f400108e);
        d3VarN.setType(go4Var.f400109f);
        d3VarN.b2(go4Var.f400125y);
        d3VarN.y1(go4Var.f400110g);
        d3VarN.j3(go4Var.f400113m);
        d3VarN.W1(go4Var.f400114n);
        d3VarN.X1(go4Var.f400115o);
        d3VarN.C1(go4Var.f400116p);
        d3VarN.A1(go4Var.f400117q);
        ho4 ho4Var = go4Var.f400118r;
        d3VarN.C1 = ho4Var == null ? "" : ho4Var.f400931e;
        d3VarN.f248415u = true;
        d3VarN.B1 = ho4Var == null ? 0 : ho4Var.f400930d;
        d3VarN.f248415u = true;
        d3VarN.F2(go4Var.f400119s);
        d3VarN.V1(go4Var.f400120t);
        d3VarN.g3(go4Var.f400121u);
        d3VarN.L1(go4Var.f400122v);
        d3VarN.N2((int) x8.i1());
        if (d3VarN.J0() == null) {
            d3VarN.G1(new j50());
        }
        d3VarN.J0().f402102e = go4Var.f400126z;
        return d3VarN;
    }

    public static int b(pa3 pa3Var) {
        int i16 = pa3Var.f407225d;
        go4 go4Var = pa3Var.f407226e;
        d3 d3VarA = a(go4Var);
        Object[] objArr = new Object[11];
        objArr[0] = d3VarA.h1();
        objArr[1] = d3VarA.S0();
        objArr[2] = d3VarA.F0();
        objArr[3] = Integer.valueOf(d3VarA.getSource());
        objArr[4] = Integer.valueOf(d3VarA.I);
        objArr[5] = d3VarA.V0();
        objArr[6] = d3VarA.C1;
        objArr[7] = Integer.valueOf(d3VarA.B1);
        objArr[8] = Integer.valueOf(d3VarA.getType());
        objArr[9] = d3VarA.O0();
        objArr[10] = d3VarA.J0() != null ? Integer.valueOf(d3VarA.J0().f402102e) : lo4.OPENIM_ENTERPRISE_AUTHORIZATION_STATUS_UNKNOWN;
        m2.j("MicroMsg.OpenIMContactLogic", "onGYNetEnd openim_processModContact user:%s nick:%s remark:%s, source:%d, sex%d, appId:%s, customDetail:%s, customDetailVisible:%d\uff0c type:%d, wordingId:%s, enterprise_auth_status:%d", objArr);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().l0(d3VarA);
        ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).fa(go4Var.f400120t, go4Var.f400122v, 0);
        c(go4Var);
        e(go4Var);
        d(go4Var);
        return i16;
    }

    public static void c(go4 go4Var) {
        String strC;
        String strD;
        boolean z16;
        com.tencent.mm.modelavatar.q0 q0VarQ0 = com.tencent.mm.modelavatar.b1.ma().q0(go4Var.f400107d);
        if (q0VarQ0 != null) {
            strC = q0VarQ0.c();
            strD = q0VarQ0.d();
        } else {
            strC = "";
            strD = "";
        }
        com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
        q0Var.f66418i = -1;
        q0Var.f66410a = go4Var.f400107d;
        q0Var.f66413d = go4Var.f400112i;
        q0Var.f66414e = go4Var.f400111h;
        m2.j("MicroMsg.OpenIMContactLogic", "dealwithAvatarFromModContact contact %s b[%s] s[%s]", q0Var.e(), q0Var.c(), q0Var.d());
        boolean z17 = true;
        if (q0Var.c().equals(strC)) {
            z16 = false;
        } else {
            com.tencent.mm.modelavatar.b1.da().m(go4Var.f400107d, true);
            z16 = true;
        }
        if (q0Var.d().equals(strD)) {
            z17 = z16;
        } else {
            com.tencent.mm.modelavatar.b1.da().m(go4Var.f400107d, false);
        }
        if (z17) {
            com.tencent.mm.modelavatar.b1.ma().x0(q0Var);
            com.tencent.mm.modelavatar.b1.aa().j(go4Var.f400107d);
        }
    }

    public static void d(go4 go4Var) {
        if (go4Var.f400107d != null) {
            wx0.g gVar = new wx0.g();
            gVar.field_openIMUsername = go4Var.f400107d;
            String str = go4Var.f400123w;
            if (str == null) {
                str = "";
            }
            gVar.field_finder_username = str;
            ((lx0.l) bv4.n0.c(lx0.l.class)).ma().replace(gVar);
        }
    }

    public static void e(go4 go4Var) {
        if (go4Var.f400107d != null) {
            wx0.i iVar = new wx0.i();
            iVar.field_openIMUsername = go4Var.f400107d;
            iVar.field_openIMSnsFlag = go4Var.f400124x;
            ((lx0.l) bv4.n0.c(lx0.l.class)).sa().replace(iVar);
        }
    }
}
