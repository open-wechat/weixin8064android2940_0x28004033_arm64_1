package js4;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class d {

    /* renamed from: a */
    public static final fp.a f284012a = new c();

    /* renamed from: b */
    public static boolean f284013b = false;

    /* renamed from: c */
    public static boolean f284014c = false;

    /* renamed from: d */
    public static boolean f284015d = false;

    /* renamed from: e */
    public static boolean f284016e = false;

    /* renamed from: f */
    public static boolean f284017f = false;

    /* renamed from: g */
    public static boolean f284018g = false;

    /* renamed from: h */
    public static boolean f284019h = true;

    /* renamed from: i */
    public static boolean f284020i;

    /* renamed from: j */
    public static boolean f284021j;

    /* renamed from: k */
    public static boolean f284022k;

    /* renamed from: l */
    public static Boolean f284023l;

    public static r4 a() {
        rg0.m.i();
        return r4.H("care_mode_" + rg0.m.i());
    }

    public static boolean b() {
        if (!a3.q()) {
            m2.s("MicroMsg.MMCareModeManager", "not main process!!", null);
            return false;
        }
        if (!j1.h()) {
            m2.s("MicroMsg.MMCareModeManager", "mmkernel not initialized", null);
            return false;
        }
        if (!j1.a()) {
            m2.s("MicroMsg.MMCareModeManager", "accout not ready", null);
            return false;
        }
        if (!f284014c) {
            f284013b = x8.n1(Boolean.valueOf(j1.u().d().o(y2.USERINFO_SETTING_CARE_MODE_STATE_BOOLEAN_SYNC, false)));
            f284014c = true;
        }
        return f284013b;
    }

    public static boolean c() {
        return !j1.u().d().v(y2.USERINFO_SETTING_CARE_MODE_HEARING_AID_MODE_LOCAL_STRING, "CLOSE").equals("CLOSE");
    }

    public static boolean d() throws NumberFormatException {
        if (f284023l == null) {
            try {
                if (x8.O(qy1.d.g().j("clicfg_care_mode_switch", "1", false, true), 1) > 0) {
                    m2.j("MicroMsg.MMCareModeManager", "openCareModeEntrance!!", null);
                    f284023l = Boolean.TRUE;
                } else {
                    f284023l = Boolean.FALSE;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.MMCareModeManager", e16, "closeCareModeEntrance", new Object[0]);
                f284023l = Boolean.FALSE;
            }
        }
        if (!f284023l.booleanValue()) {
            return true;
        }
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("DisableCareModeEntry");
        if (x8.K0(strD)) {
            m2.j("MicroMsg.MMCareModeManager", "isHideCareModeEntrance, ShowCareMode is null", null);
            return false;
        }
        int i16 = Integer.parseInt(strD);
        m2.j("MicroMsg.MMCareModeManager", "isHideCareModeEntrance, val is %s", Integer.valueOf(i16));
        return strD != null && i16 > 0;
    }

    public static boolean e() {
        if (!a3.q()) {
            m2.s("MicroMsg.MMCareModeManager", "not main process!!", null);
            return false;
        }
        if (!j1.a()) {
            m2.s("MicroMsg.MMCareModeManager", "accout not ready", null);
            return false;
        }
        if (!f284020i) {
            f284019h = x8.t1(Boolean.valueOf(j1.u().d().o(y2.USERINFO_SETTING_CARE_MODE_LARGE_FONT_BOOLEAN, true)));
            f284020i = true;
        }
        return f284019h;
    }

    public static boolean f() {
        if (!a3.q()) {
            m2.s("MicroMsg.MMCareModeManager", "not main process!!", null);
            return false;
        }
        if (!j1.a()) {
            m2.s("MicroMsg.MMCareModeManager", "accout not ready", null);
            return false;
        }
        if (!f284016e) {
            f284015d = x8.n1(Boolean.valueOf(j1.u().d().o(y2.USERINFO_SETTING_CARE_MODE_LISTEN_BOOLEAN, false)));
            f284016e = true;
        }
        return f284015d;
    }

    public static boolean g() {
        if (!a3.q()) {
            m2.s("MicroMsg.MMCareModeManager", "not main process!!", null);
            return false;
        }
        if (!j1.a()) {
            m2.s("MicroMsg.MMCareModeManager", "accout not ready", null);
            return false;
        }
        if (!f284018g) {
            f284017f = x8.n1(Boolean.valueOf(j1.u().d().o(y2.USERINFO_SETTING_CARE_MODE_MUTE_BOOLEAN, false)));
            f284018g = true;
        }
        return f284017f;
    }

    public static boolean h() {
        if (!a3.q()) {
            m2.s("MicroMsg.MMCareModeManager", "not main process!!", null);
            return false;
        }
        if (!j1.a()) {
            m2.s("MicroMsg.MMCareModeManager", "accout not ready", null);
            return false;
        }
        if (!f284022k) {
            f284021j = x8.n1(Boolean.valueOf(j1.u().d().o(y2.USERINFO_SETTING_CARE_TEMPORARY_PLAY_BOOLEAN, false)));
            f284022k = true;
        }
        return f284021j;
    }

    public static void i(boolean z16) {
        r4 r4VarA = a();
        r4VarA.getClass();
        r4VarA.putBoolean("care_mode_change", z16).commit();
        m2.j("MicroMsg.MMCareModeManager", "setCareModeChange:%s", Boolean.valueOf(z16));
    }

    public static void j(int i16) {
        r4 r4VarA = a();
        r4VarA.getClass();
        r4VarA.putInt("care_mode_font_size", i16).commit();
        m2.j("MicroMsg.MMCareModeManager", "setCareModeFontSize:%s", Integer.valueOf(i16));
    }

    public static void k(boolean z16) {
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_SETTING_CARE_MODE_LARGE_FONT_BOOLEAN;
        r2VarD.x(y2Var, Boolean.valueOf(z16));
        f284019h = x8.t1(Boolean.valueOf(j1.u().d().o(y2Var, true)));
        f284020i = false;
    }

    public static void l(boolean z16) {
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_SETTING_CARE_MODE_MUTE_BOOLEAN;
        r2VarD.x(y2Var, Boolean.valueOf(z16));
        f284017f = x8.n1(Boolean.valueOf(j1.u().d().o(y2Var, false)));
        f284018g = false;
    }

    public static void m(boolean z16) {
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_SETTING_CARE_TEMPORARY_PLAY_BOOLEAN;
        r2VarD.x(y2Var, Boolean.valueOf(z16));
        f284021j = x8.n1(Boolean.valueOf(j1.u().d().o(y2Var, false)));
        f284022k = false;
    }

    public static void n(boolean z16) {
        boolean zN1 = x8.n1(Boolean.valueOf(j1.u().d().o(y2.USERINFO_SETTING_CARE_MODE_STATE_BOOLEAN_SYNC, false)));
        if (z16 && zN1 != f284013b) {
            i(true);
            m2.j("MicroMsg.MMCareModeManager", "care mode state change, before:%s, now:%s", Boolean.valueOf(f284013b), Boolean.valueOf(zN1));
        }
        f284013b = zN1;
    }

    public static void o() {
        f284015d = x8.n1(Boolean.valueOf(j1.u().d().o(y2.USERINFO_SETTING_CARE_MODE_LISTEN_BOOLEAN, false)));
        f284016e = false;
    }
}
