package com.tencent.mm.media.model;

import android.os.Parcel;
import android.os.Parcelable;
import nm0.a;

/* loaded from: classes8.dex */
public class AppBrandMediaSource implements Parcelable {
    public static final Parcelable.Creator<AppBrandMediaSource> CREATOR = new a();

    /* renamed from: d */
    public String f64924d;

    /* renamed from: e */
    public String f64925e;

    /* renamed from: f */
    public String f64926f;

    /* renamed from: g */
    public String f64927g;

    public AppBrandMediaSource() {
        this.f64924d = "";
        this.f64925e = "";
        this.f64926f = "";
        this.f64927g = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f64924d);
        parcel.writeString(this.f64925e);
        parcel.writeString(this.f64926f);
        parcel.writeString(this.f64927g);
    }

    public AppBrandMediaSource(Parcel parcel) {
        this.f64924d = "";
        this.f64925e = "";
        this.f64926f = "";
        this.f64927g = "";
        this.f64924d = parcel.readString();
        this.f64925e = parcel.readString();
        this.f64926f = parcel.readString();
        this.f64927g = parcel.readString();
    }
}
