package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
final class JsApiNavigateToDevMiniProgram$DevPkgInfo implements Parcelable {
    public static final Parcelable.Creator<JsApiNavigateToDevMiniProgram$DevPkgInfo> CREATOR = new p();

    /* renamed from: d */
    public String f77329d;

    /* renamed from: e */
    public String f77330e;

    /* renamed from: f */
    public String f77331f;

    /* renamed from: g */
    public String f77332g;

    public JsApiNavigateToDevMiniProgram$DevPkgInfo(Parcel parcel) {
        this.f77329d = parcel.readString();
        this.f77330e = parcel.readString();
        this.f77331f = parcel.readString();
        this.f77332g = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "DevPkgInfo{appId='" + this.f77329d + "', downloadURL='" + this.f77330e + "', checkSumMd5='" + this.f77331f + "', extoptions='" + this.f77332g + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f77329d);
        parcel.writeString(this.f77330e);
        parcel.writeString(this.f77331f);
        parcel.writeString(this.f77332g);
    }
}
