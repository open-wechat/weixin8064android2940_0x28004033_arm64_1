package com.tencent.mm.wallet_core.tenpay.model;

import android.os.Parcel;
import android.os.Parcelable;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class ITenpaySave$RetryPayInfo implements Parcelable {
    public static final Parcelable.Creator<ITenpaySave$RetryPayInfo> CREATOR = new b();

    /* renamed from: d */
    public int f200687d;

    /* renamed from: e */
    public int f200688e;

    /* renamed from: f */
    public String f200689f;

    public ITenpaySave$RetryPayInfo() {
        this.f200687d = -1;
        this.f200688e = -1;
        this.f200689f = "";
    }

    public void a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("retry_pay_info")) == null) {
            return;
        }
        this.f200687d = jSONObjectOptJSONObject.optInt("retry_interval", -1);
        this.f200688e = jSONObjectOptJSONObject.optInt("max_retry_count", -1);
        this.f200689f = jSONObjectOptJSONObject.optString("retry_fail_wording", "");
    }

    public boolean b() {
        return (this.f200687d == -1 || this.f200688e == -1) ? false : true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f200687d);
        parcel.writeInt(this.f200688e);
        parcel.writeString(this.f200689f);
    }

    public ITenpaySave$RetryPayInfo(Parcel parcel) {
        this.f200687d = parcel.readInt();
        this.f200688e = parcel.readInt();
        this.f200689f = parcel.readString();
    }
}
