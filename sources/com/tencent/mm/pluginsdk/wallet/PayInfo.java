package com.tencent.mm.pluginsdk.wallet;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import mq4.s;

/* loaded from: classes10.dex */
public class PayInfo implements Parcelable {
    public static final Parcelable.Creator<PayInfo> CREATOR = new s();
    public String A;
    public String B;
    public int C;
    public int D;
    public int E;
    public long F;
    public String G;
    public int H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f181647J;
    public int K;
    public int L;
    public final double M;
    public String N;
    public boolean P;
    public String Q;

    /* renamed from: d, reason: collision with root package name */
    public int f181648d;

    /* renamed from: e, reason: collision with root package name */
    public int f181649e;

    /* renamed from: f, reason: collision with root package name */
    public int f181650f;

    /* renamed from: g, reason: collision with root package name */
    public int f181651g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f181652h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f181653i;

    /* renamed from: m, reason: collision with root package name */
    public String f181654m;

    /* renamed from: n, reason: collision with root package name */
    public String f181655n;

    /* renamed from: o, reason: collision with root package name */
    public String f181656o;

    /* renamed from: p, reason: collision with root package name */
    public String f181657p;

    /* renamed from: q, reason: collision with root package name */
    public String f181658q;

    /* renamed from: r, reason: collision with root package name */
    public String f181659r;

    /* renamed from: s, reason: collision with root package name */
    public String f181660s;

    /* renamed from: t, reason: collision with root package name */
    public String f181661t;

    /* renamed from: u, reason: collision with root package name */
    public Bundle f181662u;

    /* renamed from: v, reason: collision with root package name */
    public String f181663v;

    /* renamed from: w, reason: collision with root package name */
    public String f181664w;

    /* renamed from: x, reason: collision with root package name */
    public int f181665x;

    /* renamed from: y, reason: collision with root package name */
    public String f181666y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f181667z;

    public PayInfo() {
        this.f181648d = -1;
        this.f181649e = 0;
        this.f181650f = 0;
        this.f181652h = false;
        this.f181653i = true;
        this.f181665x = 0;
        this.D = 0;
        this.F = 0L;
        this.G = "";
        this.H = -1;
        this.K = 1;
        this.L = 0;
        this.M = 0.0d;
        this.N = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return String.format("sense : %d, reqKey : %s, uuid : %s, appId : %s, appSource : %s, partnerId : %s, paySign : %s, productId : %s, soterAuth: %s", Integer.valueOf(this.f181649e), this.f181654m, this.f181655n, this.f181656o, this.f181657p, this.f181658q, this.f181659r, this.f181660s, this.G);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f181649e);
        parcel.writeInt(this.f181650f);
        parcel.writeString(this.f181654m);
        parcel.writeString(this.f181655n);
        parcel.writeString(this.f181656o);
        parcel.writeString(this.f181657p);
        parcel.writeString(this.f181658q);
        parcel.writeString(this.f181659r);
        parcel.writeString(this.f181660s);
        parcel.writeString(this.f181661t);
        parcel.writeInt(this.f181651g);
        parcel.writeInt(this.f181648d);
        parcel.writeInt(this.f181652h ? 1 : 0);
        parcel.writeInt(this.f181653i ? 1 : 0);
        parcel.writeBundle(this.f181662u);
        parcel.writeInt(this.f181665x);
        parcel.writeString(this.A);
        parcel.writeString(this.B);
        parcel.writeInt(this.C);
        parcel.writeLong(this.F);
        parcel.writeString(this.G);
        parcel.writeString(this.I);
        parcel.writeString(this.f181647J);
        parcel.writeInt(this.K);
        parcel.writeString(this.f181663v);
        parcel.writeString(this.f181664w);
        parcel.writeInt(this.L);
        parcel.writeDouble(this.M);
        parcel.writeString(this.N);
        parcel.writeInt(this.P ? 1 : 0);
        parcel.writeString(this.Q);
        parcel.writeString(this.f181666y);
        parcel.writeInt(this.f181667z ? 1 : 0);
    }

    public PayInfo(Parcel parcel) {
        this.f181648d = -1;
        this.f181649e = 0;
        this.f181650f = 0;
        this.f181652h = false;
        this.f181653i = true;
        this.f181665x = 0;
        this.D = 0;
        this.F = 0L;
        this.G = "";
        this.H = -1;
        this.K = 1;
        this.L = 0;
        this.M = 0.0d;
        this.N = "";
        this.f181649e = parcel.readInt();
        this.f181650f = parcel.readInt();
        this.f181654m = parcel.readString();
        this.f181655n = parcel.readString();
        this.f181656o = parcel.readString();
        this.f181657p = parcel.readString();
        this.f181658q = parcel.readString();
        this.f181659r = parcel.readString();
        this.f181660s = parcel.readString();
        this.f181661t = parcel.readString();
        this.f181651g = parcel.readInt();
        this.f181648d = parcel.readInt();
        this.f181652h = parcel.readInt() == 1;
        this.f181653i = parcel.readInt() == 1;
        this.f181662u = parcel.readBundle();
        this.f181665x = parcel.readInt();
        this.A = parcel.readString();
        this.B = parcel.readString();
        this.C = parcel.readInt();
        this.F = parcel.readLong();
        this.G = parcel.readString();
        this.I = parcel.readString();
        this.f181647J = parcel.readString();
        this.K = parcel.readInt();
        this.f181663v = parcel.readString();
        this.f181664w = parcel.readString();
        this.L = parcel.readInt();
        this.M = parcel.readDouble();
        String string = parcel.readString();
        this.N = string;
        if (string == null) {
            this.N = "";
        }
        this.P = parcel.readInt() == 1;
        this.Q = parcel.readString();
        this.f181666y = parcel.readString();
        this.f181667z = parcel.readInt() == 1;
    }
}
