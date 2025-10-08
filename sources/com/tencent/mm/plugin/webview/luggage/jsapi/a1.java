package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc.b f172219d;

    public a1(b1 b1Var, zc.b bVar) {
        this.f172219d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String str;
        String str2;
        Context context;
        int i16;
        String str3;
        zc.b bVar = this.f172219d;
        JSONObject jSONObject = bVar.f443392b.f380908c;
        Context context2 = ((zc.u0) bVar.f443391a).f443406d;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        boolean zOptBoolean = jSONObject.optBoolean("isQueryDetail", false);
        String str4 = AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID;
        String str5 = "versionName";
        if (jSONArrayOptJSONArray == null) {
            String strOptString = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
            if (x8.K0(strOptString)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetInstallState", "packageName is null or nil", null);
                bVar.c("get_install_state:no_null_packageName", null);
                return;
            }
            PackageInfo packageInfoA = zc1.b.a(context2, strOptString);
            if (packageInfoA == null) {
                bVar.c("get_install_state:no", null);
                return;
            }
            int i17 = packageInfoA.versionCode;
            String str6 = packageInfoA.versionName;
            HashMap map = new HashMap();
            map.put("versionName", str6);
            map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE, Integer.valueOf(i17));
            if (zOptBoolean) {
                r6 r6Var = new r6(packageInfoA.applicationInfo.sourceDir);
                ((gx.a2) ((hx.y1) bv4.n0.c(hx.y1.class))).getClass();
                String strA = ls1.k.a(r6Var);
                String strDa = x8.K0(strA) ? ((gx.a2) ((hx.y1) bv4.n0.c(hx.y1.class))).da(r6Var) : "";
                if (r6Var.z() > DownloadHelper.SAVE_LENGTH) {
                    map.put("isCloudApk", Boolean.TRUE);
                } else {
                    map.put("isCloudApk", Boolean.FALSE);
                }
                map.put(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, strA);
                map.put("apkSignBlockMd5", strDa);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetInstallState", "doGetInstallState, packageName = " + strOptString + ", version = " + i17 + ", versionName = " + str6 + ", channelId = " + strA + ", apkSignBlockMd5 = " + strDa, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetInstallState", "doGetInstallState, packageName = " + strOptString + ", version = " + i17 + ", versionName = " + str6, null);
            }
            bVar.b("get_install_state:yes_" + i17, map);
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObject6 = new JSONObject();
        int i18 = 0;
        boolean z16 = false;
        while (i18 < jSONArrayOptJSONArray.length()) {
            try {
                String strOptString2 = jSONArrayOptJSONArray.optString(i18);
                JSONArray jSONArray = jSONArrayOptJSONArray;
                PackageInfo packageInfoA2 = zc1.b.a(context2, strOptString2);
                if (packageInfoA2 == null) {
                    context = context2;
                    i16 = 0;
                } else {
                    context = context2;
                    i16 = packageInfoA2.versionCode;
                }
                if (packageInfoA2 == null) {
                    str = str4;
                    str3 = "null";
                } else {
                    str = str4;
                    try {
                        str3 = packageInfoA2.versionName;
                    } catch (Exception unused) {
                    }
                }
                str2 = str5;
                try {
                    StringBuilder sb6 = new StringBuilder();
                    int i19 = i18;
                    sb6.append("getInstallState, packageName = ");
                    sb6.append(strOptString2);
                    sb6.append(", version = ");
                    sb6.append(i16);
                    sb6.append(", versionName = ");
                    sb6.append(str3);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetInstallState", sb6.toString(), null);
                    if (!z16 && i16 > 0) {
                        z16 = true;
                    }
                    jSONObject2.put(strOptString2, i16);
                    jSONObject3.put(strOptString2, str3);
                    if (zOptBoolean && packageInfoA2 != null) {
                        r6 r6Var2 = new r6(packageInfoA2.applicationInfo.sourceDir);
                        ((gx.a2) ((hx.y1) bv4.n0.c(hx.y1.class))).getClass();
                        String strA2 = ls1.k.a(r6Var2);
                        String strDa2 = x8.K0(strA2) ? ((gx.a2) ((hx.y1) bv4.n0.c(hx.y1.class))).da(r6Var2) : "";
                        if (r6Var2.z() > DownloadHelper.SAVE_LENGTH) {
                            jSONObject5.put(strOptString2, false);
                        } else {
                            jSONObject5.put(strOptString2, true);
                        }
                        jSONObject4.put(strOptString2, strA2);
                        jSONObject6.put(strOptString2, strDa2);
                    }
                    i18 = i19 + 1;
                    jSONArrayOptJSONArray = jSONArray;
                    context2 = context;
                    str4 = str;
                    str5 = str2;
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
            }
        }
        str = str4;
        str2 = str5;
        HashMap map2 = new HashMap();
        map2.put("result", jSONObject2.toString());
        map2.put(str2, jSONObject3.toString());
        map2.put(str, jSONObject4.toString());
        map2.put("isCloudApk", jSONObject5.toString());
        map2.put("apkSignBlockMd5", jSONObject6.toString());
        if (z16) {
            bVar.b("get_install_state:yes", map2);
        } else {
            bVar.c("get_install_state:no", null);
        }
    }
}
