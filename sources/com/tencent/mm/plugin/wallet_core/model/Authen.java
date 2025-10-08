package com.tencent.mm.plugin.wallet_core.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class Authen implements Parcelable {
    public static final Parcelable.Creator<Authen> CREATOR = new rf4.b();
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f169522J;
    public String K;
    public String L;
    public String M;
    public int N;
    public String P;
    public String Q;
    public int R;
    public String S;
    public String T;

    /* renamed from: d, reason: collision with root package name */
    public int f169523d;

    /* renamed from: f, reason: collision with root package name */
    public String f169525f;

    /* renamed from: g, reason: collision with root package name */
    public String f169526g;

    /* renamed from: h, reason: collision with root package name */
    public String f169527h;

    /* renamed from: i, reason: collision with root package name */
    public String f169528i;

    /* renamed from: m, reason: collision with root package name */
    public String f169529m;

    /* renamed from: n, reason: collision with root package name */
    public int f169530n;

    /* renamed from: o, reason: collision with root package name */
    public String f169531o;

    /* renamed from: p, reason: collision with root package name */
    public String f169532p;

    /* renamed from: q, reason: collision with root package name */
    public String f169533q;

    /* renamed from: r, reason: collision with root package name */
    public String f169534r;

    /* renamed from: s, reason: collision with root package name */
    public String f169535s;

    /* renamed from: t, reason: collision with root package name */
    public String f169536t;

    /* renamed from: u, reason: collision with root package name */
    public String f169537u;

    /* renamed from: w, reason: collision with root package name */
    public String f169539w;

    /* renamed from: x, reason: collision with root package name */
    public String f169540x;

    /* renamed from: y, reason: collision with root package name */
    public String f169541y;

    /* renamed from: z, reason: collision with root package name */
    public String f169542z;

    /* renamed from: e, reason: collision with root package name */
    public int f169524e = 0;

    /* renamed from: v, reason: collision with root package name */
    public PayInfo f169538v = new PayInfo();

    public Authen() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f169523d);
        String str = this.f169525f;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        parcel.writeString(str);
        String str2 = this.f169526g;
        if (str2 == null) {
            str2 = "";
        }
        parcel.writeString(str2);
        String str3 = this.f169527h;
        if (str3 == null) {
            str3 = "";
        }
        parcel.writeString(str3);
        String str4 = this.f169528i;
        if (str4 == null) {
            str4 = "";
        }
        parcel.writeString(str4);
        String str5 = this.f169529m;
        if (str5 == null) {
            str5 = "";
        }
        parcel.writeString(str5);
        parcel.writeInt(this.f169530n);
        String str6 = this.f169531o;
        if (str6 == null) {
            str6 = "";
        }
        parcel.writeString(str6);
        String str7 = this.f169532p;
        if (str7 == null) {
            str7 = "";
        }
        parcel.writeString(str7);
        String str8 = this.f169533q;
        if (str8 == null) {
            str8 = "";
        }
        parcel.writeString(str8);
        String str9 = this.f169534r;
        if (str9 == null) {
            str9 = "";
        }
        parcel.writeString(str9);
        String str10 = this.f169535s;
        if (str10 == null) {
            str10 = "";
        }
        parcel.writeString(str10);
        String str11 = this.f169539w;
        if (str11 == null) {
            str11 = "";
        }
        parcel.writeString(str11);
        String str12 = this.f169540x;
        if (str12 == null) {
            str12 = "";
        }
        parcel.writeString(str12);
        String str13 = this.f169541y;
        if (str13 == null) {
            str13 = "";
        }
        parcel.writeString(str13);
        String str14 = this.f169542z;
        if (str14 == null) {
            str14 = "";
        }
        parcel.writeString(str14);
        String str15 = this.A;
        if (str15 == null) {
            str15 = "";
        }
        parcel.writeString(str15);
        String str16 = this.B;
        if (str16 == null) {
            str16 = "";
        }
        parcel.writeString(str16);
        String str17 = this.C;
        if (str17 == null) {
            str17 = "";
        }
        parcel.writeString(str17);
        String str18 = this.D;
        if (str18 == null) {
            str18 = "";
        }
        parcel.writeString(str18);
        String str19 = this.E;
        if (str19 == null) {
            str19 = "";
        }
        parcel.writeString(str19);
        String str20 = this.F;
        if (str20 == null) {
            str20 = "";
        }
        parcel.writeString(str20);
        String str21 = this.G;
        if (str21 == null) {
            str21 = "";
        }
        parcel.writeString(str21);
        String str22 = this.H;
        if (str22 == null) {
            str22 = "";
        }
        parcel.writeString(str22);
        String str23 = this.f169537u;
        if (str23 == null) {
            str23 = "";
        }
        parcel.writeString(str23);
        String str24 = this.I;
        if (str24 == null) {
            str24 = "";
        }
        parcel.writeString(str24);
        String str25 = this.f169522J;
        if (str25 == null) {
            str25 = "";
        }
        parcel.writeString(str25);
        String str26 = this.K;
        if (str26 == null) {
            str26 = "";
        }
        parcel.writeString(str26);
        String str27 = this.L;
        if (str27 == null) {
            str27 = "";
        }
        parcel.writeString(str27);
        String str28 = this.M;
        if (str28 == null) {
            str28 = "";
        }
        parcel.writeString(str28);
        parcel.writeInt(x8.j1(Integer.valueOf(this.N), 0));
        String str29 = this.P;
        if (str29 == null) {
            str29 = "";
        }
        parcel.writeString(str29);
        String str30 = this.Q;
        if (str30 == null) {
            str30 = "";
        }
        parcel.writeString(str30);
        parcel.writeInt(x8.j1(Integer.valueOf(this.R), 0));
        String str31 = this.S;
        if (str31 == null) {
            str31 = "";
        }
        parcel.writeString(str31);
        String str32 = this.T;
        parcel.writeString(str32 != null ? str32 : "");
    }

    public Authen(Parcel parcel) {
        this.f169523d = parcel.readInt();
        this.f169525f = parcel.readString();
        this.f169526g = parcel.readString();
        this.f169527h = parcel.readString();
        this.f169528i = parcel.readString();
        this.f169529m = parcel.readString();
        this.f169530n = parcel.readInt();
        this.f169531o = parcel.readString();
        this.f169532p = parcel.readString();
        this.f169533q = parcel.readString();
        this.f169534r = parcel.readString();
        this.f169535s = parcel.readString();
        this.f169539w = parcel.readString();
        this.f169540x = parcel.readString();
        this.f169541y = parcel.readString();
        this.f169542z = parcel.readString();
        this.A = parcel.readString();
        this.B = parcel.readString();
        this.C = parcel.readString();
        this.D = parcel.readString();
        this.E = parcel.readString();
        this.F = parcel.readString();
        this.G = parcel.readString();
        this.H = parcel.readString();
        this.f169537u = parcel.readString();
        this.I = parcel.readString();
        this.f169522J = parcel.readString();
        this.K = parcel.readString();
        this.L = parcel.readString();
        this.M = parcel.readString();
        this.N = parcel.readInt();
        this.P = parcel.readString();
        this.Q = parcel.readString();
        this.R = parcel.readInt();
        this.S = parcel.readString();
        this.T = parcel.readString();
    }
}
