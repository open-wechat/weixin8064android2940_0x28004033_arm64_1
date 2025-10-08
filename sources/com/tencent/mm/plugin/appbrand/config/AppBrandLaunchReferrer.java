package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.j0;

/* loaded from: classes8.dex */
public final class AppBrandLaunchReferrer implements Parcelable {
    public static final Parcelable.Creator<AppBrandLaunchReferrer> CREATOR = new j0();

    /* renamed from: d, reason: collision with root package name */
    public int f72894d;

    /* renamed from: e, reason: collision with root package name */
    public String f72895e;

    /* renamed from: f, reason: collision with root package name */
    public String f72896f;

    /* renamed from: g, reason: collision with root package name */
    public String f72897g;

    /* renamed from: h, reason: collision with root package name */
    public String f72898h;

    /* renamed from: i, reason: collision with root package name */
    public String f72899i;

    /* renamed from: m, reason: collision with root package name */
    public String f72900m;

    /* renamed from: n, reason: collision with root package name */
    public int f72901n;

    /* renamed from: o, reason: collision with root package name */
    public String f72902o;

    /* renamed from: p, reason: collision with root package name */
    public OpenBusinessViewExtraArgs f72903p;

    /* renamed from: q, reason: collision with root package name */
    public String f72904q;

    /* renamed from: r, reason: collision with root package name */
    public String f72905r;

    /* renamed from: s, reason: collision with root package name */
    public String f72906s;

    /* renamed from: t, reason: collision with root package name */
    public String f72907t;

    public static final class OpenBusinessViewExtraArgs implements Parcelable {
        public static final Parcelable.Creator<OpenBusinessViewExtraArgs> CREATOR = new i();

        /* renamed from: d, reason: collision with root package name */
        public boolean f72908d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f72909e;

        public OpenBusinessViewExtraArgs(Parcel parcel, j0 j0Var) {
            this.f72908d = parcel.readByte() != 0;
            this.f72909e = parcel.readByte() != 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "OpenBusinessViewExtraArgs{sticky=" + this.f72908d + ", disableVisibilityEvent=" + this.f72909e + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeByte(this.f72908d ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f72909e ? (byte) 1 : (byte) 0);
        }
    }

    public AppBrandLaunchReferrer(Parcel parcel, j0 j0Var) {
        a(parcel);
    }

    public void a(Parcel parcel) {
        this.f72894d = parcel.readInt();
        this.f72895e = parcel.readString();
        this.f72896f = parcel.readString();
        this.f72897g = parcel.readString();
        this.f72899i = parcel.readString();
        this.f72900m = parcel.readString();
        this.f72901n = parcel.readInt();
        this.f72902o = parcel.readString();
        this.f72898h = parcel.readString();
        this.f72904q = parcel.readString();
        this.f72905r = parcel.readString();
        this.f72906s = parcel.readString();
        this.f72903p = (OpenBusinessViewExtraArgs) parcel.readParcelable(OpenBusinessViewExtraArgs.class.getClassLoader());
        this.f72907t = parcel.readString();
    }

    public void b(AppBrandLaunchReferrer appBrandLaunchReferrer) {
        if (appBrandLaunchReferrer == null) {
            return;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.setDataPosition(0);
        appBrandLaunchReferrer.writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        a(parcelObtain);
        parcelObtain.recycle();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        String str;
        StringBuilder sb6 = new StringBuilder("AppBrandLaunchReferrer{launchScene=");
        sb6.append(this.f72894d);
        sb6.append(", appId='");
        sb6.append(this.f72895e);
        sb6.append("', extraData='");
        sb6.append(this.f72896f);
        sb6.append("', url='");
        sb6.append(this.f72899i);
        sb6.append("', agentId='");
        sb6.append(this.f72900m);
        sb6.append("', sourceType='");
        sb6.append(this.f72901n);
        sb6.append("', businessType='");
        sb6.append(this.f72902o);
        sb6.append('\'');
        if (this.f72903p != null) {
            str = ", openBusinessViewExtraArgs=" + this.f72903p;
        } else {
            str = "";
        }
        sb6.append(str);
        sb6.append('}');
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f72894d);
        parcel.writeString(this.f72895e);
        parcel.writeString(this.f72896f);
        parcel.writeString(this.f72897g);
        parcel.writeString(this.f72899i);
        parcel.writeString(this.f72900m);
        parcel.writeInt(this.f72901n);
        parcel.writeString(this.f72902o);
        parcel.writeString(this.f72898h);
        parcel.writeString(this.f72904q);
        parcel.writeString(this.f72905r);
        parcel.writeString(this.f72906s);
        parcel.writeParcelable(this.f72903p, i16);
        parcel.writeString(this.f72907t);
    }
}
