package com.tencent.mm.live.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import nt0.w1;
import ph0.f;
import ph0.g;
import wq4.jx3;

/* loaded from: classes9.dex */
public class LiveConfig implements Parcelable {
    public static final Parcelable.Creator<LiveConfig> CREATOR = new f();
    public String A;
    public long B;
    public long C;
    public String D;
    public String E;
    public boolean F;
    public String G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public String f64538J;
    public String K;
    public long L;
    public byte[] M;
    public byte[] N;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public String U;
    public jx3 V;

    /* renamed from: d, reason: collision with root package name */
    public int f64539d;

    /* renamed from: e, reason: collision with root package name */
    public long f64540e;

    /* renamed from: f, reason: collision with root package name */
    public String f64541f;

    /* renamed from: g, reason: collision with root package name */
    public String f64542g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f64543h;

    /* renamed from: i, reason: collision with root package name */
    public String f64544i;

    /* renamed from: m, reason: collision with root package name */
    public String f64545m;

    /* renamed from: n, reason: collision with root package name */
    public int f64546n;

    /* renamed from: o, reason: collision with root package name */
    public int f64547o;

    /* renamed from: p, reason: collision with root package name */
    public String f64548p;

    /* renamed from: q, reason: collision with root package name */
    public int f64549q;

    /* renamed from: r, reason: collision with root package name */
    public String f64550r;

    /* renamed from: s, reason: collision with root package name */
    public long f64551s;

    /* renamed from: t, reason: collision with root package name */
    public String f64552t;

    /* renamed from: u, reason: collision with root package name */
    public int f64553u;

    /* renamed from: v, reason: collision with root package name */
    public String f64554v;

    /* renamed from: w, reason: collision with root package name */
    public String f64555w;

    /* renamed from: x, reason: collision with root package name */
    public String f64556x;

    /* renamed from: y, reason: collision with root package name */
    public String f64557y;

    /* renamed from: z, reason: collision with root package name */
    public String f64558z;

    public LiveConfig(f fVar) {
        this.f64539d = 0;
        this.f64540e = 0L;
        this.f64541f = "";
        this.f64542g = "";
        this.f64543h = new HashMap();
        this.f64544i = "";
        this.f64545m = "";
        this.f64546n = 0;
        this.f64547o = 0;
        this.f64548p = "";
        this.f64549q = 0;
        this.f64550r = "";
        this.f64551s = 0L;
        this.f64552t = "";
        this.f64553u = 0;
        this.f64554v = "";
        this.f64555w = "";
        this.f64556x = "";
        this.f64557y = "";
        this.f64558z = "";
        this.A = "";
        this.B = 0L;
        this.C = 0L;
        this.D = "";
        this.E = "";
        this.F = false;
        this.G = "";
        this.H = 0;
        this.I = 0;
        this.f64538J = "";
        this.K = "";
        this.L = 0L;
        this.M = null;
        this.N = null;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = "";
        this.V = null;
    }

    public static LiveConfig a(String str, int i16) {
        g gVar = new g();
        gVar.f327125a = 0;
        gVar.f327126b = str;
        gVar.f327130f = w1.s();
        gVar.f327131g = i16;
        return gVar.a();
    }

