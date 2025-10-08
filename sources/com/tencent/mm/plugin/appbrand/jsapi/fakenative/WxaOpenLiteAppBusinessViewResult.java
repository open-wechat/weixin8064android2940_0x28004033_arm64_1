package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
class WxaOpenLiteAppBusinessViewResult extends AppBrandProxyUIProcessTask$ProcessResult {
    public static final Parcelable.Creator<WxaOpenLiteAppBusinessViewResult> CREATOR = new m0();

    /* renamed from: d, reason: collision with root package name */
    public int f76139d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f76140e = "";

    /* renamed from: f, reason: collision with root package name */
    public JSONObject f76141f = null;

    public WxaOpenLiteAppBusinessViewResult() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult
    public void readParcel(Parcel parcel) {
        JSONObject jSONObject;
        this.f76139d = parcel.readInt();
        this.f76140e = parcel.readString();
        String string = parcel.readString();
        if (string != null) {
            try {
                jSONObject = string.isEmpty() ? new JSONObject() : new JSONObject(string);
            } catch (JSONException e16) {
                m2.e("WxaOpenLiteAppBusinessViewResult", "readParcel: ", e16);
                return;
            }
        }
        this.f76141f = jSONObject;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f76139d);
        parcel.writeString(this.f76140e);
        JSONObject jSONObject = this.f76141f;
        parcel.writeString(jSONObject == null ? null : jSONObject.toString());
    }

    public WxaOpenLiteAppBusinessViewResult(Parcel parcel) {
        readParcel(parcel);
    }
}
