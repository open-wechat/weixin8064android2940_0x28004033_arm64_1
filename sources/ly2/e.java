package ly2;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import bv4.n0;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import du.e0;
import eu.h0;
import eu.l0;
import fy2.f;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import wq4.c96;
import wq4.jm3;
import wq4.sl;

/* loaded from: classes9.dex */
public abstract class e {

    /* renamed from: a */
    public static final Map f301311a = new ConcurrentHashMap();

    /* renamed from: b */
    public static final String f301312b = "tinker-boots-install-info";

    /* renamed from: c */
    public static final String f301313c = "tinker-boots-last-show";

    /* renamed from: d */
    public static final String f301314d = "tinker-boots-show-time";

    /* renamed from: e */
    public static final String f301315e = "hdiff-boots-install-info";

    /* renamed from: f */
    public static int f301316f = -1;

    /* renamed from: g */
    public static final String f301317g = "boots-install-kv";

    /* renamed from: h */
    public static String f301318h = "";

    public static void a(c96 c96Var, TinkerSyncResponse tinkerSyncResponse) {
        if (c96Var == null || tinkerSyncResponse == null) {
            return;
        }
        m2.j("MicroMsg.UpdateUtil", "addDialogInfoFromTinkerRespone, response = %s", tinkerSyncResponse);
        if (tinkerSyncResponse.e() == 4 || tinkerSyncResponse.e() == 3) {
            c96Var.f396258u = tinkerSyncResponse.f133955x ? 1 : 0;
            c96Var.f396259v = tinkerSyncResponse.f133956y ? 1 : 0;
            c96Var.f396260w = tinkerSyncResponse.f133957z ? 1 : 0;
            c96Var.f396262y = tinkerSyncResponse.B;
            c96Var.f396261x = tinkerSyncResponse.C;
        }
    }

    public static void b(TinkerSyncResponse tinkerSyncResponse) {
        try {
            sl slVarH = h();
            if (slVarH == null) {
                slVarH = new sl();
            }
            slVarH.f409973d++;
            slVarH.f409982p = System.currentTimeMillis();
            r(slVarH);
            if (tinkerSyncResponse == null) {
                l0 l0Var = (l0) n0.c(l0.class);
                int i16 = (int) (slVarH.f409982p - slVarH.f409981o);
                ((e0) l0Var).getClass();
                f.j(21, -1, 0, i16, -1, 0);
                return;
            }
            l0 l0Var2 = (l0) n0.c(l0.class);
            int iIntValue = tinkerSyncResponse.f133940f.intValue();
            int i17 = (int) (slVarH.f409982p - slVarH.f409981o);
            int i18 = tinkerSyncResponse.f133945n;
            ((e0) l0Var2).getClass();
            f.j(2, iIntValue, 0, i17, i18, 0);
        } catch (Exception e16) {
            m2.j("MicroMsg.UpdateUtil", "HdiffApk, addDownloadCount, e  = " + e16, null);
        }
    }

    public static void c(int i16, int i17) {
        try {
            f301316f = i17;
            sl slVarH = h();
            if (slVarH == null) {
                slVarH = new sl();
            }
            slVarH.f409974e++;
            slVarH.f409977h = "" + i16;
            slVarH.f409981o = System.currentTimeMillis();
            slVarH.f409980n = System.currentTimeMillis();
            r(slVarH);
        } catch (Exception e16) {
            m2.j("MicroMsg.UpdateUtil", "HdiffApk, addNoticeCount, e  = " + e16, null);
        }
    }

