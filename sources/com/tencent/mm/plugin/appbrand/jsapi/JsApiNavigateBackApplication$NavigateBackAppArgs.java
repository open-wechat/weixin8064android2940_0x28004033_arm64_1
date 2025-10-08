package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class JsApiNavigateBackApplication$NavigateBackAppArgs implements Parcelable {
    public static final Parcelable.Creator<JsApiNavigateBackApplication$NavigateBackAppArgs> CREATOR = new b8();

    /* renamed from: d */
    public final String f74150d;

    /* renamed from: e */
    public final String f74151e;

    /* renamed from: f */
    public final String f74152f;

    /* renamed from: g */
    public final int f74153g;

    public JsApiNavigateBackApplication$NavigateBackAppArgs(String str, String str2, String str3, int i16) {
        this.f74150d = str;
        this.f74151e = str2;
        this.f74152f = str3;
        this.f74153g = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f74150d);
        parcel.writeString(this.f74151e);
        parcel.writeString(this.f74152f);
        parcel.writeInt(this.f74153g);
    }

    public JsApiNavigateBackApplication$NavigateBackAppArgs(Parcel parcel) {
        this.f74150d = parcel.readString();
        this.f74151e = parcel.readString();
        this.f74152f = parcel.readString();
        this.f74153g = parcel.readInt();
    }
}
