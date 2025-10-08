package jp3;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.Map;
import nt0.ac;
import yy0.j1;

/* loaded from: classes7.dex */
public class k0 implements ac {
    @Override // nt0.ac
    public void D0(com.tencent.mm.modelbase.p0 p0Var) {
        String strG = j1.g(p0Var.f66635a.f395287h);
        if (strG == null || strG.length() == 0) {
            m2.e("MicroMsg.RedPointInfoListener", "onReceiveMsg, ShakeCardRedDotMsg msgContent is null", null);
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        if (mapC == null) {
            return;
        }
        String str = (String) mapC.get(".sysmsg.RedPoints.redPoint.path");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        String str2 = (String) mapC.get(".sysmsg.RedPoints.redPoint.redPointId");
        if (str2 == null) {
            str2 = "";
        }
        int iD1 = x8.D1(str2, 0);
        String str3 = (String) mapC.get(".sysmsg.RedPoints.redPoint.mustClearInSameTime");
        if (str3 == null) {
            str3 = "";
        }
        x8.D1(str3, 0);
        if (x8.K0(str)) {
            return;
        }
        if (str.equals("my_setting_privaty_recentOption")) {
            r2 r2VarD = rg0.j1.u().d();
            y2 y2Var = y2.USERINFO_SETTING_RECENT_RED_DOT_ID_INT;
            if (((Integer) r2VarD.m(y2Var, 0)).intValue() >= iD1) {
                return;
            }
            rg0.j1.u().d().x(y2Var, Integer.valueOf(iD1));
            rg0.j1.u().d().x(y2.USERINFO_MY_RED_DOT_WILL_SHOW_ID_INT, Integer.valueOf(iD1));
            rg0.j1.u().d().x(y2.USERINFO_SETTING_RED_DOT_WILL_SHOW_ID_INT, Integer.valueOf(iD1));
            rg0.j1.u().d().x(y2.USERINFO_PRIVATY_RED_DOT_WILL_SHOW_ID_INT, Integer.valueOf(iD1));
            rg0.j1.u().d().x(y2.USERINFO_RECENT_RED_DOT_WILL_SHOW_ID_INT, Integer.valueOf(iD1));
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().p(266260, true);
            return;
        }
        if (str.equals("my_setting_plugin_switch")) {
            String strConcat = (String) mapC.get(".sysmsg.RedPoints.redPoint.ext");
            if (strConcat == null) {
                strConcat = "";
            }
            if (x8.K0(strConcat)) {
                return;
            }
            r2 r2VarD2 = rg0.j1.u().d();
            y2 y2Var2 = y2.USERINFO_SETTING_PLUGIN_SWITCH_REDDOT_INT;
            if (((Integer) r2VarD2.m(y2Var2, 0)).intValue() >= iD1) {
                return;
            }
            rg0.j1.u().d().x(y2Var2, Integer.valueOf(iD1));
            r2 r2VarD3 = rg0.j1.u().d();
            y2 y2Var3 = y2.USERINFO_SETTING_PLUGIN_SWITCH_NAMES_STRING;
            String str4 = (String) r2VarD3.m(y2Var3, "");
            if (!x8.K0(str4)) {
                strConcat = strConcat.concat(",").concat(str4);
            }
            rg0.j1.u().d().x(y2Var3, strConcat);
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().p(262158, true);
        }
    }

    @Override // nt0.ac
    public void U0(com.tencent.mm.modelbase.r0 r0Var) {
    }
}
