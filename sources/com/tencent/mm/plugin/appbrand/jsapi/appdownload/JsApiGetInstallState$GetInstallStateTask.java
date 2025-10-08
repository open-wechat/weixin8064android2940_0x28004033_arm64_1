package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.content.pm.PackageInfo;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
class JsApiGetInstallState$GetInstallStateTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiGetInstallState$GetInstallStateTask> CREATOR = new f0();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74385f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f74386g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74387h;

    /* renamed from: i, reason: collision with root package name */
    public String f74388i;

    /* renamed from: m, reason: collision with root package name */
    public String f74389m;

    /* renamed from: n, reason: collision with root package name */
    public JSONArray f74390n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f74391o;

    /* renamed from: p, reason: collision with root package name */
    public String f74392p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f74393q;

    public JsApiGetInstallState$GetInstallStateTask(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, JSONObject jSONObject) {
        this.f74385f = j0Var;
        this.f74386g = lVar;
        this.f74387h = i16;
        this.f74388i = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("packageNameArray");
        if (jSONArrayOptJSONArray != null) {
            this.f74389m = jSONArrayOptJSONArray.toString();
        }
        this.f74393q = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74388i = parcel.readString();
        this.f74389m = parcel.readString();
        this.f74393q = parcel.readInt() == 1;
        this.f74391o = parcel.readInt() == 1;
        this.f74392p = parcel.readString();
        String string = parcel.readString();
        if (string != null) {
            try {
                this.f74390n = new JSONArray(string);
            } catch (JSONException e16) {
                m2.e("MicroMsg.JsApiGetInstallState", "parseFromParcel: " + e16.getMessage(), null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        r();
        boolean z16 = this.f74393q;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74385f;
        int i16 = this.f74387h;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f74386g;
        if (z16) {
            lVar.a(i16, j0Var.o("fail"));
            return;
        }
        HashMap map = new HashMap();
        JSONArray jSONArray = this.f74390n;
        if (jSONArray != null) {
            map.put("result", jSONArray);
        } else {
            map.put("versionName", this.f74392p);
            map.put("isInstalled", Boolean.valueOf(this.f74391o));
        }
        lVar.a(i16, j0Var.r("ok", map));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() throws JSONException {
        if (x8.K0(this.f74389m)) {
            PackageInfo packageInfoA = zc1.b.a(a3.f181960a, this.f74388i);
            int i16 = packageInfoA == null ? 0 : packageInfoA.versionCode;
            String str = packageInfoA != null ? packageInfoA.versionName : "null";
            m2.j("MicroMsg.JsApiGetInstallState", "doGetInstallState, packageName = " + this.f74388i + ", packageInfo = " + packageInfoA + ", version = " + i16 + ", versionName = " + str, null);
            if (packageInfoA == null) {
                this.f74391o = false;
            } else {
                this.f74392p = str;
                this.f74391o = true;
            }
            this.f74393q = false;
        } else {
            try {
                JSONArray jSONArray = new JSONArray(this.f74389m);
                this.f74390n = new JSONArray();
                for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                    String strOptString = jSONArray.optString(i17);
                    PackageInfo packageInfoA2 = zc1.b.a(a3.f181960a, strOptString);
                    int i18 = packageInfoA2 == null ? 0 : packageInfoA2.versionCode;
                    String str2 = packageInfoA2 == null ? "null" : packageInfoA2.versionName;
                    m2.j("MicroMsg.JsApiGetInstallState", "getInstallState, packageName = " + strOptString + ", packageInfo = " + packageInfoA2 + ", version = " + i18 + ", versionName = " + str2, null);
                    boolean z16 = packageInfoA2 != null;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, strOptString);
                        jSONObject.put("isInstalled", z16);
                        if (z16) {
                            jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE, i18);
                            jSONObject.put("versionName", str2);
                        }
                        this.f74390n.put(jSONObject);
                    } catch (JSONException e16) {
                        m2.j("MicroMsg.JsApiGetInstallState", e16.getMessage(), null);
                    }
                }
                this.f74393q = false;
            } catch (JSONException e17) {
                m2.e("MicroMsg.JsApiGetInstallState", e17.getMessage(), null);
                this.f74393q = true;
            }
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74388i);
        parcel.writeString(this.f74389m);
        parcel.writeInt(this.f74393q ? 1 : 0);
        parcel.writeInt(this.f74391o ? 1 : 0);
        parcel.writeString(this.f74392p);
        JSONArray jSONArray = this.f74390n;
        parcel.writeString(jSONArray != null ? jSONArray.toString() : null);
    }

    public JsApiGetInstallState$GetInstallStateTask(Parcel parcel) {
        q(parcel);
    }
}
