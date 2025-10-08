package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import android.content.pm.PackageInfo;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.MainProcessTask;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
class JsApiGetInstallStateForNative$GetInstallStateTask extends MainProcessTask {
    public static final Parcelable.Creator<JsApiGetInstallStateForNative$GetInstallStateTask> CREATOR = new h0();

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.j0 f74394f;

    /* renamed from: g, reason: collision with root package name */
    public final t8 f74395g;

    /* renamed from: h, reason: collision with root package name */
    public final int f74396h;

    /* renamed from: i, reason: collision with root package name */
    public String f74397i;

    /* renamed from: m, reason: collision with root package name */
    public String f74398m;

    /* renamed from: n, reason: collision with root package name */
    public JSONArray f74399n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f74400o;

    /* renamed from: p, reason: collision with root package name */
    public String f74401p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f74402q;

    public JsApiGetInstallStateForNative$GetInstallStateTask(com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var, t8 t8Var, int i16, JSONObject jSONObject) {
        this.f74394f = j0Var;
        this.f74395g = t8Var;
        this.f74396h = i16;
        this.f74397i = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("packageNameArray");
        if (jSONArrayOptJSONArray != null) {
            this.f74398m = jSONArrayOptJSONArray.toString();
        }
        this.f74402q = true;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void q(Parcel parcel) {
        this.f74397i = parcel.readString();
        this.f74398m = parcel.readString();
        this.f74402q = parcel.readInt() == 1;
        this.f74400o = parcel.readInt() == 1;
        this.f74401p = parcel.readString();
        String string = parcel.readString();
        if (string != null) {
            try {
                this.f74399n = new JSONArray(string);
            } catch (JSONException e16) {
                m2.e("MicroMsg.JsApiGetInstallStateForNative", "parseFromParcel: " + e16.getMessage(), null);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void v() {
        r();
        boolean z16 = this.f74402q;
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = this.f74394f;
        int i16 = this.f74396h;
        t8 t8Var = this.f74395g;
        if (z16) {
            t8Var.a(i16, j0Var.o("fail"));
            return;
        }
        HashMap map = new HashMap();
        JSONArray jSONArray = this.f74399n;
        if (jSONArray != null) {
            map.put("result", jSONArray);
        } else {
            map.put("versionName", this.f74401p);
            map.put("isInstalled", Boolean.valueOf(this.f74400o));
        }
        t8Var.a(i16, j0Var.r("ok", map));
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask
    public void w() throws JSONException {
        if (x8.K0(this.f74398m)) {
            PackageInfo packageInfoA = zc1.b.a(a3.f181960a, this.f74397i);
            int i16 = packageInfoA == null ? 0 : packageInfoA.versionCode;
            String str = packageInfoA != null ? packageInfoA.versionName : "null";
            m2.j("MicroMsg.JsApiGetInstallStateForNative", "doGetInstallState, packageName = " + this.f74397i + ", packageInfo = " + packageInfoA + ", version = " + i16 + ", versionName = " + str, null);
            if (packageInfoA == null) {
                this.f74400o = false;
            } else {
                this.f74401p = str;
                this.f74400o = true;
            }
            this.f74402q = false;
        } else {
            try {
                JSONArray jSONArray = new JSONArray(this.f74398m);
                this.f74399n = new JSONArray();
                for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                    String strOptString = jSONArray.optString(i17);
                    PackageInfo packageInfoA2 = zc1.b.a(a3.f181960a, strOptString);
                    int i18 = packageInfoA2 == null ? 0 : packageInfoA2.versionCode;
                    String str2 = packageInfoA2 == null ? "null" : packageInfoA2.versionName;
                    m2.j("MicroMsg.JsApiGetInstallStateForNative", "getInstallState, packageName = " + strOptString + ", packageInfo = " + packageInfoA2 + ", version = " + i18 + ", versionName = " + str2, null);
                    boolean z16 = packageInfoA2 != null;
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, strOptString);
                        jSONObject.put("isInstalled", z16);
                        if (z16) {
                            jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE, i18);
                            jSONObject.put("versionName", str2);
                        }
                        this.f74399n.put(jSONObject);
                    } catch (JSONException e16) {
                        m2.j("MicroMsg.JsApiGetInstallStateForNative", e16.getMessage(), null);
                    }
                }
                this.f74402q = false;
            } catch (JSONException e17) {
                m2.e("MicroMsg.JsApiGetInstallStateForNative", e17.getMessage(), null);
                this.f74402q = true;
            }
        }
        c();
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.MainProcessTask, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74397i);
        parcel.writeString(this.f74398m);
        parcel.writeInt(this.f74402q ? 1 : 0);
        parcel.writeInt(this.f74400o ? 1 : 0);
        parcel.writeString(this.f74401p);
        JSONArray jSONArray = this.f74399n;
        parcel.writeString(jSONArray != null ? jSONArray.toString() : null);
    }

    public JsApiGetInstallStateForNative$GetInstallStateTask(Parcel parcel) {
        q(parcel);
    }
}
