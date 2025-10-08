package com.tencent.mm.modelavatar;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import nt0.b2;
import nt0.w1;
import rg0.j1;
import wq4.uc4;

/* loaded from: classes7.dex */
public abstract class g {
    public static Bitmap a(String str) {
        return b(str, false, -1, null);
    }

    public static Bitmap b(String str, boolean z16, int i16, e eVar) {
        if (x8.K0(str) || !j1.b().m()) {
            return null;
        }
        if (d3.E3(str)) {
            str = d3.K4(str);
        }
        if (b2.J(str)) {
            str = "weixin";
        }
        return b1.aa().f(str, z16, i16, eVar);
    }

    public static String c(String str, boolean z16, boolean z17) {
        if (x8.K0(str) || !j1.b().m()) {
            return null;
        }
        return d3.E3(str) ? b1.da().g(d3.K4(str), z16) : b1.da().g(str, z16);
    }

    public static String d(q0 q0Var, int i16) {
        if (i16 == 1) {
            if (x8.K0(q0Var.c())) {
                return "hd_avatar_no_url";
            }
            return "hd_" + rj.k.g(q0Var.c().getBytes(StandardCharsets.UTF_8));
        }
        if (x8.K0(q0Var.d())) {
            return "small_avatar_no_url";
        }
        return "small_" + rj.k.g(q0Var.d().getBytes(StandardCharsets.UTF_8));
    }

    public static q0 e(String str, uc4 uc4Var, d3 d3Var) {
        q0 q0Var = new q0();
        q0Var.f66418i = -1;
        q0Var.f66410a = str;
        q0Var.f66413d = uc4Var.U;
        q0Var.f66414e = uc4Var.T;
        m2.j("MicroMsg.AvatarLogic", "dkhurl contact %s b[%s] s[%s], ImgFlag:%s", q0Var.e(), q0Var.c(), q0Var.d(), Integer.valueOf(uc4Var.f411516o));
        q0Var.f66415f = uc4Var.C != 0 ? 1 : 0;
        int i16 = uc4Var.f411516o;
        if (i16 == 2) {
            q0Var.f66411b = 3;
            h(str, q0Var, "AvatarLogicModify");
        } else {
            if (i16 == 3 || i16 == 4) {
                q0Var.f66411b = i16;
            }
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_img_update_flag_no_modify_sw, 1) == 1) {
                q0 q0VarQ0 = b1.ma().q0(str);
                if (q0VarQ0 != null) {
                    m2.j("MicroMsg.AvatarLogic", "oldImgFlag smallurl:%s bigUrl:%s imgFlag:%d needUpdateFlag:%b", q0VarQ0.d(), q0VarQ0.c(), Integer.valueOf(q0VarQ0.f66411b), Boolean.valueOf(q0VarQ0.f66417h != 0));
                    if (uc4Var.f411516o == 1 && x8.K0(q0Var.d()) && x8.K0(q0Var.c())) {
                        m2.s("MicroMsg.AvatarLogic", "ImgFlag no change, also url is empty. %s", str);
                        q0Var.f66411b = q0VarQ0.f66411b;
                    } else if (!x8.D0(q0VarQ0.d(), uc4Var.U) || !x8.D0(q0VarQ0.c(), uc4Var.T)) {
                        h(str, q0Var, "AvatarLogicUrlChange");
                    }
                } else {
                    m2.j("MicroMsg.AvatarLogic", "ImgFlag Not Exist %s", str);
                    if (uc4Var.f411516o == 1 && x8.K0(q0Var.d()) && x8.K0(q0Var.c())) {
                        m2.s("MicroMsg.AvatarLogic", "ImgFlag no change, also url is empty. %s", str);
                    } else {
                        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_avatar_not_found_img_flag_update_flag, 1) == 1) {
                            h(str, q0Var, "AvatarLogicEmpty");
                        }
                    }
                }
            }
        }
        return q0Var;
    }

    public static boolean f(String str, int i16) {
        if (x8.K0(str)) {
            return false;
        }
        q0 q0VarQ0 = b1.ma().q0(str);
        if (q0VarQ0 != null && str.equals(q0VarQ0.e()) && i16 == q0VarQ0.f66411b) {
            return true;
        }
        if (q0VarQ0 == null) {
            q0VarQ0 = new q0();
        }
        q0VarQ0.f66410a = str;
        q0VarQ0.f66411b = i16;
        q0VarQ0.f66418i = 3;
        return b1.ma().x0(q0VarQ0);
    }

    public static boolean g(String str) {
        if (str == null) {
            m2.s("MicroMsg.AvatarLogic", "setQQAvatarImgFlag failed : invalid username", null);
            return false;
        }
        if (!str.endsWith("@qqim")) {
            m2.s("MicroMsg.AvatarLogic", "setQQAvatarImgFlag failed : invalid username", null);
            return false;
        }
        q0 q0Var = new q0();
        q0Var.f66410a = str;
        q0Var.f66411b = 3;
        q0Var.f66418i = 3;
        return b1.ma().x0(q0Var);
    }

    public static void h(String str, q0 q0Var, String str2) {
        if (x8.K0(str) || w1.s().equals(str)) {
            return;
        }
        b1.aa().k(str, q0Var);
        HashMap map = new HashMap();
        map.put("request_source", str2);
        ((wf1.p) ((rt.b0) bv4.n0.c(rt.b0.class))).Ka(str, map);
    }
}
