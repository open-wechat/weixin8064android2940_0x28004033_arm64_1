package com.tencent.mm.plugin.report.service;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
class KVReportDataInfo implements Parcelable {
    public static final Parcelable.Creator<KVReportDataInfo> CREATOR = new y();

    /* renamed from: d */
    public long f148799d;

    /* renamed from: e */
    public long f148800e;

    /* renamed from: f */
    public String f148801f;

    /* renamed from: g */
    public boolean f148802g;

    /* renamed from: h */
    public boolean f148803h;

    /* renamed from: i */
    public boolean f148804i;

    public KVReportDataInfo() {
        this.f148800e = 0L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f148799d);
        parcel.writeLong(this.f148800e);
        parcel.writeString(this.f148801f);
        parcel.writeInt(this.f148802g ? 1 : 0);
        parcel.writeInt(this.f148803h ? 1 : 0);
        parcel.writeInt(this.f148804i ? 1 : 0);
    }

    public KVReportDataInfo(Parcel parcel) {
        this.f148800e = 0L;
        this.f148799d = parcel.readLong();
        this.f148800e = parcel.readLong();
        this.f148801f = parcel.readString();
        this.f148802g = parcel.readInt() == 1;
        this.f148803h = parcel.readInt() == 1;
        this.f148804i = parcel.readInt() == 1;
    }
}
