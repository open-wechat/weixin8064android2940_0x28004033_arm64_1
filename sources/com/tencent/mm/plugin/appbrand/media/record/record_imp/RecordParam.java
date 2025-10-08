package com.tencent.mm.plugin.appbrand.media.record.record_imp;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.media.record.e;
import com.tencent.mm.plugin.appbrand.media.record.l;
import z91.d;

/* loaded from: classes12.dex */
public class RecordParam implements Parcelable {
    public static final Parcelable.Creator<RecordParam> CREATOR = new d();

    /* renamed from: d */
    public int f80891d;

    /* renamed from: e */
    public int f80892e;

    /* renamed from: f */
    public int f80893f;

    /* renamed from: g */
    public int f80894g;

    /* renamed from: h */
    public String f80895h;

    /* renamed from: i */
    public String f80896i;

    /* renamed from: m */
    public int f80897m;

    /* renamed from: n */
    public double f80898n;

    /* renamed from: o */
    public String f80899o;

    /* renamed from: p */
    public String f80900p;

    /* renamed from: q */
    public e f80901q;

    /* renamed from: r */
    public l f80902r;

    public RecordParam() {
        this.f80891d = 0;
        this.f80892e = 0;
        this.f80893f = 0;
        this.f80894g = 0;
        this.f80897m = 0;
        this.f80898n = 0.0d;
        this.f80899o = "";
        this.f80900p = "";
        this.f80901q = e.MIC;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f80891d);
        parcel.writeInt(this.f80892e);
        parcel.writeInt(this.f80893f);
        parcel.writeInt(this.f80894g);
        parcel.writeString(this.f80895h);
        parcel.writeString(this.f80896i);
        parcel.writeInt(this.f80897m);
        parcel.writeDouble(this.f80898n);
        parcel.writeString(this.f80899o);
        parcel.writeString(this.f80900p);
        parcel.writeInt(this.f80901q.ordinal());
    }

    public RecordParam(Parcel parcel) {
        this.f80891d = 0;
        this.f80892e = 0;
        this.f80893f = 0;
        this.f80894g = 0;
        this.f80897m = 0;
        this.f80898n = 0.0d;
        this.f80899o = "";
        this.f80900p = "";
        this.f80901q = e.MIC;
        this.f80891d = parcel.readInt();
        this.f80892e = parcel.readInt();
        this.f80893f = parcel.readInt();
        this.f80894g = parcel.readInt();
        this.f80895h = parcel.readString();
        this.f80896i = parcel.readString();
        this.f80897m = parcel.readInt();
        this.f80898n = parcel.readDouble();
        this.f80899o = parcel.readString();
        this.f80900p = parcel.readString();
        this.f80901q = e.values()[parcel.readInt()];
    }
}
