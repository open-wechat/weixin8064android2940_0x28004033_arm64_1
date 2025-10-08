package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.luggage.sdk.config.LaunchWxaAppInfoParcelized;

/* loaded from: classes8.dex */
public class ILaunchWxaAppInfoNotify$LaunchInfoIpcWrapper implements Parcelable {
    public static final Parcelable.Creator<ILaunchWxaAppInfoNotify$LaunchInfoIpcWrapper> CREATOR = new c7();

    /* renamed from: d, reason: collision with root package name */
    public String f79557d;

    /* renamed from: e, reason: collision with root package name */
    public int f79558e;

    /* renamed from: f, reason: collision with root package name */
    public LaunchWxaAppInfoParcelized f79559f;

    public ILaunchWxaAppInfoNotify$LaunchInfoIpcWrapper(Parcel parcel) {
        this.f79557d = parcel.readString();
        this.f79558e = parcel.readInt();
        this.f79559f = (LaunchWxaAppInfoParcelized) parcel.readParcelable(LaunchWxaAppInfoParcelized.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f79557d);
        parcel.writeInt(this.f79558e);
        parcel.writeParcelable(this.f79559f, i16);
    }
}
