package com.tencent.mm.plugin.recordvideo.jumper;

import android.os.Parcel;
import android.os.Parcelable;
import gi3.j;

/* loaded from: classes10.dex */
public class VideoCaptureReportInfo implements Parcelable {
    public static final Parcelable.Creator<VideoCaptureReportInfo> CREATOR = new j();

    /* renamed from: d */
    public int f146476d;

    /* renamed from: e */
    public final int f146477e;

    /* renamed from: f */
    public final long f146478f;

    /* renamed from: g */
    public int f146479g;

    /* renamed from: h */
    public long f146480h;

    /* renamed from: i */
    public int f146481i;

    /* renamed from: m */
    public String f146482m;

    /* renamed from: n */
    public String f146483n;

    /* renamed from: o */
    public String f146484o;

    /* renamed from: p */
    public int f146485p;

    /* renamed from: q */
    public String f146486q;

    /* renamed from: r */
    public int f146487r;

    public VideoCaptureReportInfo() {
        this.f146476d = -1;
        this.f146477e = -1;
        this.f146478f = -1L;
        this.f146479g = 0;
        this.f146480h = 0L;
        this.f146481i = 0;
        this.f146482m = "";
        this.f146483n = "";
        this.f146484o = "";
        this.f146485p = 0;
        this.f146486q = "";
        this.f146487r = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f146476d);
        parcel.writeInt(this.f146477e);
        parcel.writeLong(this.f146478f);
        parcel.writeInt(this.f146479g);
        parcel.writeLong(this.f146480h);
        parcel.writeInt(this.f146481i);
        parcel.writeString(this.f146482m);
        parcel.writeString(this.f146483n);
        parcel.writeString(this.f146484o);
        parcel.writeInt(this.f146485p);
        parcel.writeString(this.f146486q);
        parcel.writeInt(this.f146487r);
    }

    public VideoCaptureReportInfo(Parcel parcel) {
        this.f146476d = -1;
        this.f146477e = -1;
        this.f146478f = -1L;
        this.f146479g = 0;
        this.f146480h = 0L;
        this.f146481i = 0;
        this.f146482m = "";
        this.f146483n = "";
        this.f146484o = "";
        this.f146485p = 0;
        this.f146486q = "";
        this.f146487r = 0;
        this.f146476d = parcel.readInt();
        this.f146477e = parcel.readInt();
        this.f146478f = parcel.readLong();
        this.f146479g = parcel.readInt();
        this.f146480h = parcel.readLong();
        this.f146481i = parcel.readInt();
        this.f146482m = parcel.readString();
        this.f146483n = parcel.readString();
        this.f146484o = parcel.readString();
        this.f146485p = parcel.readInt();
        this.f146486q = parcel.readString();
        this.f146487r = parcel.readInt();
    }
}
