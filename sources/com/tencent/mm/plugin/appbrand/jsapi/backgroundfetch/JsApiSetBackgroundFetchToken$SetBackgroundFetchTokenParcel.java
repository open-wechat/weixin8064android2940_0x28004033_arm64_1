package com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
class JsApiSetBackgroundFetchToken$SetBackgroundFetchTokenParcel implements Parcelable {
    public static final Parcelable.Creator<JsApiSetBackgroundFetchToken$SetBackgroundFetchTokenParcel> CREATOR = new e();

    /* renamed from: d */
    public final String f75371d;

    /* renamed from: e */
    public final String f75372e;

    public JsApiSetBackgroundFetchToken$SetBackgroundFetchTokenParcel(String str, String str2) {
        this.f75371d = str;
        this.f75372e = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f75371d);
        parcel.writeString(this.f75372e);
    }

    public JsApiSetBackgroundFetchToken$SetBackgroundFetchTokenParcel(Parcel parcel) {
        this.f75371d = parcel.readString();
        this.f75372e = parcel.readString();
    }
}