    public static void d(TinkerSyncResponse tinkerSyncResponse, int i16) {
        l0 l0Var = (l0) n0.c(l0.class);
        int iIntValue = tinkerSyncResponse.f133940f.intValue();
        int i17 = tinkerSyncResponse.f133945n;
        ((e0) l0Var).getClass();
        f.j(32, iIntValue, i16, 0, i17, 0);
        sl slVarH = h();
        if (slVarH != null) {
            try {
                l0 l0Var2 = (l0) n0.c(l0.class);
                int iIntValue2 = tinkerSyncResponse.f133940f.intValue();
                int i18 = (int) (slVarH.f409982p - slVarH.f409981o);
                int i19 = tinkerSyncResponse.f133945n;
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() - slVarH.f409982p);
                ((e0) l0Var2).getClass();
                f.j(3, iIntValue2, i16, i18, i19, iCurrentTimeMillis);
                return;
            } catch (Exception e16) {
                m2.j("MicroMsg.UpdateUtil", "HdiffApk, addPatchMergeCount, e  = " + e16, null);
                return;
            }
        }
        m2.j("MicroMsg.UpdateUtil", "HdiffApk, addPatchMergeCount, info  = " + slVarH + ", response = " + tinkerSyncResponse, null);
        try {
            int iIntValue3 = tinkerSyncResponse.f133940f.intValue();
            ((e0) ((l0) n0.c(l0.class))).getClass();
            f.j(31, iIntValue3, i16, -1, -1, -1);
        } catch (Exception e17) {
            m2.j("MicroMsg.UpdateUtil", "HdiffApk, addPatchMergeCount, e  = " + e17, null);
        }
    }

    public static void e() {
        m2.j("MicroMsg.UpdateUtil", "clearHdiffInstallStatus.", null);
        try {
            a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4).edit().putString(f301315e, "").apply();
        } catch (Exception e16) {
            m2.n("MicroMsg.UpdateUtil", e16, "", new Object[0]);
        }
    }

    public static void f(Context context) {
        m2.j("MicroMsg.UpdateUtil", "clearInstallUpdateInfo.", null);
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4);
        sharedPreferences.edit().putString(f301312b, "").apply();
        sharedPreferences.edit().putLong(f301313c, 0L).apply();
        sharedPreferences.edit().putInt(f301314d, 0).apply();
    }

    public static String g(String str) {
        if (str == null || !w6.k(str)) {
            return null;
        }
        Map map = f301311a;
        if (((ConcurrentHashMap) map).containsKey(str)) {
            return (String) ((ConcurrentHashMap) map).get(str);
        }
        synchronized (map) {
            if (((ConcurrentHashMap) map).containsKey(str)) {
                return (String) ((ConcurrentHashMap) map).get(str);
            }
            String strQ = TextUtils.isEmpty(null) ? w6.q(str) : null;
            if (!TextUtils.isEmpty(strQ)) {
                ((ConcurrentHashMap) map).put(str, strQ);
            }
            return strQ;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wq4.sl h() {
        /*
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r1 = "tinker_patch_share_config"
            r2 = 4
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            java.lang.String r1 = ly2.e.f301317g
            java.lang.String r2 = ""
            java.lang.String r0 = r0.getString(r1, r2)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            java.lang.String r2 = "MicroMsg.UpdateUtil"
            r3 = 0
            if (r1 != 0) goto L3a
            r1 = 0
            wq4.sl r4 = new wq4.sl     // Catch: java.lang.Exception -> L2e
            r4.<init>()     // Catch: java.lang.Exception -> L2e
            byte[] r0 = android.util.Base64.decode(r0, r1)     // Catch: java.lang.Exception -> L2c
            com.tencent.mm.protobuf.f r0 = r4.parseFrom(r0)     // Catch: java.lang.Exception -> L2c
            wq4.sl r0 = (wq4.sl) r0     // Catch: java.lang.Exception -> L2c
            goto L3b
        L2c:
            r0 = move-exception
            goto L30
        L2e:
            r0 = move-exception
            r4 = r3
        L30:
            java.lang.String r5 = "parse tinker install failed."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r5, r1)
            r0 = r4
            goto L3b
        L3a:
            r0 = r3
        L3b:
            if (r0 == 0) goto L3e
            return r0
        L3e:
            java.lang.String r0 = "HdiffApk, update info is null."
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ly2.e.h():wq4.sl");
    }

    public static String i(Context context) {
        ((du.a) ((h0) n0.c(h0.class))).getClass();
        if (fy2.a.b()) {
            ((e0) ((l0) n0.c(l0.class))).getClass();
            if (f.c()) {
                m2.j("MicroMsg.UpdateUtil", "getCurrentApkPath user adb old.apk", null);
                File file = new File("/storage/emulated/0/Android/data/com.tencent.mm/MicroMsg/Download/tmp/old.apk");
                if (file.exists()) {
                    return file.getAbsolutePath();
                }
            }
        }
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.sourceDir;
        } catch (Exception e16) {
            m2.n("MicroMsg.UpdateUtil", e16, "", new Object[0]);
            return null;
        }
    }

    public static String j() {
        if (x8.K0(f301318h)) {
            f301318h = vj0.b.t() + "diff/";
        }
        return f301318h;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wq4.jm3 k() {
        /*
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r1 = "tinker_patch_share_config"
            r2 = 4
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            java.lang.String r1 = ly2.e.f301315e
            java.lang.String r2 = ""
            java.lang.String r0 = r0.getString(r1, r2)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            java.lang.String r2 = "MicroMsg.UpdateUtil"
            r3 = 0
            if (r1 != 0) goto L3a
            r1 = 0
            wq4.jm3 r4 = new wq4.jm3     // Catch: java.lang.Exception -> L2e
            r4.<init>()     // Catch: java.lang.Exception -> L2e
            byte[] r0 = android.util.Base64.decode(r0, r1)     // Catch: java.lang.Exception -> L2c
            com.tencent.mm.protobuf.f r0 = r4.parseFrom(r0)     // Catch: java.lang.Exception -> L2c
            wq4.jm3 r0 = (wq4.jm3) r0     // Catch: java.lang.Exception -> L2c
            goto L3b
        L2c:
            r0 = move-exception
            goto L30
        L2e:
            r0 = move-exception
            r4 = r3
        L30:
            java.lang.String r5 = "parse tinker install failed."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r5, r1)
            r0 = r4
            goto L3b
        L3a:
            r0 = r3
        L3b:
            if (r0 == 0) goto L3e
            return r0
        L3e:
            java.lang.String r0 = "update info is null."
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ly2.e.k():wq4.jm3");
    }

    public static String l(String str) {
        return j() + str + ".apk";
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static wq4.c96 m() {
        /*
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r1 = "tinker_patch_share_config"
            r2 = 4
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            java.lang.String r1 = ly2.e.f301312b
            java.lang.String r2 = ""
            java.lang.String r0 = r0.getString(r1, r2)
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            java.lang.String r2 = "MicroMsg.UpdateUtil"
            r3 = 0
            if (r1 != 0) goto L3a
            r1 = 0
            wq4.c96 r4 = new wq4.c96     // Catch: java.lang.Exception -> L2e
            r4.<init>()     // Catch: java.lang.Exception -> L2e
            byte[] r0 = android.util.Base64.decode(r0, r1)     // Catch: java.lang.Exception -> L2c
            com.tencent.mm.protobuf.f r0 = r4.parseFrom(r0)     // Catch: java.lang.Exception -> L2c
            wq4.c96 r0 = (wq4.c96) r0     // Catch: java.lang.Exception -> L2c
            goto L3b
        L2c:
            r0 = move-exception
            goto L30
        L2e:
            r0 = move-exception
            r4 = r3
        L30:
            java.lang.String r5 = "parse tinker install failed."
            java.lang.Object[] r1 = new java.lang.Object[r1]
            com.tencent.mm.sdk.platformtools.m2.n(r2, r0, r5, r1)
            r0 = r4
            goto L3b
        L3a:
            r0 = r3
        L3b:
            if (r0 == 0) goto L3e
            return r0
        L3e:
            java.lang.String r0 = "update info is null."
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ly2.e.m():wq4.c96");
    }

    public static boolean n(String str) {
        boolean z16 = false;
        if (!w6.k(str)) {
            m2.j("MicroMsg.UpdateUtil", "isApkZipCanBeUsed, no exist, zipPath = " + str, null);
            return false;
        }
        try {
            new ZipFile(new File(str));
            z16 = true;
        } catch (ZipException e16) {
            m2.n("MicroMsg.UpdateUtil", e16, "", new Object[0]);
        } catch (Exception e17) {
            m2.n("MicroMsg.UpdateUtil", e17, "", new Object[0]);
        }
        m2.j("MicroMsg.UpdateUtil", "isApkZipCanBeUsed = " + z16 + ", zipPath = " + str, null);
        return z16;
    }

    public static boolean o() throws NumberFormatException {
        jm3 jm3VarK = k();
        if (jm3VarK == null) {
            return false;
        }
        try {
            long j16 = Long.parseLong(jm3VarK.f402532d);
            m2.e("MicroMsg.UpdateUtil", "Hdiffapk, downloadId downloadId = " + j16, null);
            os1.b bVarF = m0.f();
            os1.a aVarO0 = bVarF == null ? null : bVarF.O0(j16);
            if (aVarO0 != null) {
                return aVarO0.field_status == 1;
            }
            return false;
        } catch (Exception e16) {
            m2.e("MicroMsg.UpdateUtil", "Hdiffapk, isNeedShowTinkerDialog e = " + e16, null);
            return false;
        }
    }

    public static boolean p() {
        jm3 jm3VarK = k();
        if (jm3VarK == null) {
            return false;
        }
        boolean zEquals = "3".equals(jm3VarK.f402535g);
        m2.e("MicroMsg.UpdateUtil", "Hdiffapk, isPatchMergeing = " + zEquals, null);
        return zEquals;
    }

    public static int q(String str) {
        int iIntValue;
        if (x8.K0(str)) {
            iIntValue = 0;
        } else {
            try {
                iIntValue = Integer.decode(str).intValue();
            } catch (Exception unused) {
            }
        }
        m2.j("MicroMsg.UpdateUtil", "parseClientVersion %s %s", str, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    public static void r(sl slVar) {
        if (slVar != null) {
            try {
                a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4).edit().putString(f301317g, Base64.encodeToString(slVar.toByteArray(), 0)).apply();
            } catch (Exception e16) {
                m2.n("MicroMsg.UpdateUtil", e16, "", new Object[0]);
            }
        }
    }

    public static void s(jm3 jm3Var) {
        if (jm3Var != null) {
            try {
                a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4).edit().putString(f301315e, Base64.encodeToString(jm3Var.toByteArray(), 0)).apply();
            } catch (Exception e16) {
                m2.n("MicroMsg.UpdateUtil", e16, "", new Object[0]);
            }
        }
    }

    public static void t(c96 c96Var) {
        if (c96Var != null) {
            try {
                a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4).edit().putString(f301312b, Base64.encodeToString(c96Var.toByteArray(), 0)).apply();
            } catch (Exception e16) {
                m2.n("MicroMsg.UpdateUtil", e16, "", new Object[0]);
            }
        }
    }

    public static void u() {
        m2.j("MicroMsg.UpdateUtil", "HdiffApk, clearBootInstallKVInfo.", null);
        try {
            a3.f181960a.getSharedPreferences("tinker_patch_share_config", 4).edit().putString(f301317g, "").apply();
        } catch (Exception e16) {
            m2.n("MicroMsg.UpdateUtil", e16, "", new Object[0]);
        }
    }
}
