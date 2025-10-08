package fy2;

import bv4.n0;
import com.tencent.mm.autogen.events.UpgradeConfigEvent;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.w6;
import com.tencent.tinker.loader.shareutil.SharePatchFileUtil;
import dl.h00;
import iw1.d0;
import iw1.e0;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import nt0.kc;
import rg0.j1;
import v55.c1;
import v55.y;

/* loaded from: classes9.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static long f234069a = 10485760;

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f234070b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public static long f234071c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f234072d = false;

    public static void a(String str, d dVar) {
        m2.j("MicroMsg.Tinker.CTinkerInstaller", "buildOldDeltaFriendFile, filePath = " + str, null);
        j1.e().j(new c(dVar, str));
    }

    public static boolean b() {
        int i16 = z.f182623h;
        if ((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) {
            return true;
        }
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_local_wechat_repair_entrance_flag_and, 0) == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x010b A[Catch: Exception -> 0x0074, all -> 0x0361, TryCatch #2 {Exception -> 0x0074, blocks: (B:10:0x002e, B:12:0x003a, B:14:0x0046, B:16:0x004c, B:18:0x0060, B:28:0x007a, B:30:0x00e1, B:34:0x00f6, B:35:0x0105, B:37:0x010b, B:39:0x011b, B:41:0x0150, B:43:0x017d, B:44:0x019c, B:46:0x01a2, B:48:0x01c2, B:58:0x0277, B:61:0x027f, B:66:0x0289, B:68:0x029b, B:70:0x02a7, B:72:0x02b3, B:74:0x0307, B:77:0x0327, B:86:0x0346, B:87:0x0353, B:76:0x0316, B:71:0x02af, B:78:0x032e, B:79:0x0336, B:40:0x0136, B:32:0x00f0, B:49:0x0218, B:51:0x0222, B:53:0x023e, B:55:0x0259, B:54:0x024c), top: B:93:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int c(android.content.Context r42, java.lang.String r43, com.tencent.mm.plugin.hp.util.TinkerSyncResponse r44) {
        /*
            Method dump skipped, instructions count: 889
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fy2.a.c(android.content.Context, java.lang.String, com.tencent.mm.plugin.hp.util.TinkerSyncResponse):int");
    }

    public static String d(String str) {
        String parent = new File(str).getParent();
        String str2 = File.separator;
        if (!parent.endsWith(str2)) {
            parent = parent + str2;
        }
        String str3 = parent + "deltaFriendlyOldFile";
        m2.j("MicroMsg.Tinker.CTinkerInstaller", "hdiffApk, getDeltaFriendlyOldFilePath, deltaFriendlyOldFilePath = " + str3, null);
        return str3;
    }

    public static void e(String str, int i16, int i17) {
        m2.j("MicroMsg.Tinker.CTinkerInstaller", "notifyExptKeyChange [%s]", str);
        UpgradeConfigEvent upgradeConfigEvent = new UpgradeConfigEvent();
        h00 h00Var = upgradeConfigEvent.f52270g;
        h00Var.f212975a = str;
        h00Var.f212976b = i16;
        h00Var.f212977c = i17;
        upgradeConfigEvent.e();
    }

    public static int f(String str, TinkerSyncResponse tinkerSyncResponse) {
        try {
            m2.j("MicroMsg.Tinker.CTinkerInstaller", "HdiffApk onDownloadFinish, TinkerSyncResponse = %s.", tinkerSyncResponse);
            String str2 = tinkerSyncResponse.f133946o;
            String strL = ly2.e.l(str2);
            File file = new File(w6.i(str, false));
            String strI = ly2.e.i(a3.f181960a);
            String absolutePath = file.getAbsolutePath();
            if (b() && f.c()) {
                strI = "/storage/emulated/0/Android/data/com.tencent.mm/MicroMsg/Download/tmp/old.apk";
            }
            if (b()) {
                if (c1.f378898a.i(y.RepairerConfig_Updater_HdiffMOCKPATCHPATH_Int, 0) == 1) {
                    absolutePath = "/storage/emulated/0/Android/data/com.tencent.mm/MicroMsg/WebNetFile/tmp_test.patch";
                }
            }
            String strD = d(str);
            m2.j("MicroMsg.Tinker.CTinkerInstaller", "HdiffApk newApkMd5: " + str2 + "\n, patchFile = " + file + ", size = " + file.length() + "\n, savePath = " + str + ", size = " + new File(str).length() + "\n, hDiffPath = " + absolutePath + ", size = " + new File(absolutePath).length() + "\n, oldPath = " + strI + ", size = " + new File(strI).length() + "\n, UpdateUtil.getCurrentApkPath(context): " + ly2.e.i(a3.f181960a) + "\n, deltaFriendOldFilePath = " + strD, null);
            if (!w6.k(file.getAbsolutePath()) || file.length() <= 0) {
                f.k(113);
                g0.INSTANCE.idkeyStat(614L, 113L, 1L, false);
                m2.e("MicroMsg.Tinker.CTinkerInstaller", "HdiffApk patch is not exists.", null);
                return -7;
            }
            f.k(112);
            g0 g0Var = g0.INSTANCE;
            g0Var.idkeyStat(614L, 112L, 1L, false);
            if ((w6.k(strL) && new File(strL).length() == 0) || !ly2.e.n(strL)) {
                SharePatchFileUtil.safeDeleteFile(new File(strL));
                m2.s("MicroMsg.Tinker.CTinkerInstaller", "HdiffApk newApkPath is exists but size = 0.", null);
            }
            long jC = kc.c();
            int iD = f.d(strI, absolutePath, strL, strD, tinkerSyncResponse.f133946o);
            long jC2 = (kc.c() - jC) / 1000;
            m2.j("MicroMsg.Tinker.CTinkerInstaller", "HdiffApk merge h diff costTime: %s, hDiffPath :%s, newApkPath: %s, retCode: %s.", Long.valueOf(jC2), absolutePath, strL, Integer.valueOf(iD));
            if (iD == 0) {
                f.l(106, iD, jC2, 2L, 2L);
                g0Var.idkeyStat(614L, 106L, 1L, false);
            } else {
                g0Var.idkeyStat(614L, 105L, 1L, false);
                f.l(105, iD, jC2, 2L, 2L);
            }
            if (iD == 0) {
                String strQ = "";
                try {
                    strQ = w6.q(strI);
                } catch (Exception e16) {
                    m2.j("MicroMsg.Tinker.CTinkerInstaller", "HdiffApk Exception = %s", e16);
                }
                f.e();
                m2.j("MicroMsg.Tinker.CTinkerInstaller", "HdiffApk oldApkMd5 = %s, response.oldApkMd5 = %s.", strQ, tinkerSyncResponse.f133947p);
            }
            if (!ly2.e.n(strL)) {
                m2.j("MicroMsg.Tinker.CTinkerInstaller", "HdiffApk deleteNewApkPath = " + SharePatchFileUtil.safeDeleteFile(new File(strL)), null);
                iD = -201;
            }
            m2.j("MicroMsg.Tinker.CTinkerInstaller", "HdiffApk deletehDiffPath = " + SharePatchFileUtil.safeDeleteFile(new File(absolutePath)), null);
            return iD;
        } catch (Exception e17) {
            m2.j("MicroMsg.Tinker.CTinkerInstaller", "HdiffApk e = %s", e17);
            return -10003;
        }
    }
}
