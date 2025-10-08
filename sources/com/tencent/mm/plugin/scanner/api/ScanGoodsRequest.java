package com.tencent.mm.plugin.scanner.api;

import android.os.Parcel;
import android.os.Parcelable;
import xm3.m;

/* loaded from: classes4.dex */
public class ScanGoodsRequest extends BaseScanRequest {
    public static final Parcelable.Creator<ScanGoodsRequest> CREATOR = new m();

    /* renamed from: m, reason: collision with root package name */
    public int f149329m;

    /* renamed from: n, reason: collision with root package name */
    public int f149330n;

    /* renamed from: o, reason: collision with root package name */
    public int f149331o;

    /* renamed from: p, reason: collision with root package name */
    public String f149332p;

    /* renamed from: q, reason: collision with root package name */
    public String f149333q;

    /* renamed from: r, reason: collision with root package name */
    public String f149334r;

    /* renamed from: s, reason: collision with root package name */
    public String f149335s;

    /* renamed from: t, reason: collision with root package name */
    public int f149336t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f149337u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f149338v;

    /* renamed from: w, reason: collision with root package name */
    public String f149339w;

    public ScanGoodsRequest() {
        this.f149336t = 0;
        this.f149323d = true;
        this.f149324e = true;
        this.f149325f = true;
        this.f149326g = true;
        this.f149327h = true;
        this.f149337u = true;
        this.f149338v = false;
        this.f149331o = 0;
    }

    @Override // com.tencent.mm.plugin.scanner.api.BaseScanRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.scanner.api.BaseScanRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeInt(this.f149329m);
        parcel.writeInt(this.f149330n);
        parcel.writeInt(this.f149331o);
        parcel.writeString(this.f149332p);
        parcel.writeString(this.f149333q);
        parcel.writeString(this.f149334r);
        parcel.writeString(this.f149335s);
        parcel.writeInt(this.f149336t);
        parcel.writeByte(this.f149337u ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f149338v ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f149339w);
    }

    public ScanGoodsRequest(Parcel parcel) {
        super(parcel);
        this.f149336t = 0;
        this.f149337u = true;
        this.f149338v = false;
        this.f149329m = parcel.readInt();
        this.f149330n = parcel.readInt();
        this.f149331o = parcel.readInt();
        this.f149332p = parcel.readString();
        this.f149333q = parcel.readString();
        this.f149334r = parcel.readString();
        this.f149335s = parcel.readString();
        this.f149336t = parcel.readInt();
        this.f149337u = parcel.readByte() != 0;
        this.f149338v = parcel.readByte() != 0;
        this.f149339w = parcel.readString();
    }
}
