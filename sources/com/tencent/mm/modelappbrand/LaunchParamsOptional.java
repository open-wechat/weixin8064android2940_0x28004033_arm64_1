package com.tencent.mm.modelappbrand;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams;
import com.tencent.mm.plugin.appbrand.config.AppBrandWeishiParams;
import vt0.r0;

/* loaded from: classes8.dex */
public final class LaunchParamsOptional implements Parcelable {
    public static final Parcelable.Creator<LaunchParamsOptional> CREATOR = new r0();

    /* renamed from: d, reason: collision with root package name */
    public String f66309d;

    /* renamed from: e, reason: collision with root package name */
    public String f66310e;

    /* renamed from: f, reason: collision with root package name */
    public String f66311f;

    /* renamed from: g, reason: collision with root package name */
    public AppBrandWeishiParams f66312g;

    /* renamed from: h, reason: collision with root package name */
    public int f66313h;

    /* renamed from: i, reason: collision with root package name */
    public AppBrandLaunchModeParams f66314i;

    /* renamed from: m, reason: collision with root package name */
    public String f66315m;

    public LaunchParamsOptional(Parcel parcel, r0 r0Var) {
        this.f66309d = parcel.readString();
        this.f66310e = parcel.readString();
        this.f66312g = (AppBrandWeishiParams) parcel.readParcelable(AppBrandWeishiParams.class.getClassLoader());
        this.f66313h = parcel.readInt();
        this.f66315m = parcel.readString();
        this.f66311f = parcel.readString();
        this.f66314i = (AppBrandLaunchModeParams) parcel.readParcelable(AppBrandWeishiParams.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f66309d);
        parcel.writeString(this.f66310e);
        parcel.writeParcelable(this.f66312g, i16);
        parcel.writeInt(this.f66313h);
        parcel.writeString(this.f66315m);
        parcel.writeString(this.f66311f);
        parcel.writeParcelable(this.f66314i, i16);
    }
}
