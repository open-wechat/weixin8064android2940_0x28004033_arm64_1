package com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
class JsApiTriggerBackgroundFetch$TriggerBackgroundFetchParcel implements Parcelable {
    public static final Parcelable.Creator<JsApiTriggerBackgroundFetch$TriggerBackgroundFetchParcel> CREATOR = new i();

    /* renamed from: d */
    public final String f75373d;

    /* renamed from: e */
    public final String f75374e;

    public JsApiTriggerBackgroundFetch$TriggerBackgroundFetchParcel(String str, String str2) {
        this.f75373d = str;
        this.f75374e = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f75373d);
        parcel.writeString(this.f75374e);
    }

    public JsApiTriggerBackgroundFetch$TriggerBackgroundFetchParcel(Parcel parcel) {
        this.f75373d = parcel.readString();
        this.f75374e = parcel.readString();
    }
}
