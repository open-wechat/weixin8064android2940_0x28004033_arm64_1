package nt0;

import android.graphics.BitmapFactory;
import com.tencent.mm.repairer.config.msgsync.RepairerConfigDistinctAtMeOrAtAllToNotify;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class w1 {

    /* renamed from: a */
    public static int f314516a = -1;

    public static boolean A() {
        rg0.j1.i();
        rg0.j1.u().d().i(true);
        return n() == 2;
    }

    public static boolean B() {
        rg0.j1.i();
        rg0.j1.u().d().i(true);
        return n() == 4;
    }

    public static boolean C() {
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_EXT_USER_STATUS_INT_SYNC, 0);
        boolean z16 = (iR & 8) == 8;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigStorageLogic", "extUserStatus: " + iR + ", isNeedRegisterPostVerify: " + z16, null);
        return z16;
    }

    public static boolean D() {
        return (o() & 8192) == 0;
    }

    public static boolean E() {
        return (o() & 65536) == 0;
    }

    public static boolean F() {
        return (o() & 524288) == 0;
    }

    public static boolean G() {
        com.tencent.mm.storage.g9 g9VarE0 = ((com.tencent.mm.storage.h9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Na()).e0("@t.qq.com");
        return g9VarE0 != null && g9VarE0.c();
    }

    public static boolean H() {
        return (p() & 32768) != 0;
    }

    public static Boolean I() {
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigStorageLogic", "mmcore has not ready", null);
            return Boolean.FALSE;
        }
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().l(6, null);
        rg0.j1.i();
        if (!Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.n1((Boolean) rg0.j1.u().d().l(340241, null))).booleanValue() || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return Boolean.FALSE;
        }
        return (str.startsWith("+") ? com.tencent.mm.sdk.platformtools.g5.c(str) : "86") == "86" ? Boolean.FALSE : Boolean.TRUE;
    }

    public static boolean J() {
        rg0.j1.i();
        rg0.j1.u().d().i(true);
        return n() == 1;
    }

    public static boolean K(String str) {
        if (str != null && str.length() > 0) {
            String strS = s();
            if (strS != null && strS.length() > 0) {
                return strS.equals(str);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigStorageLogic", "get userinfo fail", null);
        }
        return false;
    }

    public static boolean L() {
        return (p() & 8192) != 0;
    }

    public static void M(int i16, Map map) {
        map.clear();
        rg0.j1.i();
        if (rg0.j1.u() != null) {
            rg0.j1.i();
            if (rg0.j1.u().d() == null) {
                return;
            }
            rg0.j1.i();
            String str = (String) rg0.j1.u().d().l(i16, null);
            if (str == null) {
                return;
            }
            String[] strArrSplit = str.split("\n");
            if (strArrSplit.length % 2 != 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigStorageLogic", "key and value not match, len: " + String.valueOf(strArrSplit.length), null);
            } else {
                for (int i17 = 0; i17 < strArrSplit.length; i17 += 2) {
                    map.put(strArrSplit[i17], strArrSplit[i17 + 1]);
                }
            }
        }
    }

    public static void N() {
        int iP = p() | 32768;
        rg0.j1.i();
        rg0.j1.u().d().w(40, Integer.valueOf(iP));
    }

    public static s53.i0 O(int i16, String str) {
        lv0.s sVar = i16 != 2 ? i16 != 18 ? null : new lv0.s(str, 2) : new lv0.s(str, 1);
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(sVar);
        return sVar;
    }

    public static void P(int i16, String str, String str2) {
        HashMap map = new HashMap();
        M(i16, map);
        map.put(str, str2);
        StringBuilder sb6 = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            sb6.append(String.format(Locale.US, "%s\n%s\n", entry.getKey(), entry.getValue()));
        }
        rg0.j1.i();
        if (rg0.j1.u() != null) {
            rg0.j1.i();
            if (rg0.j1.u().d() != null) {
                rg0.j1.i();
                rg0.j1.u().d().w(i16, sb6.toString());
            }
        }
    }

    public static void Q(long j16) {
        rg0.j1.i();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(j16));
        mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", j16);
    }

    public static void R(boolean z16) {
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_EXT_USER_STATUS_INT_SYNC;
        int iR = r2VarD.r(y2Var, 0);
        int i16 = z16 ? iR | 8 : iR & (-9);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigStorageLogic", "setIsNeedRegisterPostVerify: " + i16 + ", isNeedRegisterPostVerify: " + z16, null);
        rg0.j1.u().d().x(y2Var, Integer.valueOf(i16));
    }

    public static void S(boolean z16) {
        long j16 = j();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigStorageLogic", "updateExtStatus2Values, lastExtStatus2:" + j16 + " isOpen:" + z16, null);
        long j17 = !z16 ? j16 & (-129) : j16 | 128;
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, Long.valueOf(j17));
        mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", j17);
    }

    public static boolean a(String str, String str2, boolean z16) {
        boolean z17 = false;
        if (str == null || str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigStorageLogic", "canSendRawImage, invalid argument", null);
            return false;
        }
        if (str2 != null && str2.length() > 0 && (com.tencent.mm.storage.d3.w4(str2) || com.tencent.mm.storage.d3.j4(str2))) {
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (str.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigStorageLogic", "isSmallImg, invalid argument", null);
        } else if (com.tencent.mm.vfs.w6.l(str) < 65536) {
            z17 = true;
        } else {
            options.inJustDecodeBounds = true;
            com.tencent.mm.graphics.e.d(str, options);
            double d16 = options.outWidth;
            double d17 = options.outHeight;
            if (d16 < 100.0d && d17 < 100.0d) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigStorageLogic", "isSmallImg : true, width = " + d16 + ", height = " + d17, null);
                z17 = true;
            }
        }
        if (!z17) {
            return !z16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigStorageLogic", "canSendRawImage : true. isSmallImg", null);
        return true;
    }

    public static boolean b() {
        return qy1.d.g().c(new RepairerConfigDistinctAtMeOrAtAllToNotify()) == 1;
    }

    public static String c() {
        String strD = d();
        return !com.tencent.mm.sdk.platformtools.x8.K0(strD) ? strD : s();
    }

    public static String d() {
        rg0.j1.i();
        return (String) rg0.j1.u().d().l(42, null);
    }

    public static int e() {
        return ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("AssociateChatRoomDisableFuncFlag", 255);
    }

    public static int f() {
        int i16 = f314516a;
        if (-1 != i16) {
            return (i16 & 1) != 0 ? 0 : 1;
        }
        try {
            rg0.j1.i();
            int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_AUTH_DEVICE_FLAG_INT_SYNC, -1);
            if (iR == -1) {
                return -1;
            }
            return (iR & 1) != 0 ? 0 : 1;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConfigStorageLogic", th6, "getAuthDeviceFlagErr", new Object[0]);
            return -1;
        }
    }

    public static int g() {
        rg0.j1.i();
        Integer num = (Integer) rg0.j1.u().d().l(9, null);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static com.tencent.mm.storage.d3 h() {
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(s(), true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
            return d3VarN;
        }
        com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3();
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().l(2, null);
        rg0.j1.i();
        String str2 = (String) rg0.j1.u().d().l(4, null);
        d3Var.c2(str);
        d3Var.U1(str2);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().h0(d3Var);
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
    }

    public static long i() {
        rg0.j1.i();
        Long l16 = (Long) rg0.j1.u().d().l(147458, null);
        if (l16 == null) {
            return 0L;
        }
        return l16.longValue();
    }

    public static long j() {
        rg0.j1.i();
        Long l16 = (Long) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_EXT_STATUS2_LONG_SYNC, null);
        if (l16 == null) {
            return 0L;
        }
        return l16.longValue();
    }

    public static long k() {
        rg0.j1.i();
        Long l16 = (Long) rg0.j1.u().d().l(147457, null);
        if (l16 == null) {
            return 0L;
        }
        return l16.longValue();
    }

    public static String l() {
        rg0.j1.i();
        return rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_MY_FINDER_ALIAS_MSG_USERNAME_STRING_SYNC, "").toString();
    }

    public static String m() {
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().l(4, null);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return str == null ? "" : str;
    }

    public static int n() {
        rg0.j1.i();
        Integer num = (Integer) rg0.j1.u().d().l(339975, null);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static int o() {
        rg0.j1.i();
        Integer num = (Integer) rg0.j1.u().d().l(34, null);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static int p() {
        rg0.j1.i();
        Integer num = (Integer) rg0.j1.u().d().l(40, null);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static int q() {
        rg0.j1.i();
        Integer num = (Integer) rg0.j1.u().d().l(7, null);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static Map r() {
        HashMap map = new HashMap();
        map.put("login_weixin_username", s());
        map.put("last_login_alias", d());
        l8 l8Var = l8.f314322c;
        map.put("login_user_name", l8Var.a("login_user_name", ""));
        map.put("last_login_nick_name", m());
        map.put("last_login_uin", rg0.j1.b().j());
        rg0.j1.i();
        map.put("last_avatar_path", (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LAST_LOGIN_AVATAR_PATH_STRING, null));
        rg0.j1.i();
        map.put("last_login_bind_mobile", (String) rg0.j1.u().d().l(6, null));
        rg0.j1.i();
        map.put("last_login_bind_email", (String) rg0.j1.u().d().l(5, null));
        rg0.j1.i();
        map.put("last_login_bind_qq", String.valueOf(rg0.j1.u().d().l(9, null)));
        rg0.j1.i();
        map.put("last_login_use_voice", String.valueOf(rg0.j1.u().d().l(40, null)));
        map.put("last_bind_info", l8Var.a("last_bind_info", ""));
        return map;
    }

    public static String s() {
        rg0.j1.i();
        return (String) rg0.j1.u().d().l(2, null);
    }

    public static boolean t() {
        rg0.j1.i();
        return new rj.v(com.tencent.mm.sdk.platformtools.x8.q1((Integer) rg0.j1.u().d().l(9, null))).longValue() != 0;
    }

    public static boolean u() {
        return (k() & Long.MIN_VALUE) != 0;
    }

    public static boolean v() {
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().l(65825, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || str.equals("0")) {
            return false;
        }
        try {
            return com.tencent.mm.sdk.platformtools.x8.r1(Long.valueOf(com.tencent.mm.sdk.platformtools.x8.U(str, 0L))) != 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean w() {
        return (j() & 128) != 0;
    }

    public static boolean x() {
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, -1)).intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigStorageLogic", "isCNPayWalletRegion() walletRegion:%s", Integer.valueOf(iIntValue));
        return iIntValue == 0 || iIntValue == 1;
    }

    public static boolean y() {
        return f() == 0;
    }

    public static boolean z() {
        boolean z16 = (q() & 262144) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigStorageLogic", "isGooglePay: %s  User Status: %d", Boolean.valueOf(z16), Integer.valueOf(q()));
        return z16;
    }
}
