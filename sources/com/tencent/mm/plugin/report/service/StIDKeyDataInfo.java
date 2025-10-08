package com.tencent.mm.plugin.report.service;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes11.dex */
class StIDKeyDataInfo implements Parcelable {
    public static final Parcelable.Creator<StIDKeyDataInfo> CREATOR = new s0();

    /* renamed from: d */
    public long f148810d;

    /* renamed from: e */
    public long f148811e;

    /* renamed from: f */
    public long f148812f;

    /* renamed from: g */
    public boolean f148813g;

    public StIDKeyDataInfo(Parcel parcel) {
        this.f148810d = parcel.readLong();
        this.f148811e = parcel.readLong();
        this.f148812f = parcel.readLong();
        this.f148813g = parcel.readInt() == 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f148810d);
        parcel.writeLong(this.f148811e);
        parcel.writeLong(this.f148812f);
        parcel.writeInt(this.f148813g ? 1 : 0);
    }
}
