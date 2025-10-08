package com.tencent.mm.plugin.appbrand.jsapi.errno;

import android.os.Parcel;
import android.os.Parcelable;
import f51.a;
import f51.d;

/* loaded from: classes8.dex */
public class AppBrandErrorInfoParcelable implements Parcelable {
    public static final Parcelable.Creator<AppBrandErrorInfoParcelable> CREATOR = new a();

    /* renamed from: d */
    public int f76093d;

    /* renamed from: e */
    public final String f76094e;

    public AppBrandErrorInfoParcelable(d dVar) {
        this.f76093d = dVar.f225937a;
        this.f76094e = dVar.f225938b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "AppBrandErrorInfoParcelable{errno=" + this.f76093d + ", errnoMsg='" + this.f76094e + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.f76093d);
        parcel.writeString(this.f76094e);
    }

    public AppBrandErrorInfoParcelable(Parcel parcel) {
        this.f76093d = parcel.readInt();
        this.f76094e = parcel.readString();
    }
}
