package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import h21.p0;

/* loaded from: classes8.dex */
public class AppBrandSysConfigWC extends AppBrandSysConfigLU {
    public static final Parcelable.Creator<AppBrandSysConfigWC> CREATOR = new p0();

    /* renamed from: l1, reason: collision with root package name */
    public boolean f72910l1;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f72911p1;

    /* renamed from: q1, reason: collision with root package name */
    public int f72912q1;

    /* renamed from: r1, reason: collision with root package name */
    public byte[] f72913r1;

    /* renamed from: s1, reason: collision with root package name */
    public int f72914s1;

    /* renamed from: t1, reason: collision with root package name */
    public int f72915t1;

    /* renamed from: u1, reason: collision with root package name */
    public int f72916u1;

    /* renamed from: v1, reason: collision with root package name */
    public int f72917v1;

    /* renamed from: w1, reason: collision with root package name */
    public int f72918w1;

    /* renamed from: x1, reason: collision with root package name */
    public int f72919x1;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f72920y0;

    /* renamed from: y1, reason: collision with root package name */
    public String f72921y1;

    /* renamed from: z1, reason: collision with root package name */
    public String f72922z1;

    public AppBrandSysConfigWC() {
    }

    @Override // com.tencent.luggage.sdk.config.AppBrandSysConfigLU, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeByte(this.f72920y0 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f72910l1 ? 1 : 0);
        parcel.writeInt(this.f72912q1);
        parcel.writeInt(this.f72911p1 ? 1 : 0);
        parcel.writeByteArray(this.f72913r1);
        parcel.writeInt(this.f72914s1);
        parcel.writeInt(this.f72915t1);
        parcel.writeInt(this.f72916u1);
        parcel.writeInt(this.f72917v1);
        parcel.writeInt(this.f72918w1);
        parcel.writeInt(this.f72919x1);
        parcel.writeString(this.f72921y1);
        parcel.writeString(this.f72922z1);
    }

    public AppBrandSysConfigWC(Parcel parcel) {
        super(parcel);
        this.f72920y0 = parcel.readByte() != 0;
        this.f72910l1 = parcel.readInt() == 1;
        this.f72912q1 = parcel.readInt();
        this.f72911p1 = parcel.readInt() == 1;
        this.f72913r1 = parcel.createByteArray();
        this.f72914s1 = parcel.readInt();
        this.f72915t1 = parcel.readInt();
        this.f72916u1 = parcel.readInt();
        this.f72917v1 = parcel.readInt();
        this.f72918w1 = parcel.readInt();
        this.f72919x1 = parcel.readInt();
        this.f72921y1 = parcel.readString();
        this.f72922z1 = parcel.readString();
    }
}
