package com.tencent.mm.pluginsdk.model.lbs;

import android.os.Parcel;
import android.os.Parcelable;
import lp4.a;

/* loaded from: classes13.dex */
public class Location implements Parcelable {
    public static final Parcelable.Creator<Location> CREATOR = new a();

    /* renamed from: d */
    public float f179068d;

    /* renamed from: e */
    public float f179069e;

    /* renamed from: f */
    public int f179070f;

    /* renamed from: g */
    public int f179071g;

    /* renamed from: h */
    public String f179072h;

    /* renamed from: i */
    public String f179073i;

    public Location(float f16, float f17, int i16, int i17, String str, String str2) {
        this.f179068d = f16;
        this.f179069e = f17;
        this.f179070f = i16;
        this.f179071g = i17;
        this.f179072h = str;
        this.f179073i = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeFloat(this.f179068d);
        parcel.writeFloat(this.f179069e);
        parcel.writeInt(this.f179070f);
        parcel.writeInt(this.f179071g);
        parcel.writeString(this.f179072h);
        parcel.writeString(this.f179073i);
    }
}
