package hg5;

import android.content.SharedPreferences;
import gg5.o0;
import gg5.t0;
import gg5.t3;
import gg5.w3;
import gg5.x3;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public abstract class h {

    /* renamed from: a */
    public int f261519a = -1;

    public h() {
        r();
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x00c5, code lost:
    
        gg5.v.l(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x00c8, code lost:
    
        return 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(int r8, boolean r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hg5.h.a(int, boolean, java.lang.String):int");
    }

    public abstract void b();

    public boolean c() {
        if (XWalkEnvironment.f321769c == null) {
            w3.c(m(), "clearPatchDownloadInfo, context is null");
            return false;
        }
        SharedPreferences sharedPreferencesE = x3.e(m());
        if (sharedPreferencesE == null) {
            w3.c(m(), "clearPatchDownloadInfo, sp is null");
            return false;
        }
        Map<String, ?> all = sharedPreferencesE.getAll();
        if (all == null || all.size() == 0) {
            return true;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesE.edit();
        for (String str : all.keySet()) {
            if (str != null && str.startsWith("patchDownloadCount_")) {
                w3.f(m(), "clearPatchDownloadInfo, remove key ".concat(str));
                editorEdit.remove(str);
            }
        }
        return editorEdit.commit();
    }

    /* JADX WARN: Code restructure failed: missing block: B:182:0x0101, code lost:
    
        gg5.w3.c("XWalkPluginPatchConfigP", "getPluginPatchConfigList unknown flag:" + r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(gg5.o0 r18) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hg5.h.d(gg5.o0):boolean");
    }

    public int e() {
        return this.f261519a;
    }

    public int f(boolean z16) {
        if (z16) {
            r();
        }
        return this.f261519a;
    }

    public abstract String g(int i16, boolean z16);

    public String h(int i16) {
        String strO = o(i16);
        if (strO.isEmpty()) {
            w3.c(m(), "getExtractDir, versionDir is empty");
            return "";
        }
        String str = strO + File.separator + "extracted";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public String i(int i16, String str) {
        if (str == null || str.isEmpty()) {
            w3.c(m(), "getExtractFile, fileName is empty");
            return "";
        }
        String strH = h(i16);
        if (strH.isEmpty()) {
            w3.c(m(), "getExtractFile, extractDir is empty");
            return "";
        }
        return strH + File.separator + str;
    }

    public abstract List j(int i16);

    public String k(int i16) {
        String strO = o(i16);
        if (strO.isEmpty()) {
            w3.c(m(), "getPatchDir, versionDir is empty");
            return "";
        }
        String str = strO + File.separator + "patch_temp";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public String l(int i16, String str) {
        if (str == null || str.isEmpty()) {
            w3.c(m(), "getPatchFile, fileName is empty");
            return "";
        }
        String strK = k(i16);
        if (strK.isEmpty()) {
            w3.c(m(), "getPatchFile, patchDir is null");
            return "";
        }
        return strK + File.separator + str;
    }

    public abstract String m();

    public String n(int i16) {
        String strO = o(i16);
        if (strO == null || strO.isEmpty()) {
            w3.c(m(), "getPrivateCacheDir, versionDir is empty");
            return "";
        }
        String str = strO + File.separator + "cache";
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public String o(int i16) {
        if (XWalkEnvironment.f321769c == null) {
            w3.c(m(), "getVersionDir, context is null");
            return "";
        }
        String strL = t3.l();
        if (strL.isEmpty()) {
            w3.c(m(), "getVersionDir, pluginBaseDir is null");
            return "";
        }
        String str = strL + File.separator + m() + "_" + i16;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return str;
    }

    public abstract boolean p();

    public abstract boolean q();

    public final void r() {
        if (XWalkEnvironment.f321769c == null) {
            w3.c(m(), "loadVer, context is null");
            return;
        }
        SharedPreferences sharedPreferencesE = x3.e(m());
        if (sharedPreferencesE == null) {
            w3.c(m(), "loadVer, sp is null");
            return;
        }
        int i16 = this.f261519a;
        int i17 = sharedPreferencesE.getInt("availableVersion", -1);
        this.f261519a = i17;
        if (i17 != i16) {
            if (i16 == -1) {
                w3.f(m(), "loadVer, version = " + this.f261519a);
                return;
            }
            w3.f(m(), "loadVer, old version = " + i16 + ", new version = " + this.f261519a);
        }
    }

    public abstract int s(o0 o0Var);

    public void t(int i16, int i17, int i18, int i19) {
        if (i16 <= 0) {
            w3.c(m(), "reportUsingVersion, reportVersion invalid");
            return;
        }
        SharedPreferences sharedPreferencesE = x3.e(m());
        if (sharedPreferencesE == null) {
            w3.c(m(), "reportUsingVersion, sp is null");
            return;
        }
        int i26 = sharedPreferencesE.getInt("lastReportVersion", -1);
        String string = sharedPreferencesE.getString("lastReportDate", "");
        try {
            String str = new SimpleDateFormat("yyyyMMdd").format(new Date());
            if (i26 == i16 && string.equals(str)) {
                return;
            }
            int i27 = i18 + (i16 % (i19 - i18));
            w3.b(m(), "reportUsingVersion, id:" + i17 + ", key:" + i27);
            t0.e((long) i17, (long) i27, 1L);
            SharedPreferences.Editor editorEdit = sharedPreferencesE.edit();
            if (editorEdit == null) {
                w3.c(m(), "reportUsingVersion, editor is null");
                return;
            }
            editorEdit.putInt("lastReportVersion", i16);
            editorEdit.putString("lastReportDate", str);
            editorEdit.commit();
        } catch (Throwable th6) {
            w3.c(m(), "reportUsingVersion, get cur date error: " + th6);
        }
    }

    public boolean u(int i16, boolean z16) {
        if (XWalkEnvironment.f321769c == null) {
            w3.c(m(), "setVer, context is null");
            return false;
        }
        SharedPreferences sharedPreferencesE = x3.e(m());
        if (sharedPreferencesE == null) {
            w3.c(m(), "setVer, sp is null");
            return false;
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesE.edit();
        editorEdit.putInt("availableVersion", i16);
        boolean zCommit = editorEdit.commit();
        if (zCommit && z16) {
            this.f261519a = i16;
        }
        w3.f(m(), "setVer, version = " + i16 + ", isNow = " + z16 + ", ret = " + zCommit);
        return zCommit;
    }
}
