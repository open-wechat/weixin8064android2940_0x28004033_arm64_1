package com.tencent.mm.plugin.order.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes9.dex */
public class MallOrderDetailObject$HelpCenter implements Parcelable {
    public static final Parcelable.Creator<MallOrderDetailObject$HelpCenter> CREATOR = new ud3.a();

    /* renamed from: d */
    public String f143975d;

    /* renamed from: e */
    public String f143976e;

    /* renamed from: f */
    public boolean f143977f;

    public MallOrderDetailObject$HelpCenter(Parcel parcel) {
        this.f143975d = parcel.readString();
        this.f143976e = parcel.readString();
        this.f143977f = parcel.readByte() != 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f143975d);
        parcel.writeString(this.f143976e);
        parcel.writeByte(this.f143977f ? (byte) 1 : (byte) 0);
    }
}
