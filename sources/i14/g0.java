package i14;

import android.app.Application;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;
import rg0.z1;
import vn.u1;
import vn.v1;
import vn.z0;

/* loaded from: classes10.dex */
public abstract class g0 {

    /* renamed from: a */
    public static String f266252a = "";

    /* renamed from: b */
    public static String f266253b = "";

    /* renamed from: c */
    public static String f266254c = "";

    public static String a() {
        String str = (String) md5.d.b().a().get(1, "");
        if (!x8.K0(str)) {
            return str;
        }
        return "WechatAuthKeyPay&" + f266252a;
    }

    public static String b() {
        try {
            String strG = rj.k.g(j1.b().j().getBytes());
            return strG != null ? strG.substring(0, 8) : "";
        } catch (Exception e16) {
            m2.n("MicroMsg.SoterUtil", e16, "get md5 exception", new Object[0]);
            return "";
        }
    }

    public static boolean c() {
        if (v1.f384940h.f384922a) {
            return jd5.b.c();
        }
        m2.j("MicroMsg.SoterUtil", "hy: dynamic config is not support soter", null);
        return false;
    }

    public static String d(int i16) {
        Object[] objArr = new Object[2];
        String strB = b();
        if (strB == null) {
            strB = "";
        }
        objArr[0] = strB;
        objArr[1] = Integer.valueOf(i16);
        return String.format("SoterAuthKeyV2_salt%s_scene%d", objArr);
    }

    public static String e(int i16) {
        String strG;
        if (i16 == 1) {
            return "WechatAuthKeyPay&" + f266252a;
        }
        Object[] objArr = new Object[2];
        try {
            strG = rj.k.g(f266252a.getBytes());
        } catch (Exception e16) {
            m2.n("MicroMsg.SoterUtil", e16, "get md5 exception", new Object[0]);
        }
        String strSubstring = strG != null ? strG.substring(0, 8) : "";
        objArr[0] = strSubstring != null ? strSubstring : "";
        objArr[1] = Integer.valueOf(i16);
        return String.format("SoterAuthKey_salt%s_scene%d", objArr);
    }

    public static void f() {
        wg0.a aVarB = j1.o().f345598a.b(eo4.e.class);
        if (aVarB == null) {
            nh5.a.d("Skeleton not initialized!", z1.f345599j);
            Application application = z1.f345599j.b().a().f381490c;
            aVarB = null;
        }
        boolean z16 = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) aVarB)).b().d("SoterEntry"), 0) == 1;
        m2.j("MicroMsg.SoterUtil", "dynamic config support soter: %b", Boolean.valueOf(z16));
        if (z16) {
            u1 u1Var = v1.f384940h;
            u1Var.f384922a = true;
            u1Var.f384923b = 255;
            z0 z0Var = v1.f384938f;
            z0Var.f384979a = 1;
            z0Var.f384980b = 1;
        }
    }

    public static void g(int i16) {
        j1.u().d().x(y2.USERINFO_SOTER_UPLOAD_AK_FAILURE_INT_SYNC, Integer.valueOf(i16));
    }
}
