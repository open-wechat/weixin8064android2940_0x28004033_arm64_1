package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;

/* loaded from: classes8.dex */
final class AppBrandPrepareTask$PrepareParams implements Parcelable {
    public static final Parcelable.Creator<AppBrandPrepareTask$PrepareParams> CREATOR = new p1();

    /* renamed from: d, reason: collision with root package name */
    public String f79507d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f79508e;

    /* renamed from: f, reason: collision with root package name */
    public AppBrandInitConfigWC f79509f;

    /* renamed from: g, reason: collision with root package name */
    public AppBrandStatObject f79510g;

    /* renamed from: h, reason: collision with root package name */
    public ICommLibReader f79511h;

    public AppBrandPrepareTask$PrepareParams(Parcel parcel) {
        this.f79507d = parcel.readString();
        this.f79508e = parcel.readInt() > 0;
        this.f79509f = (AppBrandInitConfigWC) parcel.readParcelable(AppBrandInitConfigWC.class.getClassLoader());
        this.f79510g = (AppBrandStatObject) parcel.readParcelable(AppBrandStatObject.class.getClassLoader());
        this.f79511h = com.tencent.mm.plugin.appbrand.appstorage.r1.a(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f79507d);
        parcel.writeInt(this.f79508e ? 1 : 0);
        parcel.writeParcelable(this.f79509f, i16);
        parcel.writeParcelable(this.f79510g, i16);
        com.tencent.mm.plugin.appbrand.appstorage.r1.b(this.f79511h, parcel, i16);
    }
}
