package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class ILaunchWxaAppInfoNotify$PluginIpcWrapper implements Parcelable {
    public static final Parcelable.Creator<ILaunchWxaAppInfoNotify$PluginIpcWrapper> CREATOR = new d7();

    /* renamed from: d, reason: collision with root package name */
    public String f79560d;

    /* renamed from: e, reason: collision with root package name */
    public int f79561e;

    /* renamed from: f, reason: collision with root package name */
    public HashMap f79562f;

    public ILaunchWxaAppInfoNotify$PluginIpcWrapper(Parcel parcel) {
        this.f79560d = parcel.readString();
        this.f79561e = parcel.readInt();
        this.f79562f = parcel.readHashMap(AppRuntimeApiPermissionBundle.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f79560d);
        parcel.writeInt(this.f79561e);
        parcel.writeMap(this.f79562f);
    }
}
