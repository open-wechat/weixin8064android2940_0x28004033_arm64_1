package com.tencent.mm.plugin.mmsight;

import android.os.Parcel;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import gb0.z0;
import hb0.m0;
import mu0.r;
import s63.f;

/* loaded from: classes10.dex */
public class SightParams implements Parcelable {
    public static final Parcelable.Creator<SightParams> CREATOR = new f();

    /* renamed from: d, reason: collision with root package name */
    public int f140014d;

    /* renamed from: e, reason: collision with root package name */
    public int f140015e;

    /* renamed from: f, reason: collision with root package name */
    public VideoTransPara f140016f;

    /* renamed from: g, reason: collision with root package name */
    public String f140017g;

    /* renamed from: h, reason: collision with root package name */
    public String f140018h;

    /* renamed from: i, reason: collision with root package name */
    public String f140019i;

    /* renamed from: m, reason: collision with root package name */
    public String f140020m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f140021n;

    /* renamed from: o, reason: collision with root package name */
    public final int f140022o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f140023p;

    /* renamed from: q, reason: collision with root package name */
    public String f140024q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f140025r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f140026s;

    /* renamed from: t, reason: collision with root package name */
    public final int f140027t;

    public SightParams(int i16, int i17) {
        this.f140014d = 0;
        this.f140015e = 2;
        this.f140017g = "";
        this.f140018h = "";
        this.f140019i = "";
        this.f140020m = "";
        this.f140021n = true;
        this.f140022o = -1;
        this.f140023p = true;
        this.f140024q = "";
        this.f140025r = true;
        this.f140026s = false;
        this.f140027t = 0;
        if (i16 == 1) {
            ((z0) ((m0) n0.c(m0.class))).getClass();
            this.f140016f = r.Ka().Ia();
        } else if (i16 == 2 || i16 == 3 || i16 == 4 || i16 != 7) {
            ((z0) ((m0) n0.c(m0.class))).getClass();
            this.f140016f = r.Ka().Ta();
        } else {
            this.f140016f = ((z0) ((m0) n0.c(m0.class))).ga();
        }
        this.f140022o = i16;
        this.f140014d = i17;
    }

    public SightParams a(String str, String str2, String str3, String str4) {
        this.f140019i = str;
        this.f140017g = str2;
        this.f140018h = str3;
        this.f140020m = str4;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f140014d);
        parcel.writeParcelable(this.f140016f, i16);
        parcel.writeString(this.f140017g);
        parcel.writeString(this.f140018h);
        parcel.writeString(this.f140019i);
        parcel.writeString(this.f140020m);
        parcel.writeInt(this.f140027t);
        parcel.writeInt(this.f140015e);
        parcel.writeInt(this.f140021n ? 1 : 0);
        parcel.writeInt(this.f140022o);
        parcel.writeByte(this.f140023p ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f140024q);
        parcel.writeByte(this.f140025r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f140026s ? (byte) 1 : (byte) 0);
    }

    public SightParams(Parcel parcel) {
        this.f140014d = 0;
        this.f140015e = 2;
        this.f140017g = "";
        this.f140018h = "";
        this.f140019i = "";
        this.f140020m = "";
        this.f140021n = true;
        this.f140022o = -1;
        this.f140023p = true;
        this.f140024q = "";
        this.f140025r = true;
        this.f140026s = false;
        this.f140027t = 0;
        this.f140014d = parcel.readInt();
        this.f140016f = (VideoTransPara) parcel.readParcelable(VideoTransPara.class.getClassLoader());
        this.f140017g = parcel.readString();
        this.f140018h = parcel.readString();
        this.f140019i = parcel.readString();
        this.f140020m = parcel.readString();
        this.f140027t = parcel.readInt();
        this.f140015e = parcel.readInt();
        this.f140021n = parcel.readInt() > 0;
        this.f140022o = parcel.readInt();
        this.f140023p = parcel.readByte() != 0;
        this.f140024q = parcel.readString();
        this.f140025r = parcel.readByte() != 0;
        this.f140026s = parcel.readByte() != 0;
    }
}
