package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/device_discovery/bluetooth/AppBrandMonitoredBluetoothDeviceService$WeAppConnectGattSuccessInfo", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class AppBrandMonitoredBluetoothDeviceService$WeAppConnectGattSuccessInfo implements Parcelable {
    public static final Parcelable.Creator<AppBrandMonitoredBluetoothDeviceService$WeAppConnectGattSuccessInfo> CREATOR = new g();

    /* renamed from: d */
    public final String f73431d;

    /* renamed from: e */
    public final String f73432e;

    public AppBrandMonitoredBluetoothDeviceService$WeAppConnectGattSuccessInfo(String appId, String deviceId) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(deviceId, "deviceId");
        this.f73431d = appId;
        this.f73432e = deviceId;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f73431d);
        out.writeString(this.f73432e);
    }
}
