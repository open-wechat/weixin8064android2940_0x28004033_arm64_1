package iv2;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import gx.a2;
import hx.y1;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f272663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f272664e;

    public l(m mVar, JSONObject jSONObject) {
        this.f272664e = mVar;
        this.f272663d = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        Object obj;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        String str;
        String strDa;
        String str2;
        String str3;
        String str4;
        Context context;
        int i16;
        String str5;
        Context context2 = a3.f181960a;
        JSONObject jSONObject3 = this.f272663d;
        JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        boolean zOptBoolean = jSONObject3.optBoolean("isQueryDetail", false);
        String str6 = AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID;
        String str7 = "versionName";
        String str8 = AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE;
        m mVar = this.f272664e;
        if (jSONArrayOptJSONArray != null) {
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObject5 = new JSONObject();
            JSONObject jSONObject6 = new JSONObject();
            JSONObject jSONObject7 = new JSONObject();
            JSONObject jSONObject8 = new JSONObject();
            int i17 = 0;
            boolean z16 = false;
            while (i17 < jSONArrayOptJSONArray.length()) {
                try {
                    String strOptString = jSONArrayOptJSONArray.optString(i17);
                    JSONArray jSONArray = jSONArrayOptJSONArray;
                    PackageInfo packageInfoA = zc1.b.a(context2, strOptString);
                    if (packageInfoA == null) {
                        context = context2;
                        i16 = 0;
                    } else {
                        context = context2;
                        i16 = packageInfoA.versionCode;
                    }
                    if (packageInfoA == null) {
                        str2 = str6;
                        str5 = "null";
                    } else {
                        str2 = str6;
                        try {
                            str5 = packageInfoA.versionName;
                        } catch (Exception unused) {
                        }
                    }
                    str3 = str7;
                    try {
                        StringBuilder sb6 = new StringBuilder();
                        str4 = str8;
                        try {
                            sb6.append("getInstallState, packageName = ");
                            sb6.append(strOptString);
                            sb6.append(", version = ");
                            sb6.append(i16);
                            sb6.append(", versionName = ");
                            sb6.append(str5);
                            m2.j("LiteAppJsApiGetInstallState", sb6.toString(), null);
                            if (!z16 && i16 > 0) {
                                z16 = true;
                            }
                            jSONObject4.put(strOptString, i16);
                            jSONObject5.put(strOptString, str5);
                            if (zOptBoolean && packageInfoA != null) {
                                r6 r6Var = new r6(packageInfoA.applicationInfo.sourceDir);
                                ((a2) ((y1) bv4.n0.c(y1.class))).getClass();
                                String strA = ls1.k.a(r6Var);
                                String strDa2 = x8.K0(strA) ? ((a2) ((y1) bv4.n0.c(y1.class))).da(r6Var) : "";
                                if (r6Var.z() > DownloadHelper.SAVE_LENGTH) {
                                    jSONObject7.put(strOptString, false);
                                } else {
                                    jSONObject7.put(strOptString, true);
                                }
                                jSONObject6.put(strOptString, strA);
                                jSONObject8.put(strOptString, strDa2);
                            }
                            i17++;
                            jSONArrayOptJSONArray = jSONArray;
                            context2 = context;
                            str6 = str2;
                            str7 = str3;
                            str8 = str4;
                        } catch (Exception unused2) {
                        }
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                }
            }
            str2 = str6;
            str3 = str7;
            str4 = str8;
            HashMap map = new HashMap();
            if (z16) {
                map.put(str4, jSONObject4);
                map.put(str3, jSONObject5);
                map.put(str2, jSONObject6);
                map.put("isCloudApk", jSONObject7);
                map.put("apkSignBlockMd5", jSONObject8);
            }
            map.put("state", Boolean.valueOf(z16));
            mVar.f134947f.c(map);
            return;
        }
        String strOptString2 = jSONObject3.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        if (x8.K0(strOptString2)) {
            m2.j("LiteAppJsApiGetInstallState", "packageName is null or nil", null);
            mVar.f134947f.a("get_install_state:no_null_packageName");
            return;
        }
        PackageInfo packageInfoA2 = zc1.b.a(context2, strOptString2);
        int i18 = packageInfoA2 == null ? 0 : packageInfoA2.versionCode;
        String str9 = packageInfoA2 == null ? "null" : packageInfoA2.versionName;
        m2.j("LiteAppJsApiGetInstallState", "doGetInstallState, packageName = " + strOptString2 + ", version = " + i18 + ", versionName = " + str9, null);
        if (packageInfoA2 == null) {
            HashMap map2 = new HashMap();
            map2.put("state", Boolean.FALSE);
            mVar.f134947f.c(map2);
            return;
        }
        HashMap map3 = new HashMap();
        JSONObject jSONObject9 = new JSONObject();
        JSONObject jSONObject10 = new JSONObject();
        try {
            jSONObject9.put(strOptString2, i18);
            jSONObject10.put(strOptString2, str9);
        } catch (JSONException unused5) {
        }
        if (zOptBoolean) {
            JSONObject jSONObject11 = new JSONObject();
            obj = "state";
            JSONObject jSONObject12 = new JSONObject();
            jSONObject = jSONObject10;
            JSONObject jSONObject13 = new JSONObject();
            r6 r6Var2 = new r6(packageInfoA2.applicationInfo.sourceDir);
            ((a2) ((y1) bv4.n0.c(y1.class))).getClass();
            String strA2 = ls1.k.a(r6Var2);
            if (x8.K0(strA2)) {
                str = "LiteAppJsApiGetInstallState";
                strDa = ((a2) ((y1) bv4.n0.c(y1.class))).da(r6Var2);
                try {
                    jSONObject13.put(strOptString2, strDa);
                } catch (JSONException e16) {
                    throw new RuntimeException(e16);
                }
            } else {
                str = "LiteAppJsApiGetInstallState";
                try {
                    jSONObject11.put(strOptString2, strA2);
                    strDa = "";
                } catch (JSONException e17) {
                    throw new RuntimeException(e17);
                }
            }
            try {
                jSONObject12.put(strOptString2, r6Var2.z() > DownloadHelper.SAVE_LENGTH);
                map3.put("isCloudApk", jSONObject12);
                map3.put(AssistantStore.DownloadInfos.DownloadInfoColumns.CHANNELID, jSONObject11);
                map3.put("apkSignBlockMd5", jSONObject13);
                m2.j(str, "doGetInstallState, packageName = " + strOptString2 + ", version = " + i18 + ", versionName = " + str9 + ", channelId = " + strA2 + ", apkSignBlockMd5 = " + strDa, null);
                jSONObject2 = jSONObject9;
            } catch (JSONException e18) {
                throw new RuntimeException(e18);
            }
        } else {
            obj = "state";
            jSONObject = jSONObject10;
            jSONObject2 = jSONObject9;
        }
        map3.put(AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE, jSONObject2);
        map3.put("versionName", jSONObject);
        map3.put(obj, Boolean.TRUE);
        mVar.f134947f.c(map3);
    }
}
