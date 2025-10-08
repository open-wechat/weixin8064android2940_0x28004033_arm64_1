package com.tencent.mm.plugin.appbrand.jsapi.h5_interact;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class SendDataToMiniProgramFromH5Event implements Parcelable {
    public static final Parcelable.Creator<SendDataToMiniProgramFromH5Event> CREATOR = new g();

    /* renamed from: d */
    public String f76494d;

    /* renamed from: e */
    public String f76495e;

    /* renamed from: f */
    public int f76496f;

    public SendDataToMiniProgramFromH5Event(Parcel parcel) {
        this.f76494d = parcel.readString();
        this.f76495e = parcel.readString();
        this.f76496f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f76494d);
        parcel.writeString(this.f76495e);
        parcel.writeInt(this.f76496f);
    }
}
