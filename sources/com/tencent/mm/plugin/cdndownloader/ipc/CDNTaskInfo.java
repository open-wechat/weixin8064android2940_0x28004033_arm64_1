package com.tencent.mm.plugin.cdndownloader.ipc;

import android.os.Parcel;
import android.os.Parcelable;
import sn1.a;

/* loaded from: classes9.dex */
public class CDNTaskInfo implements Parcelable {
    public static final Parcelable.Creator<CDNTaskInfo> CREATOR = new a();

    /* renamed from: d */
    public boolean f90117d;

    /* renamed from: e */
    public String f90118e;

    /* renamed from: f */
    public String f90119f;

    /* renamed from: g */
    public String f90120g;

    /* renamed from: h */
    public String f90121h;

    /* renamed from: i */
    public String f90122i;

    /* renamed from: m */
    public int f90123m;

    /* renamed from: n */
    public int f90124n;

    /* renamed from: o */
    public boolean f90125o;

    /* renamed from: p */
    public boolean f90126p;

    /* renamed from: q */
    public boolean f90127q;

    /* renamed from: r */
    public String f90128r;

    /* renamed from: s */
    public boolean f90129s;

    public CDNTaskInfo(Parcel parcel, a aVar) {
        this.f90117d = parcel.readByte() == 1;
        this.f90118e = parcel.readString();
        this.f90119f = parcel.readString();
        this.f90120g = parcel.readString();
        this.f90121h = parcel.readString();
        this.f90122i = parcel.readString();
        this.f90123m = parcel.readInt();
        this.f90124n = parcel.readInt();
        this.f90125o = parcel.readByte() == 1;
        this.f90127q = parcel.readByte() == 1;
        this.f90128r = parcel.readString();
        this.f90129s = parcel.readByte() == 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return obj == this || (obj != null && (obj instanceof CDNTaskInfo) && ((CDNTaskInfo) obj).f90118e.equals(this.f90118e));
    }

    public int hashCode() {
        return this.f90118e.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeByte(this.f90117d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f90118e);
        parcel.writeString(this.f90119f);
        parcel.writeString(this.f90120g);
        parcel.writeString(this.f90121h);
        parcel.writeString(this.f90122i);
        parcel.writeInt(this.f90123m);
        parcel.writeInt(this.f90124n);
        parcel.writeByte(this.f90125o ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f90127q ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f90128r);
        parcel.writeByte(this.f90129s ? (byte) 1 : (byte) 0);
    }

    public CDNTaskInfo(String str) {
        this.f90118e = str;
    }
}
