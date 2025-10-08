package bu0;

import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.q3;
import com.tencent.wcdb.core.Database;
import java.util.List;
import nt0.g9;
import r53.i3;
import wq4.mc4;

/* loaded from: classes7.dex */
public abstract class z {
    public static void a(String str) {
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().k(str);
        vj.o oVarB = b(str);
        if (oVarB == null) {
            x2.Ia().e(str);
            return;
        }
        if (oVarB.P0()) {
            q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga();
            if (q3VarGa.f183699d.delete(q3VarGa.F(str), "username=? or parentRef =?", new String[]{str, str}) != 0) {
                q3VarGa.b(5, q3VarGa, str);
            }
            List listV1 = x2.Ka().v1(str);
            g9.i(listV1, new y(listV1), Database.DictDefaultMatchValue);
        }
        if (oVarB.L0()) {
            String strM1 = x2.Ka().m1(str);
            if (strM1 != null) {
                g9.h(strM1, null);
            }
            cu0.r.b(str, true, null);
        }
        x2.Ka().d1(oVarB);
        x2.Ia().e(str);
    }

    public static vj.o b(String str) {
        vj.o oVarG1 = x2.Ka().g1(str);
        if (oVarG1.field_updateTime > 0) {
            return oVarG1;
        }
        return null;
    }

    public static boolean c() {
        return x2.Ka().X1(4) > 0;
    }

    public static boolean d() {
        return x2.Ka().X1(128) > 0;
    }

    public static boolean e() {
        return x2.Ka().X1(8) > 0;
    }

    public static boolean f(String str) {
        vj.o oVarB = b(str);
        return oVarB != null && oVarB.L0();
    }

    public static boolean g(String str) {
        vj.o oVarB = b(str);
        return oVarB != null && oVarB.O0();
    }

    public static boolean h(String str) {
        vj.o oVarB = b(str);
        if (oVarB == null) {
            return false;
        }
        return oVarB.c1();
    }

    public static boolean i(String str) {
        vj.o oVarB;
        return (str == null || (oVarB = b(str)) == null || !oVarB.P0()) ? false : true;
    }

    public static boolean j(String str) {
        vj.o oVarB = b(str);
        return oVarB != null && oVarB.Q0();
    }

    public static boolean k(String str) {
        vj.o oVarB = b(str);
        return oVarB != null && oVarB.R0();
    }

    public static boolean l(String str) {
        vj.o oVarB = b(str);
        return oVarB != null && oVarB.V0();
    }

    public static boolean m(String str) {
        vj.o oVarB = b(str);
        if (oVarB == null) {
            return false;
        }
        return oVarB.Y0();
    }

    public static void n(vj.o oVar) {
        if (oVar != null) {
            mc4 mc4Var = new mc4();
            mc4Var.f404841d = oVar.field_brandFlag;
            mc4Var.f404842e = oVar.field_username;
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(47, mc4Var));
            x2.Ka().update(oVar, new String[0]);
        }
    }

    public static void o(vj.o oVar) {
        if (oVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizInfoStorageLogic", "updateBrandFlagForTempSession bizInfo is Null", null);
            return;
        }
        mc4 mc4Var = new mc4();
        mc4Var.f404841d = oVar.field_brandFlag;
        mc4Var.f404842e = oVar.field_username;
        d3 d3VarF0 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().f0(oVar.field_username);
        if (d3VarF0 == null || !d3VarF0.u2()) {
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(58, mc4Var));
        } else {
            ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ma()).f(new s53.h0(47, mc4Var));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorageLogic", "updateBrandFlagForTempSession ret = %b, BrandFlag = %b", Boolean.valueOf(x2.Ka().update(oVar, new String[0])), Integer.valueOf(oVar.field_brandFlag));
    }
}
