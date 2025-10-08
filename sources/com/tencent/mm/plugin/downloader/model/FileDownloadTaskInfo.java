package com.tencent.mm.plugin.downloader.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class FileDownloadTaskInfo implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public long f91600d = -1;

    /* renamed from: e, reason: collision with root package name */
    public String f91601e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f91602f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f91603g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f91604h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f91605i = "";

    /* renamed from: m, reason: collision with root package name */
    public long f91606m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f91607n = 0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f91608o = false;

    /* renamed from: p, reason: collision with root package name */
    public int f91609p = 2;

    /* renamed from: q, reason: collision with root package name */
    public boolean f91610q = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f91611r = false;

    /* renamed from: s, reason: collision with root package name */
    public String f91612s = "";

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f91600d);
        parcel.writeString(this.f91601e);
        parcel.writeInt(this.f91602f);
        parcel.writeString(this.f91603g);
        parcel.writeString(this.f91604h);
        parcel.writeString(this.f91605i);
        parcel.writeLong(this.f91606m);
        parcel.writeLong(this.f91607n);
        parcel.writeByte(this.f91608o ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f91609p);
        parcel.writeByte(this.f91610q ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f91611r ? (byte) 1 : (byte) 0);
    }
}
