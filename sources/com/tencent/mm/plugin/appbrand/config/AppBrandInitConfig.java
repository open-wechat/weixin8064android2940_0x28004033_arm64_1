package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import h21.b0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class AppBrandInitConfig implements Parcelable {
    public static final Parcelable.Creator<AppBrandInitConfig> CREATOR = new b0();

    /* renamed from: d, reason: collision with root package name */
    public String f72848d;

    /* renamed from: e, reason: collision with root package name */
    public String f72849e;

    /* renamed from: f, reason: collision with root package name */
    public String f72850f;

    /* renamed from: g, reason: collision with root package name */
    public int f72851g;

    /* renamed from: h, reason: collision with root package name */
    public String f72852h;

    /* renamed from: i, reason: collision with root package name */
    public String f72853i;

    /* renamed from: m, reason: collision with root package name */
    public int f72854m;

    /* renamed from: n, reason: collision with root package name */
    public String f72855n;

    /* renamed from: o, reason: collision with root package name */
    public String f72856o;

    /* renamed from: p, reason: collision with root package name */
    public int f72857p;

    /* renamed from: q, reason: collision with root package name */
    public String f72858q;

    /* renamed from: r, reason: collision with root package name */
    public int f72859r;

    /* renamed from: s, reason: collision with root package name */
    public int f72860s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f72861t;

    public AppBrandInitConfig(Parcel parcel) {
        this.f72848d = parcel.readString();
        this.f72849e = parcel.readString();
        this.f72850f = parcel.readString();
        this.f72851g = parcel.readInt();
        this.f72853i = parcel.readString();
        this.f72852h = parcel.readString();
        this.f72854m = parcel.readInt();
        this.f72855n = parcel.readString();
        this.f72856o = parcel.readString();
        this.f72857p = parcel.readInt();
        this.f72858q = parcel.readString();
    }

    @Override // 
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AppBrandInitConfig clone() {
        Parcel parcelB = b();
        Class<?> cls = getClass();
        AppBrandInitConfig appBrandInitConfig = (AppBrandInitConfig) new hn5.b(cls, cls).d(parcelB).f263458b;
        parcelB.recycle();
        return appBrandInitConfig;
    }

    public Parcel b() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.setDataPosition(0);
        writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        return parcelObtain;
    }

    public JSONObject c() {
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f72848d);
        parcel.writeString(this.f72849e);
        parcel.writeString(this.f72850f);
        parcel.writeInt(this.f72851g);
        parcel.writeString(this.f72853i);
        parcel.writeString(this.f72852h);
        parcel.writeInt(this.f72854m);
        parcel.writeString(this.f72855n);
        parcel.writeString(this.f72856o);
        parcel.writeInt(this.f72857p);
        parcel.writeString(this.f72858q);
    }
}
