package com.tencent.mm.plugin.appbrand.report;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class AppBrandStatObject implements Parcelable {
    public static final Parcelable.Creator<AppBrandStatObject> CREATOR = new x0();

    /* renamed from: d, reason: collision with root package name */
    public int f82711d;

    /* renamed from: e, reason: collision with root package name */
    public String f82712e;

    /* renamed from: f, reason: collision with root package name */
    public int f82713f;

    /* renamed from: g, reason: collision with root package name */
    public String f82714g;

    /* renamed from: h, reason: collision with root package name */
    public int f82715h;

    /* renamed from: i, reason: collision with root package name */
    public int f82716i;

    /* renamed from: m, reason: collision with root package name */
    public String f82717m;

    /* renamed from: n, reason: collision with root package name */
    public final String f82718n;

    /* renamed from: o, reason: collision with root package name */
    public final AppBrandRecommendStatObj f82719o;

    /* renamed from: p, reason: collision with root package name */
    public Bundle f82720p;

    /* renamed from: q, reason: collision with root package name */
    public int f82721q;

    /* renamed from: r, reason: collision with root package name */
    public int f82722r;

    /* renamed from: s, reason: collision with root package name */
    public String f82723s;

    /* renamed from: t, reason: collision with root package name */
    public String f82724t;

    /* renamed from: u, reason: collision with root package name */
    public String f82725u;

    /* renamed from: v, reason: collision with root package name */
    public int f82726v;

    public AppBrandStatObject() {
        this.f82721q = -1;
        this.f82722r = 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "AppBrandStatObject{preScene=" + this.f82711d + ", preSceneNote='" + this.f82712e + "', scene=" + this.f82713f + ", sceneNote='" + this.f82714g + "', usedState=" + this.f82715h + "', codeScene=" + this.f82722r + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f82711d);
        parcel.writeString(this.f82712e);
        parcel.writeInt(this.f82713f);
        parcel.writeString(this.f82714g);
        parcel.writeInt(this.f82715h);
        parcel.writeInt(this.f82716i);
        parcel.writeString(this.f82717m);
        parcel.writeParcelable(this.f82719o, i16);
        parcel.writeString(this.f82718n);
        parcel.writeBundle(this.f82720p);
        parcel.writeInt(this.f82721q);
        parcel.writeInt(this.f82722r);
        parcel.writeString(this.f82723s);
        parcel.writeString(this.f82724t);
        parcel.writeString(this.f82725u);
        parcel.writeInt(this.f82726v);
    }

    public AppBrandStatObject(Parcel parcel) {
        this.f82721q = -1;
        this.f82722r = 0;
        this.f82711d = parcel.readInt();
        this.f82712e = parcel.readString();
        this.f82713f = parcel.readInt();
        this.f82714g = parcel.readString();
        this.f82715h = parcel.readInt();
        this.f82716i = parcel.readInt();
        this.f82717m = parcel.readString();
        this.f82719o = (AppBrandRecommendStatObj) parcel.readParcelable(AppBrandRecommendStatObj.class.getClassLoader());
        this.f82718n = parcel.readString();
        this.f82720p = parcel.readBundle(AppBrandStatObject.class.getClassLoader());
        this.f82721q = parcel.readInt();
        this.f82722r = parcel.readInt();
        this.f82723s = parcel.readString();
        this.f82724t = parcel.readString();
        this.f82725u = parcel.readString();
        this.f82726v = parcel.readInt();
    }
}
