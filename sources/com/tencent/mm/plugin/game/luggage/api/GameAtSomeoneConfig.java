package com.tencent.mm.plugin.game.luggage.api;

import android.os.Parcel;
import android.os.Parcelable;
import bv2.e;

/* loaded from: classes9.dex */
public class GameAtSomeoneConfig implements Parcelable {
    public static final Parcelable.Creator<GameAtSomeoneConfig> CREATOR = new e();

    /* renamed from: d, reason: collision with root package name */
    public String f131099d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f131100e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f131101f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f131102g;

    /* renamed from: h, reason: collision with root package name */
    public String f131103h;

    /* renamed from: i, reason: collision with root package name */
    public String f131104i;

    /* renamed from: m, reason: collision with root package name */
    public String f131105m;

    /* renamed from: n, reason: collision with root package name */
    public String f131106n;

    /* renamed from: o, reason: collision with root package name */
    public int f131107o;

    /* renamed from: p, reason: collision with root package name */
    public int f131108p;

    public GameAtSomeoneConfig() {
        this.f131100e = false;
        this.f131101f = false;
        this.f131102g = false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f131099d);
        parcel.writeInt(this.f131100e ? 1 : 0);
        parcel.writeInt(this.f131101f ? 1 : 0);
        parcel.writeInt(this.f131102g ? 1 : 0);
        parcel.writeString(this.f131103h);
        parcel.writeString(this.f131104i);
        parcel.writeString(this.f131105m);
        parcel.writeString(this.f131106n);
        parcel.writeInt(this.f131107o);
        parcel.writeInt(this.f131108p);
    }

    public GameAtSomeoneConfig(Parcel parcel) {
        this.f131100e = false;
        this.f131101f = false;
        this.f131102g = false;
        this.f131099d = parcel.readString();
        this.f131100e = parcel.readInt() == 1;
        this.f131101f = parcel.readInt() == 1;
        this.f131102g = parcel.readInt() == 1;
        this.f131103h = parcel.readString();
        this.f131104i = parcel.readString();
        this.f131105m = parcel.readString();
        this.f131106n = parcel.readString();
        this.f131107o = parcel.readInt();
        this.f131108p = parcel.readInt();
    }
}
