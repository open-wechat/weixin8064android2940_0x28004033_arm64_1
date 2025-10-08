package h21;

import android.content.ContentValues;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaEntryInfo;
import com.tencent.mm.plugin.appbrand.config.WxaProfileAttributes;
import com.tencent.mm.plugin.appbrand.zf;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protocal.protobuf.AppCommentModule;
import com.tencent.mm.protocal.protobuf.GetProfileInfoResponse;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class q3 extends i2 {

    /* renamed from: e */
    public static final v55.x0 f258340e = new v55.x0(new q3$$a(), null);

    public static WxaProfileAttributes a(String str, boolean z16) {
        if (!x8.K0(str) && rg0.j1.a()) {
            String[] strArr = {"appId", gl.d4.COL_USERNAME, "nickname", "signature", "brandIconURL", "dynamicInfo", "versionInfo", "appInfo", "registerSource", "bindWxaInfo"};
            s3 s3VarPa = h9.Pa();
            b5 b5VarV1 = z16 ? s3VarPa.v1(str, strArr) : s3VarPa.G1(str, strArr);
            if (b5VarV1 != null) {
                WxaProfileAttributes wxaProfileAttributes = new WxaProfileAttributes();
                wxaProfileAttributes.f73075d = b5VarV1.field_username;
                wxaProfileAttributes.f73076e = b5VarV1.field_appId;
                wxaProfileAttributes.f73077f = b5VarV1.field_nickname;
                wxaProfileAttributes.f73078g = b5VarV1.field_signature;
                wxaProfileAttributes.f73079h = b5VarV1.field_brandIconURL;
                List list = b5VarV1.E0().f258386b;
                int i16 = -1;
                wxaProfileAttributes.f73092x = b5VarV1.F0() == null ? -1 : b5VarV1.F0().f73025f;
                int i17 = 0;
                if (b5VarV1.f258125v1 == null && !x8.K0(b5VarV1.field_bindWxaInfo)) {
                    try {
                        JSONArray jSONArrayOptJSONArray = new JSONObject(b5VarV1.field_bindWxaInfo).optJSONArray("bizEntryInfo");
                        if (jSONArrayOptJSONArray != null) {
                            b5VarV1.f258125v1 = new LinkedList();
                            for (int i18 = 0; i18 < jSONArrayOptJSONArray.length(); i18++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i18);
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString = jSONObjectOptJSONObject.optString(gl.d4.COL_USERNAME);
                                    if (!x8.K0(strOptString)) {
                                        WxaAttributes$WxaEntryInfo wxaAttributes$WxaEntryInfo = new WxaAttributes$WxaEntryInfo();
                                        wxaAttributes$WxaEntryInfo.f73008d = strOptString;
                                        wxaAttributes$WxaEntryInfo.f73009e = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                                        wxaAttributes$WxaEntryInfo.f73011g = jSONObjectOptJSONObject.optString("icon_url");
                                        ((LinkedList) b5VarV1.f258125v1).add(wxaAttributes$WxaEntryInfo);
                                    }
                                }
                            }
                        }
                    } catch (Exception unused) {
                        b5VarV1.f258125v1 = null;
                    }
                }
                wxaProfileAttributes.f73080i = b5VarV1.f258125v1;
                wxaProfileAttributes.f73083o = b5VarV1.D0() != null ? b5VarV1.D0().f258304q : 0;
                wxaProfileAttributes.f73084p = b5VarV1.D0() != null ? b5VarV1.D0().f258305r : 0;
                wxaProfileAttributes.f73086r = b5VarV1.D0() != null ? b5VarV1.D0().f258306s : 0;
                wxaProfileAttributes.f73085q = b5VarV1.E0().f258385a.H;
                wxaProfileAttributes.f73093y = b5VarV1.F0() == null ? 0 : b5VarV1.F0().f73023d;
                if (!z16) {
                    if (x8.K0(str)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrStorageHelper", "getCommentScore username nil", null);
                    } else {
                        try {
                            byte[] bArrJ = com.tencent.mm.sdk.platformtools.r4.H("appbrand_profile_info_mmkv_name" + str).j("appbrand_profile_info_key");
                            if (bArrJ != null) {
                                GetProfileInfoResponse getProfileInfoResponse = new GetProfileInfoResponse();
                                getProfileInfoResponse.parseFrom(bArrJ);
                                AppCommentModule appCommentModule = getProfileInfoResponse.comment_info;
                                if (appCommentModule != null) {
                                    i16 = x8.K0(appCommentModule.score_str) ? 0 : getProfileInfoResponse.comment_info.score_num;
                                }
                            }
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrStorageHelper", "getCommentScore exp:%s", e16);
                        }
                    }
                    i17 = i16;
                }
                wxaProfileAttributes.f73094z = i17;
                try {
                    wxaProfileAttributes.f73081m = b5VarV1.D0().f258291d;
                    wxaProfileAttributes.f73087s = b5VarV1.D0().f258301n;
                    wxaProfileAttributes.f73088t = b5VarV1.D0().f258302o;
                    wxaProfileAttributes.f73089u = b5VarV1.D0().f258303p;
                    JSONObject jSONObject = t2.f258374a;
                    wxaProfileAttributes.f73090v = t2.f258374a.toString();
                } catch (NullPointerException unused2) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrStorageHelper", "assembleProfileAttrs, NULL appInfo, usernameOrAppId = %s", str);
                }
                try {
                    wxaProfileAttributes.f73091w = x8.K0(b5VarV1.field_registerSource) ? "" : new JSONObject(b5VarV1.field_registerSource).optString("RegisterBody", "");
                } catch (Exception unused3) {
                }
                return wxaProfileAttributes;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo b(java.lang.String r24, java.lang.String r25, int r26, long r27, boolean r29, java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h21.q3.b(java.lang.String, java.lang.String, int, long, boolean, java.lang.String):com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo");
    }

    public static AppBrandSysConfigWC c(b5 b5Var) {
        AppBrandSysConfigWC appBrandSysConfigWC = null;
        if (b5Var != null) {
            try {
                appBrandSysConfigWC = (AppBrandSysConfigWC) zf.a(new r3(), b5Var);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrStorageHelper", "assembleSysConfig, <init> e = %s", e16);
                return null;
            }
        }
        if (appBrandSysConfigWC != null) {
            appBrandSysConfigWC.W = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("ClientBenchmarkLevel", -1);
            appBrandSysConfigWC.f28829x = "1".equals(h9.ya().G0(appBrandSysConfigWC.f258267e + "_PerformancePanelEnabled", "0"));
            appBrandSysConfigWC.f72914s1 = b5Var.D0() != null ? b5Var.D0().f258304q : 0;
            appBrandSysConfigWC.f72915t1 = b5Var.D0() != null ? b5Var.D0().f258305r : 0;
            appBrandSysConfigWC.f72917v1 = b5Var.D0() != null ? b5Var.D0().f258306s : 0;
            appBrandSysConfigWC.f72918w1 = b5Var.D0() != null ? b5Var.D0().f258308u : 0;
            appBrandSysConfigWC.f72919x1 = b5Var.D0() != null ? b5Var.D0().f258309v : 0;
            appBrandSysConfigWC.f72916u1 = b5Var.E0().f258385a.H;
            appBrandSysConfigWC.f72921y1 = b5Var.field_passThroughInfo;
            appBrandSysConfigWC.f72922z1 = b5Var.field_stablePassThroughInfo;
        }
        return appBrandSysConfigWC;
    }

    public static String d(String str) {
        b5 b5VarG1;
        if (x8.K0(str) || (b5VarG1 = h9.Pa().G1(str, "appId")) == null) {
            return null;
        }
        return b5VarG1.field_appId;
    }

    public static String e(String str) {
        b5 b5VarV1;
        if (x8.K0(str) || (b5VarV1 = h9.Pa().v1(str, gl.d4.COL_USERNAME)) == null) {
            return null;
        }
        return b5VarV1.field_username;
    }

    public static q3 f() {
        if (h9.Pa() != null) {
            return (q3) f258340e.b();
        }
        throw new nt0.c();
    }

    public static boolean g(String str) {
        b5 b5VarG1;
        return (h9.Pa() == null || (b5VarG1 = h9.Pa().G1(str, "appInfo")) == null || b5VarG1.D0() == null || !b5VarG1.D0().c()) ? false : true;
    }

    public static void h(String str) {
        s3 s3VarPa = h9.Pa();
        s3VarPa.getClass();
        if (x8.K0(str)) {
            return;
        }
        ContentValues contentValues = new ContentValues(2);
        contentValues.put("syncVersion", "");
        contentValues.put("syncTimeSecond", (Long) 0L);
        s3VarPa.f258287d.e(s3VarPa.getTableName(), contentValues, String.format(Locale.US, "%s=?", gl.d4.COL_USERNAME), new String[]{str});
    }
}
