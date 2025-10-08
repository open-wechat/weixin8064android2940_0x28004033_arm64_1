package com.tencent.mm.plugin.appbrand.launching;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public abstract class AppBrandLaunchErrorAction implements Parcelable {

    /* renamed from: d, reason: collision with root package name */
    public final String f79467d;

    /* renamed from: e, reason: collision with root package name */
    public final int f79468e;

    /* renamed from: f, reason: collision with root package name */
    public static final com.tencent.luggage.sdk.launching.p[] f79466f = {com.tencent.luggage.sdk.launching.p.HEADLESS, com.tencent.luggage.sdk.launching.p.PRE_RENDER};
    public static final a0 CREATOR = new a0();

    public AppBrandLaunchErrorAction(Parcel parcel) {
        this.f79467d = parcel.readString();
        this.f79468e = parcel.readInt();
    }

    public abstract void a(Context context, com.tencent.mm.plugin.appbrand.k6 k6Var, String str);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(getClass().getName());
        parcel.writeString(this.f79467d);
        parcel.writeInt(this.f79468e);
    }

    public AppBrandLaunchErrorAction(String str, int i16) {
        this.f79467d = str;
        this.f79468e = i16;
    }
}
