package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes12.dex */
class JsApiOpenLiteApp$OpenLiteAppData implements Parcelable {
    public static final Parcelable.Creator<JsApiOpenLiteApp$OpenLiteAppData> CREATOR = new n();

    /* renamed from: d */
    public final String f76705d;

    /* renamed from: e */
    public final String f76706e;

    /* renamed from: f */
    public final String f76707f;

    /* renamed from: g */
    public final String f76708g;

    /* renamed from: h */
    public final Boolean f76709h;

    /* renamed from: i */
    public final Boolean f76710i;

    /* renamed from: m */
    public final Boolean f76711m;

    public JsApiOpenLiteApp$OpenLiteAppData(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, Boolean bool3) {
        this.f76705d = str;
        this.f76706e = str2;
        this.f76707f = str3;
        this.f76708g = str4;
        this.f76709h = bool;
        this.f76710i = bool2;
        this.f76711m = bool3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76705d);
        parcel.writeString(this.f76706e);
        parcel.writeString(this.f76707f);
        parcel.writeString(this.f76708g);
        parcel.writeByte(this.f76709h.booleanValue() ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76710i.booleanValue() ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f76711m.booleanValue() ? (byte) 1 : (byte) 0);
    }

    public JsApiOpenLiteApp$OpenLiteAppData(Parcel parcel) {
        this.f76705d = parcel.readString();
        this.f76706e = parcel.readString();
        this.f76707f = parcel.readString();
        this.f76708g = parcel.readString();
        this.f76709h = Boolean.valueOf(parcel.readByte() != 0);
        this.f76710i = Boolean.valueOf(parcel.readByte() != 0);
        this.f76711m = Boolean.valueOf(parcel.readByte() != 0);
    }
}
