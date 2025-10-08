package la4;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import bv4.n0;
import bv4.w;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.dialog.r1;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import iw1.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import l44.a0;
import oa4.x;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import tq4.lf;
import v55.c1;
import v55.y;
import wq4.c96;

@cv4.b
/* loaded from: classes9.dex */
public class o extends w implements ma4.e {

    /* renamed from: d */
    public final int f297037d = 16794113;

    /* renamed from: e */
    public final q3[] f297038e = {null};

    /* renamed from: f */
    public boolean f297039f = false;

    /* renamed from: g */
    public final LinkedList f297040g = new LinkedList();

    /* renamed from: h */
    public WeakReference f297041h = null;

    /* renamed from: i */
    public g0 f297042i = null;

    /* renamed from: m */
    public r3 f297043m = null;

    /* renamed from: n */
    public final String f297044n = a3.f181960a.getString(R.string.sj);

    public HashMap Ba() throws JSONException, NumberFormatException {
        String strFa;
        String string;
        String string2;
        int i16;
        if (lf.f366628i) {
            m2.j("MicroMsg.Updater.PluginUpdater", "checkXkeyUpdateUrlFullPkgVersion, is GP version: %s", Integer.valueOf(lf.f366626g));
            return null;
        }
        if (((a0) n0.c(a0.class)).isTeenMode()) {
            m2.j("MicroMsg.Updater.PluginUpdater", "checkXkeyUpdateUrlFullPkgVersion, isTeenMode()", null);
            return null;
        }
        ((ma4.e) n0.c(ma4.e.class)).getClass();
        HashMap map = new HashMap();
        try {
            strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_full_pkg_update_default_params, "", true);
        } catch (Exception e16) {
            m2.s("MicroMsg.Updater.PluginUpdater", "parse tabconfig failed: %s", e16.getMessage());
        }
        if (x8.K0(strFa)) {
            m2.j("MicroMsg.Updater.PluginUpdater", "checkXkeyUpdateUrlFullPkgVersion, tabConfig = null.", null);
            return null;
        }
        JSONObject jSONObject = new JSONObject(strFa);
        int i17 = Integer.parseInt(jSONObject.getString("minBaseApk").substring(2), 16);
        int i18 = lf.f366626g;
        String string3 = jSONObject.getString("updateWebviewUrl");
        m2.j("MicroMsg.Updater.PluginUpdater", "checkXkeyUpdateUrlFullPkgVersion, minBaseApk = " + i17 + "updateWebviewUrl = " + string3, null);
        if (i17 <= i18 || x8.K0(string3)) {
            return null;
        }
        try {
            string = jSONObject.getString("dialogTipsContent");
        } catch (Exception unused) {
            string = "";
        }
        if (x8.K0(string)) {
            m2.j("MicroMsg.Updater.PluginUpdater", "without dialog content, no show dialog.", null);
            return map;
        }
        try {
            string2 = jSONObject.getString("downloadUrl");
        } catch (Exception unused2) {
            string2 = "";
        }
        if (x8.K0(string2)) {
            m2.j("MicroMsg.Updater.PluginUpdater", "without downloadUrl, no show dialog.", null);
            return map;
        }
        map.put("task_url", string2);
        map.put("page_url", string3);
        map.put("dialog_tips_content", string);
        Bundle bundleE = com.tencent.mm.ui.mmfb.sdk.l.e(string3.toLowerCase());
        map.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, bundleE.get(ProviderConstants.API_COLNAME_FEATURE_VERSION));
        try {
            i16 = Integer.parseInt("" + bundleE.get(ProviderConstants.API_COLNAME_FEATURE_VERSION));
        } catch (Exception unused3) {
            i16 = 0;
        }
        if (i16 > 0) {
            map.put("task_name", a3.f181960a.getResources().getString(R.string.bro, com.tencent.mm.sdk.platformtools.a0.a(a3.f181960a, i16)));
        } else {
            map.put("task_name", a3.f181960a.getResources().getString(R.string.brn));
        }
        m2.j("MicroMsg.Updater.PluginUpdater", "results = %s.", map);
        return map;
    }

    public void Ca() {
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
        kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
        sharedPreferences.edit().putString("KeyXUpdateVersion", "").apply();
    }

    public void Fa() {
        m2.j("MicroMsg.Updater.PluginUpdater", "clickCheckUpdateRedDot", null);
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
        kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
        sharedPreferences.edit().putInt("RedDotCheckUpdateTab", 0).putInt("RedDotAboutWechatTab", 0).putInt("RedDotSettingTab", 0).putInt("RedDotBottomTab", 0).apply();
    }

    public void Ia(boolean z16) {
        m2.j("MicroMsg.Updater.PluginUpdater", "clickManualUpdaterTabRedDot", null);
        if (z16) {
            SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
            kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
            sharedPreferences.edit().putInt("RedCheckManualUpdaterTab", 0).putInt("RedDotAboutWechatTab", 0).putInt("RedDotSettingTab", 0).putInt("RedDotBottomTab", 0).apply();
        } else {
            SharedPreferences sharedPreferences2 = a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
            kotlin.jvm.internal.o.f(sharedPreferences2, "getSharedPreferences(...)");
            sharedPreferences2.edit().putInt("RedDotAboutWechatTab", 0).putInt("RedDotSettingTab", 0).putInt("RedDotBottomTab", 0).apply();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean Ka(hj1.n r10, int r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: la4.o.Ka(hj1.n, int, boolean):boolean");
    }

    public String Ma() {
        int i16 = z.f182623h;
        if ((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) {
            String strL = c1.f378898a.l(y.RepairerConfig_Updater_TinkerBaseId_String, "");
            if (!x8.K0(strL)) {
                m2.j("MicroMsg.Updater.PluginUpdater", "getBasePatchId, repairerBaseId = %s", strL);
                return strL;
            }
        }
        String str = vj0.a.f383350j;
        boolean z16 = x8.f182599a;
        String str2 = str != null ? str : "";
        m2.j("MicroMsg.Updater.PluginUpdater", "getBasePatchId, baseTinkerId = %s", str2);
        return str2;
    }

    public String Na() {
        int i16 = z.f182623h;
        if ((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) {
            String strL = c1.f378898a.l(y.RepairerConfig_Updater_TinkerPatchId_String, "");
            if (!x8.K0(strL)) {
                m2.j("MicroMsg.Updater.PluginUpdater", "getBasePatchId, repairerPatchId = %s", strL);
                return strL;
            }
        }
        String strA = vj0.a.a();
        boolean z16 = x8.f182599a;
        return strA == null ? "" : strA;
    }

    public boolean Pa() {
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
        kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getInt("RedCheckManualUpdaterTab", 0) == 1;
    }

    public boolean Ra() throws NumberFormatException {
        try {
            String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_full_pkg_update_default_params, "", true);
            if (x8.K0(strFa)) {
                m2.j("MicroMsg.Updater.PluginUpdater", "tabConfig = null.", null);
                return false;
            }
            int i16 = Integer.parseInt(new JSONObject(strFa).getString("minBaseApk").substring(2), 16);
            int i17 = lf.f366626g;
            m2.j("MicroMsg.Updater.PluginUpdater", "hasXUpdateVersion minBaseApk = %s", Integer.valueOf(i16));
            return i16 > i17;
        } catch (JSONException unused) {
            return false;
        }
    }

    public boolean Sa(c96 c96Var) {
        if (c96Var == null) {
            m2.e("MicroMsg.Updater.PluginUpdater", "isApkHasUpdateIndialogInfo, dialoginfo = null.", null);
            return false;
        }
        if (x8.K0(c96Var.f396248h)) {
            m2.e("MicroMsg.Updater.PluginUpdater", "isApkHasUpdateIndialogInfo, dialoginfo.oldApkMd5 = null.", null);
            fy2.f.h(1001, c96Var.f396257t);
            return true;
        }
        if (c96Var.f396257t == 4) {
            String strG = ly2.e.g(ly2.e.i(a3.f181960a));
            m2.j("MicroMsg.Updater.PluginUpdater", "checkTinkerBoostInstall, HdiffApk, oldApkMd5 is equal?: %s\uff0c dialogInfo.newApkPath = %s, oldApkMd5  = %s, dialogInfo.oldApkMd5 = %s.", Boolean.valueOf(c96Var.f396248h.equalsIgnoreCase(strG)), c96Var.f396245e, strG, c96Var.f396248h);
            if (!c96Var.f396248h.equalsIgnoreCase(strG)) {
                ly2.e.f(a3.f181960a);
                if (((o) ((ma4.e) n0.c(ma4.e.class))).Pa()) {
                    ((o) ((ma4.e) n0.c(ma4.e.class))).Ia(true);
                }
                x.b();
                fy2.f.e();
                return true;
            }
        } else {
            String strG2 = ly2.e.g(ly2.e.i(a3.f181960a));
            m2.j("MicroMsg.Updater.PluginUpdater", "isApkHasUpdateIndialogInfo, oldApkMd5 = %s.", strG2);
            if (!c96Var.f396248h.equalsIgnoreCase(strG2)) {
                ly2.e.f(a3.f181960a);
                if (((o) ((ma4.e) n0.c(ma4.e.class))).Pa()) {
                    ((o) ((ma4.e) n0.c(ma4.e.class))).Ia(true);
                }
                x.b();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ta(int r21, android.content.Context r22) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: la4.o.Ta(int, android.content.Context):void");
    }

    public boolean aa(Context context, String str) {
        m2.j("MicroMsg.Updater.PluginUpdater", "HdiffApk checkAndShowInstallPatchDialog, newApkMd5 = " + str, null);
        String strL = ly2.e.l(str);
        if (!w6.k(strL) || !yj.b.a(strL) || !ly2.e.n(strL)) {
            return false;
        }
        m2.j("MicroMsg.Updater.PluginUpdater", "checkAndShowInstallPatchDialog apk ready %s." + strL, null);
        r1 r1Var = new r1(context);
        r1Var.g(context.getString(R.string.k3o));
        r1Var.n(context.getString(R.string.k3n));
        r1Var.j(context.getString(R.string.k3m));
        r1Var.l(new n(this, strL));
        r1Var.o();
        return true;
    }

    public void cb(int i16) {
        m2.j("MicroMsg.Updater.PluginUpdater", "setFullCheckUpdateRedDot %s", Integer.valueOf(i16));
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 26L, 1L, false);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 25L, 1L, false);
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
        kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
        sharedPreferences.edit().putInt("KeyCurrentUpdateVersion", i16).putInt("RedDotCheckUpdateTab", 1).apply();
    }

    public final boolean da(TinkerSyncResponse tinkerSyncResponse) {
        boolean z16;
        ((ma4.e) n0.c(ma4.e.class)).getClass();
        g0 g0Var = this.f297042i;
        if (g0Var == null || !g0Var.isShowing()) {
            z16 = false;
        } else {
            m2.j("MicroMsg.Updater.PluginUpdater", "checkHdiffInstall.HdiffApk update dialog is showing.", null);
            z16 = true;
        }
        if (z16) {
            m2.j("MicroMsg.Updater.PluginUpdater", "checkHdiffInstall.HdiffApk update dialog is showing.", null);
            return false;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            vb(tinkerSyncResponse);
        } else {
            ((t0) t0.f344539d).B(new g(this, tinkerSyncResponse));
        }
        return false;
    }

    public void fa() {
        if (this.f297039f) {
            m2.j("MicroMsg.Updater.PluginUpdater", "checkInitTpcConfig but has init", null);
        }
        r7 r7Var = q7.f199827a;
        String dir = vj0.b.i0("TPCFileTemp").o();
        kotlin.jvm.internal.o.g(dir, "dir");
        mv4.h.f307349b = dir;
        mv4.d.f307344a = new e(this);
        this.f297039f = true;
        m2.j("MicroMsg.Updater.PluginUpdater", "initTpcConfig success", null);
    }

    public boolean ga() {
        Context context = a3.f181960a;
        c96 c96VarM = ly2.e.m();
        m2.j("MicroMsg.Updater.PluginUpdater", "checkMMDiffBoostInstall, dialogInfo = %s.", c96VarM);
        if (c96VarM == null) {
            return false;
        }
        m2.j("MicroMsg.Updater.PluginUpdater", "checkMMDiffBoostInstall, have tinker update.", null);
        ((t0) t0.f344539d).g(new m(this, c96VarM, context));
        return false;
    }

    public void hb(int i16) {
        m2.j("MicroMsg.Updater.PluginUpdater", "setCheckUpdateWithoutRedDot %s", Integer.valueOf(i16));
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 26L, 1L, false);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 25L, 1L, false);
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
        kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
        sharedPreferences.edit().putInt("KeyCurrentUpdateVersion", i16).apply();
    }

    public void lb(int i16) {
        m2.j("MicroMsg.Updater.PluginUpdater", "setFullCheckUpdateRedDot %s", Integer.valueOf(i16));
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 26L, 1L, false);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 25L, 1L, false);
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
        kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
        sharedPreferences.edit().putString("KeyXUpdateVersion", "").putInt("KeyCurrentUpdateVersion", i16).putInt("RedDotCheckUpdateTab", 1).putInt("RedDotAboutWechatTab", 1).putInt("RedDotSettingTab", 1).putInt("RedDotBottomTab", 1).apply();
    }

    public void ma(boolean z16, boolean z17, boolean z18) {
        ((ma4.e) n0.c(ma4.e.class)).getClass();
        synchronized (this.f297038e) {
            q3 q3Var = this.f297038e[0];
            if (q3Var == null) {
                m2.e("MicroMsg.Updater.PluginUpdater", "[-] Unexpected that mmHandler is null.", null);
                return;
            }
            if (q3Var.hasMessages(this.f297037d)) {
                m2.j("MicroMsg.Updater.PluginUpdater", "checkMMdiffUpdatePatchPkgVersion hasMessages.", null);
                this.f297038e[0].removeMessages(this.f297037d);
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = this.f297037d;
            messageObtain.arg1 = z16 ? 1 : 0;
            messageObtain.arg2 = z17 ? 1 : 0;
            this.f297038e[0].sendMessageDelayed(messageObtain, z18 ? 0L : 3000L);
            m2.j("MicroMsg.Updater.PluginUpdater", "checkMMdiffUpdatePatchPkgVersion send.", null);
        }
    }

    public void ob(int i16) {
        m2.j("MicroMsg.Updater.PluginUpdater", "setFullCheckUpdateRedDotWhenMMDiff %s", Integer.valueOf(i16));
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 26L, 1L, false);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 25L, 1L, false);
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
        kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
        sharedPreferences.edit().putString("KeyXUpdateVersion", "").putInt("KeyTinkerPatchVersion", i16).putInt("RedCheckManualUpdaterTab", 1).putInt("RedDotAboutWechatTab", 1).putInt("RedDotSettingTab", 1).putInt("RedDotBottomTab", 1).apply();
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        x.c();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        synchronized (this.f297038e) {
            this.f297038e[0] = new f(this);
        }
    }

    public boolean sa(hj1.n nVar) {
        if (nVar != null) {
            TinkerSyncResponse tinkerSyncResponse = (TinkerSyncResponse) nVar;
            if (tinkerSyncResponse.a() && tinkerSyncResponse.i() && !tinkerSyncResponse.h() && !tinkerSyncResponse.f()) {
                m2.j("MicroMsg.Updater.PluginUpdater", "checkTinkerSyncResponseVaild, yes, response = %s", nVar);
                return true;
            }
        }
        m2.j("MicroMsg.Updater.PluginUpdater", "checkTinkerSyncResponseVaild, no, response = %s", nVar);
        return false;
    }

    public void sb(int i16) {
        m2.j("MicroMsg.Updater.PluginUpdater", "setFullCheckUpdateRedDotWhenMMDiff %s", Integer.valueOf(i16));
        if (i16 == 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 26L, 1L, false);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1429L, 25L, 1L, false);
        SharedPreferences sharedPreferences = a3.f181960a.getSharedPreferences("UpdaterConfigSharedPreferences", 0);
        kotlin.jvm.internal.o.f(sharedPreferences, "getSharedPreferences(...)");
        sharedPreferences.edit().putInt("KeyTinkerPatchVersion", i16).putInt("RedCheckManualUpdaterTab", 1).putInt("RedDotAboutWechatTab", 1).apply();
    }

    public final void vb(TinkerSyncResponse tinkerSyncResponse) {
        g0 g0Var = this.f297042i;
        if (g0Var != null && g0Var.isShowing()) {
            m2.j("MicroMsg.Updater.PluginUpdater", "checkHdiffInstall.HdiffApk update dialog is showing.", null);
            return;
        }
        boolean z16 = tinkerSyncResponse.e() == 4;
        m2.j("MicroMsg.Updater.PluginUpdater", "checkHdiffInstall.HdiffApk show update dialog", null);
        r1 r1Var = new r1(a3.f181960a);
        r1Var.g(x8.K0(tinkerSyncResponse.b()) ? a3.f181960a.getString(R.string.k43) : tinkerSyncResponse.b());
        r1Var.m(R.string.fdx);
        r1Var.a(true);
        r1Var.b(new h(this, tinkerSyncResponse, z16));
        r1Var.e(new i(this));
        r1Var.o();
        r3 r3Var = this.f297043m;
        if (r3Var != null) {
            r3Var.dismiss();
            this.f297043m = null;
        }
        this.f297042i = r1Var.f198589c;
        fy2.f.k(z16 ? 108 : ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, z16 ? 108L : 308L, 1L, false);
    }

    public String ya(int i16) throws JSONException, NumberFormatException {
        String str = "";
        if (lf.f366628i) {
            m2.j("MicroMsg.Updater.PluginUpdater", "is GP version: %s", Integer.valueOf(lf.f366626g));
            return "";
        }
        ((ma4.e) n0.c(ma4.e.class)).getClass();
        try {
            String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_full_pkg_update_default_params, "", true);
            if (x8.K0(strFa)) {
                m2.j("MicroMsg.Updater.PluginUpdater", "tabConfig = null.", null);
                return "";
            }
            JSONObject jSONObject = new JSONObject(strFa);
            int i17 = Integer.parseInt(jSONObject.getString("minBaseApk").substring(2), 16);
            int i18 = lf.f366626g;
            String string = jSONObject.getString("updateWebviewUrl");
            try {
                m2.j("MicroMsg.Updater.PluginUpdater", "minBaseApk = %s, updateWebviewUrl = %s.", Integer.valueOf(i17), string);
                if (i17 > i18 && !x8.K0(string)) {
                    if (i16 == 1) {
                        ((o) ((ma4.e) n0.c(ma4.e.class))).cb(i17);
                    } else if (i16 != 2) {
                        ((o) ((ma4.e) n0.c(ma4.e.class))).lb(i17);
                    } else {
                        ((o) ((ma4.e) n0.c(ma4.e.class))).hb(i17);
                    }
                    return string;
                }
                return "";
            } catch (Exception e16) {
                e = e16;
                str = string;
                m2.s("MicroMsg.Updater.PluginUpdater", "parse tabconfig failed: %s", e.getMessage());
                return str;
            }
        } catch (Exception e17) {
            e = e17;
        }
    }
}
