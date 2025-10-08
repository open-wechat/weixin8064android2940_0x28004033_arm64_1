package com.tencent.mm.plugin.game.luggage.api;

import android.os.Parcel;
import android.os.Parcelable;
import bv2.f;

/* loaded from: classes.dex */
public class GameInputConfig implements Parcelable {
    public static final Parcelable.Creator<GameInputConfig> CREATOR = new f();

    /* renamed from: d, reason: collision with root package name */
    public final String f131109d;

    /* renamed from: e, reason: collision with root package name */
    public final String f131110e;

    /* renamed from: f, reason: collision with root package name */
    public final String f131111f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f131112g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f131113h;

    /* renamed from: i, reason: collision with root package name */
    public final int f131114i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f131115m;

    /* renamed from: n, reason: collision with root package name */
    public final String f131116n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f131117o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f131118p;

    /* renamed from: q, reason: collision with root package name */
    public final int f131119q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f131120r;

    /* renamed from: s, reason: collision with root package name */
    public final String f131121s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f131122t;

    /* renamed from: u, reason: collision with root package name */
    public final String f131123u;

    /* renamed from: v, reason: collision with root package name */
    public final String f131124v;

    /* renamed from: w, reason: collision with root package name */
    public final int f131125w;

    /* renamed from: x, reason: collision with root package name */
    public final int f131126x;

    /* renamed from: y, reason: collision with root package name */
    public final String f131127y;

    public GameInputConfig(Parcel parcel) {
        this.f131112g = false;
        this.f131113h = false;
        this.f131114i = 1000;
        this.f131115m = false;
        this.f131117o = true;
        this.f131122t = false;
        this.f131126x = 1000;
        this.f131127y = "send";
        this.f131109d = parcel.readString();
        this.f131110e = parcel.readString();
        this.f131111f = parcel.readString();
        this.f131112g = parcel.readInt() == 1;
        this.f131113h = parcel.readInt() == 1;
        this.f131114i = parcel.readInt();
        this.f131115m = parcel.readInt() == 1;
        this.f131116n = parcel.readString();
        this.f131117o = parcel.readInt() == 1;
        this.f131118p = parcel.readInt() == 1;
        this.f131119q = parcel.readInt();
        this.f131120r = parcel.readInt() == 1;
        this.f131121s = parcel.readString();
        this.f131126x = parcel.readInt();
        this.f131127y = parcel.readString();
        this.f131122t = parcel.readInt() == 1;
        this.f131123u = parcel.readString();
        this.f131124v = parcel.readString();
        this.f131125w = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f131109d);
        parcel.writeString(this.f131110e);
        parcel.writeString(this.f131111f);
        parcel.writeInt(this.f131112g ? 1 : 0);
        parcel.writeInt(this.f131113h ? 1 : 0);
        parcel.writeInt(this.f131114i);
        parcel.writeInt(this.f131115m ? 1 : 0);
        parcel.writeString(this.f131116n);
        parcel.writeInt(this.f131117o ? 1 : 0);
        parcel.writeInt(this.f131118p ? 1 : 0);
        parcel.writeInt(this.f131119q);
        parcel.writeInt(this.f131120r ? 1 : 0);
        parcel.writeString(this.f131121s);
        parcel.writeInt(this.f131126x);
        parcel.writeString(this.f131127y);
        parcel.writeInt(this.f131122t ? 1 : 0);
        parcel.writeString(this.f131123u);
        parcel.writeString(this.f131124v);
        parcel.writeInt(this.f131125w);
    }
}
