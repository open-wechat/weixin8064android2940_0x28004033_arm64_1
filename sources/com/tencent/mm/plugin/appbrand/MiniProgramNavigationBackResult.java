package com.tencent.mm.plugin.appbrand;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class MiniProgramNavigationBackResult implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public transient AppBrandRuntime f70546d;

    /* renamed from: e, reason: collision with root package name */
    public JSONObject f70547e;

    /* renamed from: f, reason: collision with root package name */
    public JSONObject f70548f;

    /* renamed from: g, reason: collision with root package name */
    public static final MiniProgramNavigationBackResult f70545g = new MiniProgramNavigationBackResult();
    public static final Parcelable.Creator<MiniProgramNavigationBackResult> CREATOR = new hc();

    public MiniProgramNavigationBackResult(Parcel parcel, hc hcVar) {
        try {
            String string = parcel.readString();
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            String str = "{}";
            this.f70547e = new JSONObject(string == null ? "{}" : string);
            String string2 = parcel.readString();
            if (string2 != null) {
                str = string2;
            }
            this.f70548f = new JSONObject(str);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.MiniProgramNavigationBackResult", "readFromParcel, ex = %s", e16);
        }
    }

    public static MiniProgramNavigationBackResult a(AppBrandRuntime appBrandRuntime, JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return null;
        }
        MiniProgramNavigationBackResult miniProgramNavigationBackResult = new MiniProgramNavigationBackResult();
        miniProgramNavigationBackResult.f70546d = appBrandRuntime;
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject == null) {
            jSONObject = jSONObject3;
        }
        miniProgramNavigationBackResult.f70547e = jSONObject;
        JSONObject jSONObject4 = new JSONObject();
        if (jSONObject2 == null) {
            jSONObject2 = jSONObject4;
        }
        miniProgramNavigationBackResult.f70548f = jSONObject2;
        return miniProgramNavigationBackResult;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "MiniProgramNavigationBackResult{extraData=" + this.f70547e + ", privateData=" + this.f70548f + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        JSONObject jSONObject = this.f70547e;
        parcel.writeString(jSONObject == null ? null : jSONObject.toString());
        JSONObject jSONObject2 = this.f70548f;
        parcel.writeString(jSONObject2 != null ? jSONObject2.toString() : null);
    }
}
