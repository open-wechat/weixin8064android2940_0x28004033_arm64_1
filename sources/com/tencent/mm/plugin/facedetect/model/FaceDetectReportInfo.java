package com.tencent.mm.plugin.facedetect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes13.dex */
class FaceDetectReportInfo implements Parcelable {
    public static final Parcelable.Creator<FaceDetectReportInfo> CREATOR = new c0();
    public final HashMap A;
    public final HashMap B;

    /* renamed from: d, reason: collision with root package name */
    public long f94415d;

    /* renamed from: e, reason: collision with root package name */
    public int f94416e;

    /* renamed from: f, reason: collision with root package name */
    public int f94417f;

    /* renamed from: g, reason: collision with root package name */
    public int f94418g;

    /* renamed from: h, reason: collision with root package name */
    public int f94419h;

    /* renamed from: i, reason: collision with root package name */
    public int f94420i;

    /* renamed from: m, reason: collision with root package name */
    public int f94421m;

    /* renamed from: n, reason: collision with root package name */
    public int f94422n;

    /* renamed from: o, reason: collision with root package name */
    public int f94423o;

    /* renamed from: p, reason: collision with root package name */
    public int f94424p;

    /* renamed from: q, reason: collision with root package name */
    public int f94425q;

    /* renamed from: r, reason: collision with root package name */
    public int f94426r;

    /* renamed from: s, reason: collision with root package name */
    public int f94427s;

    /* renamed from: t, reason: collision with root package name */
    public int f94428t;

    /* renamed from: u, reason: collision with root package name */
    public int f94429u;

    /* renamed from: v, reason: collision with root package name */
    public int f94430v;

    /* renamed from: w, reason: collision with root package name */
    public int f94431w;

    /* renamed from: x, reason: collision with root package name */
    public int f94432x;

    /* renamed from: y, reason: collision with root package name */
    public int f94433y;

    /* renamed from: z, reason: collision with root package name */
    public int f94434z;

    public FaceDetectReportInfo() {
        this.f94415d = 0L;
        this.f94416e = 0;
        this.f94417f = 0;
        this.f94418g = 0;
        this.f94419h = 0;
        this.f94420i = 0;
        this.f94421m = 0;
        this.f94422n = 0;
        this.f94423o = 0;
        this.f94424p = 0;
        this.f94425q = 0;
        this.f94426r = 0;
        this.f94427s = 0;
        this.f94428t = 0;
        this.f94429u = 0;
        this.f94430v = 0;
        this.f94431w = 0;
        this.f94432x = 0;
        this.f94433y = 0;
        this.f94434z = 0;
        this.A = new HashMap();
        this.B = new HashMap();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "detectOk: " + this.f94417f + ", motionOk: " + this.f94418g + ", noFace: " + this.f94419h + ", systemErr: " + this.f94416e + ", noLiveFace: " + this.f94420i + ", tooDark: " + this.f94421m + ", tooLight: " + this.f94422n + ", backLight: " + this.f94423o + ", tooSmall: " + this.f94424p + ", tooBig: " + this.f94425q + ", tooActive: " + this.f94426r + ", poseNotValid: " + this.f94427s + ", timeOut: " + this.f94428t + ", totalFrame: " + this.f94431w + ", verifyTime: " + this.f94432x + ", processTimePerFrame: " + this.f94434z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeLong(this.f94415d);
        parcel.writeInt(this.f94416e);
        parcel.writeInt(this.f94417f);
        parcel.writeInt(this.f94418g);
        parcel.writeInt(this.f94419h);
        parcel.writeInt(this.f94420i);
        parcel.writeInt(this.f94421m);
        parcel.writeInt(this.f94422n);
        parcel.writeInt(this.f94423o);
        parcel.writeInt(this.f94424p);
        parcel.writeInt(this.f94425q);
        parcel.writeInt(this.f94426r);
        parcel.writeInt(this.f94427s);
        parcel.writeInt(this.f94428t);
        parcel.writeInt(this.f94429u);
        parcel.writeInt(this.f94430v);
        parcel.writeInt(this.f94431w);
        parcel.writeInt(this.f94432x);
        parcel.writeInt(this.f94433y);
        parcel.writeInt(this.f94434z);
        parcel.writeMap(this.A);
        parcel.writeMap(this.B);
    }

    public FaceDetectReportInfo(Parcel parcel) {
        this.f94415d = 0L;
        this.f94416e = 0;
        this.f94417f = 0;
        this.f94418g = 0;
        this.f94419h = 0;
        this.f94420i = 0;
        this.f94421m = 0;
        this.f94422n = 0;
        this.f94423o = 0;
        this.f94424p = 0;
        this.f94425q = 0;
        this.f94426r = 0;
        this.f94427s = 0;
        this.f94428t = 0;
        this.f94429u = 0;
        this.f94430v = 0;
        this.f94431w = 0;
        this.f94432x = 0;
        this.f94433y = 0;
        this.f94434z = 0;
        this.A = new HashMap();
        this.B = new HashMap();
        this.f94415d = parcel.readLong();
        this.f94416e = parcel.readInt();
        this.f94417f = parcel.readInt();
        this.f94418g = parcel.readInt();
        this.f94419h = parcel.readInt();
        this.f94420i = parcel.readInt();
        this.f94421m = parcel.readInt();
        this.f94422n = parcel.readInt();
        this.f94423o = parcel.readInt();
        this.f94424p = parcel.readInt();
        this.f94425q = parcel.readInt();
        this.f94426r = parcel.readInt();
        this.f94427s = parcel.readInt();
        this.f94428t = parcel.readInt();
        this.f94429u = parcel.readInt();
        this.f94430v = parcel.readInt();
        this.f94431w = parcel.readInt();
        this.f94432x = parcel.readInt();
        this.f94433y = parcel.readInt();
        this.f94434z = parcel.readInt();
        try {
            this.A = parcel.readHashMap(HashMap.class.getClassLoader());
            this.B = parcel.readHashMap(HashMap.class.getClassLoader());
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceDetectReportInfo", e16, "", new Object[0]);
        }
    }
}
