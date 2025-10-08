package hy2;

import android.text.TextUtils;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import tq4.lf;
import v55.c1;
import wq4.rf5;
import wq4.rr4;

/* loaded from: classes9.dex */
public abstract class p implements so4.a {

    /* renamed from: a */
    public static String f265664a = "000";

    /* renamed from: b */
    public static final String[] f265665b;

    /* renamed from: c */
    public static final String[] f265666c;

    static {
        iw1.d0 d0Var = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var2 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var3 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var4 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var5 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var6 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var7 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var8 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var9 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var10 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var11 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var12 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var13 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var14 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var15 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var16 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        f265665b = new String[]{"clicfg_tinker_patch_pkg_update_params_0", "clicfg_tinker_patch_pkg_update_params_1", "clicfg_tinker_patch_pkg_update_params_2", "clicfg_tinker_patch_pkg_update_params_3", "clicfg_tinker_patch_pkg_update_params_4", "clicfg_tinker_patch_pkg_update_params_5", "clicfg_tinker_patch_pkg_update_params_6", "clicfg_tinker_patch_pkg_update_params_7", "clicfg_tinker_patch_pkg_update_params_8", "clicfg_tinker_patch_pkg_update_params_9", "clicfg_tinker_patch_pkg_update_params_10", "clicfg_tinker_patch_pkg_update_params_11", "clicfg_tinker_patch_pkg_update_params_12", "clicfg_tinker_patch_pkg_update_params_13", "clicfg_tinker_patch_pkg_update_params_14", "clicfg_tinker_patch_pkg_update_params_15"};
        iw1.d0 d0Var17 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var18 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var19 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var20 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var21 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var22 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var23 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var24 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var25 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var26 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var27 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var28 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var29 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var30 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var31 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var32 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        iw1.d0 d0Var33 = iw1.d0.clicfg_gallery_image_edit_icon_hide;
        f265666c = new String[]{"clicfg_mmdiff_patch_pkg_update_params", "clicfg_mmdiff_patch_pkg_update_params_0", "clicfg_mmdiff_patch_pkg_update_params_1", "clicfg_mmdiff_patch_pkg_update_params_2", "clicfg_mmdiff_patch_pkg_update_params_3", "clicfg_mmdiff_patch_pkg_update_params_4", "clicfg_mmdiff_patch_pkg_update_params_5", "clicfg_mmdiff_patch_pkg_update_params_6", "clicfg_mmdiff_patch_pkg_update_params_7", "clicfg_mmdiff_patch_pkg_update_params_8", "clicfg_mmdiff_patch_pkg_update_params_9", "clicfg_mmdiff_patch_pkg_update_params_10", "clicfg_mmdiff_patch_pkg_update_params_11", "clicfg_mmdiff_patch_pkg_update_params_12", "clicfg_mmdiff_patch_pkg_update_params_13", "clicfg_mmdiff_patch_pkg_update_params_14", "clicfg_mmdiff_patch_pkg_update_params_15"};
    }

