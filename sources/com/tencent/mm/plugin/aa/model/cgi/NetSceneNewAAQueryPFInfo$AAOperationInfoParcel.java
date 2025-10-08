package com.tencent.mm.plugin.aa.model.cgi;

import android.os.Parcel;
import android.os.Parcelable;
import jz0.m;

/* loaded from: classes7.dex */
public class NetSceneNewAAQueryPFInfo$AAOperationInfoParcel implements Parcelable {
    public static final Parcelable.Creator<NetSceneNewAAQueryPFInfo$AAOperationInfoParcel> CREATOR = new m();

    /* renamed from: d */
    public int f68228d;

    /* renamed from: e */
    public int f68229e;

    /* renamed from: f */
    public int f68230f;

    /* renamed from: g */
    public long f68231g;

    /* renamed from: h */
    public long f68232h;

    /* renamed from: i */
    public String f68233i;

    /* renamed from: m */
    public String f68234m;

    public NetSceneNewAAQueryPFInfo$AAOperationInfoParcel(Parcel parcel) {
        this.f68228d = parcel.readInt();
        this.f68229e = parcel.readInt();
        this.f68230f = parcel.readInt();
        this.f68231g = parcel.readLong();
        this.f68232h = parcel.readLong();
        this.f68233i = parcel.readString();
        this.f68234m = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "AAOperationInfoParcel{max_payer_num=" + this.f68228d + ", max_receiver_num=" + this.f68229e + ", max_total_num=" + this.f68230f + ", max_total_amount=" + this.f68231g + ", max_per_amount=" + this.f68232h + ", notice='" + this.f68233i + "', notice_url='" + this.f68234m + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f68228d);
        parcel.writeInt(this.f68229e);
        parcel.writeInt(this.f68230f);
        parcel.writeLong(this.f68231g);
        parcel.writeLong(this.f68232h);
        parcel.writeString(this.f68233i);
        parcel.writeString(this.f68234m);
    }
}
