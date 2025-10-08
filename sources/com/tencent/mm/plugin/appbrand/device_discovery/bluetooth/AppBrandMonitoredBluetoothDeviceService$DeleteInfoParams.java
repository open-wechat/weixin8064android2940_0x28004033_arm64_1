package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/device_discovery/bluetooth/AppBrandMonitoredBluetoothDeviceService$DeleteInfoParams", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class AppBrandMonitoredBluetoothDeviceService$DeleteInfoParams implements Parcelable {
    public static final Parcelable.Creator<AppBrandMonitoredBluetoothDeviceService$DeleteInfoParams> CREATOR = new f();

    /* renamed from: d */
    public final String f73429d;

    /* renamed from: e */
    public final String f73430e;

    public AppBrandMonitoredBluetoothDeviceService$DeleteInfoParams(String appId, String wechatToken) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(wechatToken, "wechatToken");
        this.f73429d = appId;
        this.f73430e = wechatToken;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f73429d);
        out.writeString(this.f73430e);
    }
}
