package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/av_device_usage/ParcelableAVDeviceStatus;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class ParcelableAVDeviceStatus implements Parcelable {
    public static final Parcelable.Creator<ParcelableAVDeviceStatus> CREATOR = new i0();

    /* renamed from: d, reason: collision with root package name */
    public final boolean f72269d;

    /* renamed from: e, reason: collision with root package name */
    public final String f72270e;

    /* renamed from: f, reason: collision with root package name */
    public final b41.c f72271f;

    public ParcelableAVDeviceStatus(boolean z16, String str) {
        this.f72269d = z16;
        this.f72270e = str;
        this.f72271f = z16 ? b41.b.f11846a : new b41.a(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f72269d ? 1 : 0);
        out.writeString(this.f72270e);
    }
}
