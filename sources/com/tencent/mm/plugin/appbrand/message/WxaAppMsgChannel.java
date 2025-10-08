package com.tencent.mm.plugin.appbrand.message;

import android.os.Parcel;
import android.os.Parcelable;
import ca1.g1;

/* loaded from: classes6.dex */
public class WxaAppMsgChannel implements Parcelable {
    public static final Parcelable.Creator<WxaAppMsgChannel> CREATOR = new g1();

    /* renamed from: d, reason: collision with root package name */
    public String f81045d;

    /* renamed from: e, reason: collision with root package name */
    public String f81046e;

    /* renamed from: f, reason: collision with root package name */
    public String f81047f;

    /* renamed from: g, reason: collision with root package name */
    public String f81048g;

    /* renamed from: h, reason: collision with root package name */
    public int f81049h;

    /* renamed from: i, reason: collision with root package name */
    public String f81050i;

    /* renamed from: m, reason: collision with root package name */
    public long f81051m;

    public WxaAppMsgChannel(Parcel parcel) {
        this.f81045d = parcel.readString();
        this.f81046e = parcel.readString();
        this.f81047f = parcel.readString();
        this.f81048g = parcel.readString();
        this.f81049h = parcel.readInt();
        this.f81050i = parcel.readString();
        this.f81051m = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f81045d);
        parcel.writeString(this.f81046e);
        parcel.writeString(this.f81047f);
        parcel.writeString(this.f81048g);
        parcel.writeInt(this.f81049h);
        parcel.writeString(this.f81050i);
        parcel.writeLong(this.f81051m);
    }
}