    public static boolean b(hj1.n nVar) {
        if (nVar != null) {
            TinkerSyncResponse tinkerSyncResponse = (TinkerSyncResponse) nVar;
            if (tinkerSyncResponse.a() && tinkerSyncResponse.i() && !tinkerSyncResponse.h() && !tinkerSyncResponse.f()) {
                m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "checkTinkerSyncResponseVaild, yes, response = %s", nVar);
                return true;
            }
        }
        m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "checkTinkerSyncResponseVaild, no, response = %s", nVar);
        return false;
    }

    public static void c(TinkerSyncResponse tinkerSyncResponse) {
        if (tinkerSyncResponse == null) {
            return;
        }
        Map map = ly2.e.f301311a;
        boolean z16 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_upgrade_force_user_boot_md5_update, 1) == 1;
        m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "isForceUserBootMd5 = %s.", Boolean.valueOf(z16));
        if (!z16 && tinkerSyncResponse.e() == 4) {
            String str = tinkerSyncResponse.f133943i;
            if (!x8.K0(str)) {
                if (str.length() > 8) {
                    String strSubstring = str.substring(str.length() - 8, str.length());
                    if (!x8.K0(strSubstring)) {
                        f265664a = strSubstring;
                    }
                } else if (!x8.K0(str)) {
                    f265664a = str;
                }
            }
            m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "before commandNewApkMd5HardCode, response.newApkMd5 = " + tinkerSyncResponse.f133946o + ", response.oldApkMd5 = " + tinkerSyncResponse.f133947p + ", stack: " + new c4() + ", NEW_APK_MD5_SUFFIX = " + f265664a + ", response.fileMd5 = " + str, null);
            String strG = ly2.e.g(ly2.e.i(a3.f181960a));
            StringBuilder sb6 = new StringBuilder();
            sb6.append(strG);
            sb6.append(f265664a);
            tinkerSyncResponse.f133946o = sb6.toString();
            tinkerSyncResponse.f133947p = strG;
            m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "after commandNewApkMd5HardCode, response.newApkMd5 = " + tinkerSyncResponse.f133946o + ", response.oldApkMd5 = " + tinkerSyncResponse.f133947p, null);
        }
    }

    public static int d(JSONObject jSONObject) {
        if (jSONObject == null) {
            return 0;
        }
        try {
            String strOptString = jSONObject.optString("clientVersion", "");
            if (x8.K0(strOptString)) {
                return 0;
            }
            return Integer.parseInt(strOptString.substring(2), 16);
        } catch (Exception unused) {
            m2.e("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "getJsonClientVersion, targetTinkerJson = %s", jSONObject);
            return 0;
        }
    }

    public static int e() throws JSONException, NumberFormatException {
        int i16 = 0;
        if (lf.f366628i) {
            m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "is GP version: %s", Integer.valueOf(lf.f366626g));
            return 0;
        }
        try {
            String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_full_pkg_update_default_params, "", true);
            if (x8.K0(strFa)) {
                m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "tabConfig = null.", null);
                return 0;
            }
            JSONObject jSONObject = new JSONObject(strFa);
            int i17 = Integer.parseInt(jSONObject.getString("minBaseApk").substring(2), 16);
            try {
                int i18 = lf.f366626g;
                String string = jSONObject.getString("updateWebviewUrl");
                m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "minBaseApk = %s, updateWebviewUrl = %s.", Integer.valueOf(i17), string);
                if (i17 > i18) {
                    if (!x8.K0(string)) {
                        return i17;
                    }
                }
                return 0;
            } catch (Exception e16) {
                i16 = i17;
                e = e16;
                m2.s("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "parse tabconfig failed: %s", e.getMessage());
                return i16;
            }
        } catch (Exception e17) {
            e = e17;
        }
    }

    public static JSONObject f(String str) {
        JSONObject jSONObject;
        Exception e16;
        JSONObject jSONObject2;
        Exception e17;
        int i16 = 0;
        JSONObject jSONObject3 = null;
        int i17 = 0;
        while (true) {
            String[] strArr = f265666c;
            if (i17 >= strArr.length) {
                break;
            }
            try {
                String strIa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia(strArr[i17], "");
                if (!TextUtils.isEmpty(strIa)) {
                    m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "tabConfigMMDIFF = %s", strIa);
                    jSONObject2 = new JSONObject(strIa);
                    if (str.equals(jSONObject2.getString("oldApkMd5"))) {
                        try {
                            m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "mmdiff use this json", null);
                            jSONObject3 = jSONObject2;
                            break;
                        } catch (Exception e18) {
                            e17 = e18;
                            m2.e("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "getXpatchTargetJson, get mmdif json, e = %s", e17);
                            jSONObject3 = jSONObject2;
                            i17++;
                        }
                    } else {
                        continue;
                    }
                }
            } catch (Exception e19) {
                jSONObject2 = jSONObject3;
                e17 = e19;
            }
            i17++;
        }
        JSONObject jSONObject4 = null;
        while (true) {
            String[] strArr2 = f265665b;
            if (i16 >= strArr2.length) {
                break;
            }
            try {
                String strIa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia(strArr2[i16], "");
                if (!TextUtils.isEmpty(strIa2)) {
                    m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "tabConfigTinker = %s", strIa2);
                    jSONObject = new JSONObject(strIa2);
                    if (str.equals(jSONObject.getString("oldApkMd5"))) {
                        try {
                            m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "tinker use this json", null);
                            jSONObject4 = jSONObject;
                            break;
                        } catch (Exception e26) {
                            e16 = e26;
                            m2.e("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "getXpatchTargetJson, get tinker json, e = %s", e16);
                            jSONObject4 = jSONObject;
                            i16++;
                        }
                    } else {
                        continue;
                    }
                }
            } catch (Exception e27) {
                jSONObject = jSONObject4;
                e16 = e27;
            }
            i16++;
        }
        if (d(jSONObject4) >= d(jSONObject3)) {
            jSONObject3 = jSONObject4;
        }
        m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "getXpatchTargetJson, final targetJson = %s", jSONObject3);
        return jSONObject3;
    }

    public static TinkerSyncResponse g() throws JSONException {
        TinkerSyncResponse tinkerSyncResponse;
        JSONObject jSONObject;
        boolean z16;
        boolean z17;
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        boolean z18 = false;
        if (!((i16 == 788529167 || i16 == 788529166) || vs4.c.a())) {
            return null;
        }
        String strL = c1.f378898a.l(v55.y.RepairerConfig_Updater_MMdiffCgi_String, "");
        if (x8.K0(strL)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(strL);
            jSONObject.getString("clientVersion");
            rr4 rr4Var = new rr4();
            rr4Var.f409240i = new rf5();
            rr4Var.f409236e = 2;
            rr4Var.f409239h = 1;
            rr4Var.f409238g = jSONObject.optInt("packageType", 4);
            String string = jSONObject.getString("patchId");
            if (x8.K0(string)) {
                m2.e("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "hardcode patchid, patchid can not null", null);
            } else {
                rr4Var.f409235d = string;
            }
            rr4Var.f409240i.f409031n = jSONObject.getInt("fileSize");
            rr4Var.f409240i.f409026f = jSONObject.getString("cdnUrl");
            rr4Var.f409240i.f409024d = jSONObject.getString("fileMd5");
            z16 = !strL.contains("isShowNotification") || jSONObject.optInt("isShowNotification", 1) == 1;
            z17 = !strL.contains("isShowRedot") || jSONObject.optInt("isShowRedot", 1) == 1;
            if (strL.contains("isShowDialog") && jSONObject.optInt("isShowDialog", 0) == 1) {
                z18 = true;
            }
            tinkerSyncResponse = new TinkerSyncResponse(rr4Var);
        } catch (Exception e16) {
            e = e16;
            tinkerSyncResponse = null;
        }
        try {
            tinkerSyncResponse.f133949r = jSONObject.getString("clientVersion");
            tinkerSyncResponse.f133940f = Integer.valueOf(jSONObject.optInt("packageType", 4));
            tinkerSyncResponse.f133955x = z16;
            tinkerSyncResponse.f133956y = z17;
            tinkerSyncResponse.f133957z = z18;
            tinkerSyncResponse.B = jSONObject.optInt("showDialogIntervalTime", 6);
            tinkerSyncResponse.C = jSONObject.optInt("showDialogMaxTimes", 3);
            tinkerSyncResponse.f133946o = jSONObject.getString("newApkMd5");
            tinkerSyncResponse.f133947p = jSONObject.getString("oldApkMd5");
            m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "hardcode\uff0crespone = %s" + tinkerSyncResponse, null);
        } catch (Exception e17) {
            e = e17;
            m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "hardCodeMMdiffResponeForTest e = " + e, null);
            return tinkerSyncResponse;
        }
        return tinkerSyncResponse;
    }

    public static hj1.n h(hj1.n nVar, boolean z16) throws JSONException, NumberFormatException {
        int iQ;
        int i16;
        boolean z17;
        boolean z18;
        boolean z19;
        TinkerSyncResponse tinkerSyncResponse;
        rr4 rr4Var;
        String string;
        Map map = ly2.e.f301311a;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_upgrade_force_stop_xpatch_all_update, 0) == 1) {
            m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "hardCodeXkeyMMdiffResponeForReddot, isForceStopTinkerXpatchAllMerge.", null);
            return null;
        }
        try {
            String strI = ly2.e.i(a3.f181960a);
            String strG = ly2.e.g(strI);
            m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "hardCodeXkeyMMdiffResponeForReddot, baseApkMD5 = %s, baseApkPath = %s.", strG, strI);
            JSONObject jSONObjectF = f(strG);
            if (jSONObjectF == null) {
                m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "hardCodeXkeyMMdiffResponeForReddot, json is null.", null);
                return null;
            }
            try {
                int i17 = jSONObjectF.getInt("packageType");
                boolean z26 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_upgrade_force_stop_tinker_xpatch_auto_update, 0) == 1;
                m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "isForceStopTinkerXpatchAutoMerge = %s, isAuto = %s, packageType = %s.", Boolean.valueOf(z26), Boolean.valueOf(z16), Integer.valueOf(i17));
                if (z16 && i17 == 2 && z26) {
                    m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "isForceStopTinkerXpatchMaunalMerge false.", null);
                    return null;
                }
                iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
                iw1.d0 d0Var = iw1.d0.clicfg_upgrade_force_stop_tinker_xpatch_maunal_update;
                m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "isForceStopTinkerXpatchMaunalMerge = %s, isAuto = %s, packageType = %s.", Boolean.valueOf(((oy1.e) e0Var).sa(d0Var, 0) == 1), Boolean.valueOf(z16), Integer.valueOf(i17));
                if (!z16 && i17 == 2) {
                    if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(d0Var, 0) == 1) {
                        m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "isForceStopTinkerXpatchMaunalMerge false.", null);
                        return null;
                    }
                }
                if (z16 && jSONObjectF.optInt("isAutoPatchUpdateEnable", 0) != 1) {
                    m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "isAutoPatchUpdateEnable false.", null);
                    return null;
                }
                String string2 = jSONObjectF.getString("clientVersion");
                String string3 = jSONObjectF.getString("cdnUrl");
                String string4 = jSONObjectF.getString("fileMd5");
                int i18 = jSONObjectF.getInt("fileSize");
                String string5 = jSONObjectF.getString("oldApkMd5");
                m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "hardCodeXkeyMMdiffResponeForReddot\uff0cx patch reddot, clientVersion = %s, cdnUrl = %s, fileMd5 = %s, fileSize = %s, oldApkMd5 = %s, baseApkMD5 = %s, baseApkMD5.equals(oldApkMd5)? = %s, BuildInfo.CLIENT_VERSION = %s", string2, string3, string4, Integer.valueOf(i18), string5, strG, Boolean.valueOf(strG.equals(string5)), com.tencent.mm.sdk.platformtools.z.f182622g);
                if (!x8.K0(string2) && !x8.K0(string3) && !x8.K0(string4) && i18 != 0 && strG.equals(string5)) {
                    int iE = e();
                    int i19 = Integer.parseInt(string2.substring(2), 16);
                    int i26 = lf.f366626g;
                    if (nVar instanceof TinkerSyncResponse) {
                        try {
                            iQ = ly2.e.q(((TinkerSyncResponse) nVar).f133949r);
                        } catch (Exception unused) {
                            iQ = 0;
                        }
                        m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "hardCodeXkeyMMdiffResponeForReddot x patch redot, currentResponse.clientVersion = %s, xkey clientVersion = %s.", ((TinkerSyncResponse) nVar).f133949r, string2);
                        i16 = iQ;
                    } else {
                        i16 = 0;
                    }
                    boolean z27 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_upgrade_force_tinker_xpatch_importantest, 0) == 1;
                    m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "hardCodeXkeyMMdiffResponeForReddot x patch redot, xKeyTargetApk = %s, mmdiffTargetVersion = %s, currentApkClientVersionCode = %s, tinkerPatchVersion = %s.", Integer.valueOf(iE), Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i16));
                    Object[] objArr = new Object[3];
                    objArr[0] = Boolean.valueOf(i19 <= i26);
                    objArr[1] = Boolean.valueOf(i19 < iE);
                    objArr[2] = Boolean.valueOf(i19 <= i16);
                    m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "less than versioncode\uff0c mmdiffTargetVersion <= currentApkClientVersionCode = %s, less than x redot\uff0c mmdiffTargetVersion < xKeyTargetApk  = %s, less than boot config\uff0cmmdiffTargetVersion <= tinkerPatchVersion = %s.", objArr);
                    if (i19 <= i26 || (!z16 && i19 < iE)) {
                        m2.e("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "use x patch to be repsone.", null);
                        if ((i17 != 2 || !z27) && i19 <= i16) {
                            return null;
                        }
                    }
                    if (i17 == 4) {
                        boolean z28 = jSONObjectF.optInt("isShowNotification", 1) == 1;
                        z18 = jSONObjectF.optInt("isShowRedot", 1) == 1;
                        z17 = jSONObjectF.optInt("isShowDialog", 0) == 1;
                        z19 = z28;
                    } else {
                        z17 = false;
                        z18 = true;
                        z19 = true;
                    }
                    try {
                        jSONObjectF.getString("clientVersion");
                        rr4Var = new rr4();
                        rr4Var.f409240i = new rf5();
                        rr4Var.f409236e = 2;
                        rr4Var.f409239h = 1;
                        rr4Var.f409238g = jSONObjectF.optInt("packageType", 4);
                        string = jSONObjectF.getString("patchId");
                    } catch (Exception e16) {
                        e = e16;
                        tinkerSyncResponse = null;
                    }
                    if (x8.K0(string)) {
                        m2.e("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "x key patch patchid\uff0c patchid can not null", null);
                        return null;
                    }
                    rr4Var.f409235d = string;
                    rr4Var.f409240i.f409031n = jSONObjectF.getInt("fileSize");
                    rr4Var.f409240i.f409026f = jSONObjectF.getString("cdnUrl");
                    rr4Var.f409240i.f409024d = jSONObjectF.getString("fileMd5");
                    tinkerSyncResponse = new TinkerSyncResponse(rr4Var);
                    try {
                        tinkerSyncResponse.f133949r = jSONObjectF.getString("clientVersion");
                        tinkerSyncResponse.f133940f = Integer.valueOf(jSONObjectF.optInt("packageType", -1));
                        tinkerSyncResponse.f133946o = jSONObjectF.getString("newApkMd5");
                        tinkerSyncResponse.f133947p = jSONObjectF.getString("oldApkMd5");
                        tinkerSyncResponse.f133953v = z16;
                        tinkerSyncResponse.f133955x = z19;
                        tinkerSyncResponse.f133956y = z18;
                        tinkerSyncResponse.f133957z = z17;
                        if (i17 == 4) {
                            tinkerSyncResponse.B = jSONObjectF.optInt("showDialogIntervalTime", 6);
                            tinkerSyncResponse.C = jSONObjectF.optInt("showDialogMaxTimes", 1);
                        }
                        m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "use x patch to be respone = %s" + tinkerSyncResponse, null);
                    } catch (Exception e17) {
                        e = e17;
                        m2.j("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "hardCodeXkeyMMdiffResponeForReddot\uff0cx patch redot, e = " + e, null);
                        return tinkerSyncResponse;
                    }
                    return tinkerSyncResponse;
                }
                return null;
            } catch (Exception e18) {
                m2.e("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "e = " + e18 + ", packageType = 0", null);
                return null;
            }
        } catch (Exception e19) {
            m2.e("MicroMsg.Tinker.HdiffBootsCommand.HdiffApk", "hardCodeXkeyMMdiffResponeForReddot x patch redot, parse tabconfig failed: %s", e19.getMessage());
            return null;
        }
    }
}