    public String b() {
        Object[] objArr = new Object[23];
        objArr[0] = Integer.valueOf(this.f64539d);
        objArr[1] = this.f64541f;
        objArr[2] = Long.valueOf(this.f64540e);
        objArr[3] = this.f64542g;
        objArr[4] = this.f64545m;
        objArr[5] = Integer.valueOf(this.f64546n);
        objArr[6] = Integer.valueOf(this.f64547o);
        objArr[7] = Long.valueOf(this.f64551s);
        objArr[8] = this.f64557y;
        objArr[9] = this.f64558z;
        objArr[10] = Long.valueOf(this.B);
        objArr[11] = Long.valueOf(this.C);
        objArr[12] = this.f64552t;
        objArr[13] = this.K;
        String strSubstring = this.D;
        if (x8.K0(strSubstring)) {
            strSubstring = "";
        } else if (strSubstring.length() > 0 && 8 < strSubstring.length()) {
            strSubstring = strSubstring.substring(0, 8);
        }
        objArr[14] = strSubstring;
        objArr[15] = Integer.valueOf(this.f64553u);
        objArr[16] = this.f64554v;
        objArr[17] = this.f64555w;
        objArr[18] = Integer.valueOf(this.P);
        objArr[19] = Integer.valueOf(this.Q);
        objArr[20] = Integer.valueOf(this.R);
        objArr[21] = Integer.valueOf(this.S);
        objArr[22] = Integer.valueOf(this.T);
        return String.format("toWhere:%s,hostRoomId:%s,liveId:%s,liveName:%s,anchorUsername:%s,scene:%s,fromScene:%s, finderObjectId:%s, linkAnchorUsername:%s, linkAnchorNickname:%s,linkFinderObjectId:%s, linkFinderLiveId:%s, desc:%s, nicknameOption:%s sessionBuffer:%s,bindType:%s,bizUsername:%s,bizNickname:%s, vrLiveType:%s, eventid:%s, partid:%s, eventStatus:%s, streamStatus:%s", objArr);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f64539d);
        parcel.writeSerializable(this.f64543h);
        parcel.writeString(this.f64541f);
        parcel.writeLong(this.f64540e);
        parcel.writeString(this.f64542g);
        parcel.writeString(this.f64544i);
        parcel.writeString(this.f64545m);
        parcel.writeInt(this.f64546n);
        parcel.writeInt(this.f64547o);
        parcel.writeString(this.f64548p);
        parcel.writeInt(this.f64549q);
        parcel.writeLong(this.f64551s);
        parcel.writeString(this.f64556x);
        parcel.writeString(this.f64557y);
        parcel.writeString(this.f64558z);
        parcel.writeString(this.A);
        parcel.writeLong(this.B);
        parcel.writeLong(this.C);
        parcel.writeString(this.f64552t);
        parcel.writeString(this.D);
        parcel.writeString(this.E);
        parcel.writeByte(this.F ? (byte) 1 : (byte) 0);
        parcel.writeString(this.G);
        parcel.writeInt(this.H);
        parcel.writeInt(this.I);
        parcel.writeString(this.f64538J);
        parcel.writeString(this.f64550r);
        String str = this.K;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        parcel.writeLong(this.L);
        parcel.writeByteArray(this.M);
        parcel.writeByteArray(this.N);
        parcel.writeInt(this.f64553u);
        String str2 = this.f64554v;
        if (str2 == null) {
            str2 = "";
        }
        parcel.writeString(str2);
        String str3 = this.f64555w;
        parcel.writeString(str3 != null ? str3 : "");
        parcel.writeInt(this.P);
        parcel.writeInt(this.Q);
        parcel.writeInt(this.R);
        parcel.writeInt(this.S);
        parcel.writeInt(this.T);
        parcel.writeString(this.U);
        jx3 jx3Var = this.V;
        if (jx3Var == null) {
            parcel.writeInt(0);
            return;
        }
        try {
            byte[] byteArray = jx3Var.toByteArray();
            parcel.writeInt(byteArray.length);
            parcel.writeByteArray(byteArray);
        } catch (Throwable th6) {
            m2.n("LiveConfig", th6, "writeToParcel", new Object[0]);
        }
    }

    public LiveConfig(Parcel parcel) {
        this.f64539d = 0;
        this.f64540e = 0L;
        this.f64541f = "";
        this.f64542g = "";
        this.f64543h = new HashMap();
        this.f64544i = "";
        this.f64545m = "";
        this.f64546n = 0;
        this.f64547o = 0;
        this.f64548p = "";
        this.f64549q = 0;
        this.f64550r = "";
        this.f64551s = 0L;
        this.f64552t = "";
        this.f64553u = 0;
        this.f64554v = "";
        this.f64555w = "";
        this.f64556x = "";
        this.f64557y = "";
        this.f64558z = "";
        this.A = "";
        this.B = 0L;
        this.C = 0L;
        this.D = "";
        this.E = "";
        this.F = false;
        this.G = "";
        this.H = 0;
        this.I = 0;
        this.f64538J = "";
        this.K = "";
        this.L = 0L;
        this.M = null;
        this.N = null;
        this.P = 0;
        this.Q = 0;
        this.R = 0;
        this.S = 0;
        this.T = 0;
        this.U = "";
        this.V = null;
        this.f64539d = parcel.readInt();
        this.f64543h = (HashMap) parcel.readSerializable();
        this.f64541f = parcel.readString();
        this.f64540e = parcel.readLong();
        this.f64542g = parcel.readString();
        this.f64544i = parcel.readString();
        this.f64545m = parcel.readString();
        this.f64546n = parcel.readInt();
        this.f64547o = parcel.readInt();
        this.f64548p = parcel.readString();
        this.f64549q = parcel.readInt();
        this.f64551s = parcel.readLong();
        this.f64556x = parcel.readString();
        this.f64557y = parcel.readString();
        this.f64558z = parcel.readString();
        this.A = parcel.readString();
        this.B = parcel.readLong();
        this.C = parcel.readLong();
        this.f64552t = parcel.readString();
        this.D = parcel.readString();
        this.E = parcel.readString();
        this.F = parcel.readByte() == 1;
        this.G = parcel.readString();
        this.H = parcel.readInt();
        this.I = parcel.readInt();
        this.f64538J = parcel.readString();
        this.f64550r = parcel.readString();
        this.K = parcel.readString();
        this.L = parcel.readLong();
        this.M = parcel.createByteArray();
        this.N = parcel.createByteArray();
        this.f64553u = parcel.readInt();
        this.f64554v = parcel.readString();
        this.f64555w = parcel.readString();
        this.P = parcel.readInt();
        try {
            this.Q = parcel.readInt();
            this.R = parcel.readInt();
            this.S = parcel.readInt();
            this.T = parcel.readInt();
            this.U = parcel.readString();
        } catch (Throwable th6) {
            m2.n("LiveConfig", th6, "read error", new Object[0]);
            this.Q = 0;
        }
        int i16 = parcel.readInt();
        if (i16 <= 0) {
            this.V = null;
            return;
        }
        byte[] bArr = new byte[i16];
        parcel.readByteArray(bArr);
        try {
            com.tencent.mm.protobuf.f from = new jx3().parseFrom(bArr);
            if (from instanceof jx3) {
                this.V = (jx3) from;
            }
        } catch (Throwable th7) {
            m2.n("LiveConfig", th7, "constructor", new Object[0]);
        }
    }
}
