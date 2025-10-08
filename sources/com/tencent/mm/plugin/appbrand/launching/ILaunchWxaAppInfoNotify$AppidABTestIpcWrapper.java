package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class ILaunchWxaAppInfoNotify$AppidABTestIpcWrapper implements Parcelable {
    public static final Parcelable.Creator<ILaunchWxaAppInfoNotify$AppidABTestIpcWrapper> CREATOR = new b7();

    /* renamed from: d, reason: collision with root package name */
    public String f79554d;

    /* renamed from: e, reason: collision with root package name */
    public int f79555e;

    /* renamed from: f, reason: collision with root package name */
    public HashMap f79556f;

    public ILaunchWxaAppInfoNotify$AppidABTestIpcWrapper(Parcel parcel) {
        this.f79554d = parcel.readString();
        this.f79555e = parcel.readInt();
        this.f79556f = parcel.readHashMap(AppRuntimeApiPermissionBundle.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f79554d);
        parcel.writeInt(this.f79555e);
        parcel.writeMap(this.f79556f);
    }
}
