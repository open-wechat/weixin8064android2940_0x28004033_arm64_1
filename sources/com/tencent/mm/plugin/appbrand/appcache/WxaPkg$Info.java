package com.tencent.mm.plugin.appbrand.appcache;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes6.dex */
public class WxaPkg$Info implements Parcelable {
    public static final Parcelable.Creator<WxaPkg$Info> CREATOR = new g8();

    /* renamed from: d */
    public final String f71028d;

    /* renamed from: e */
    public final String f71029e;

    /* renamed from: f */
    public final int f71030f;

    /* renamed from: g */
    public final int f71031g;

    public WxaPkg$Info(String str, String str2, int i16, int i17) {
        this.f71028d = str;
        this.f71029e = str2;
        this.f71030f = i16;
        this.f71031g = i17;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f71028d);
        parcel.writeString(this.f71029e);
        parcel.writeInt(this.f71030f);
        parcel.writeInt(this.f71031g);
    }

    public WxaPkg$Info(Parcel parcel) {
        this.f71028d = parcel.readString();
        this.f71029e = parcel.readString();
        this.f71030f = parcel.readInt();
        this.f71031g = parcel.readInt();
    }
}
