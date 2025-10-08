package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public final class f1 implements Parcelable.Creator {
    public f1(kotlin.jvm.internal.i iVar) {
    }

    @Override // android.os.Parcelable.Creator
    public Object createFromParcel(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        MonitoredBluetoothDeviceInfo monitoredBluetoothDeviceInfo = new MonitoredBluetoothDeviceInfo();
        monitoredBluetoothDeviceInfo.field_appId = parcel.readString();
        monitoredBluetoothDeviceInfo.field_bluetoothDeviceId = parcel.readString();
        monitoredBluetoothDeviceInfo.field_wechatToken = parcel.readString();
        monitoredBluetoothDeviceInfo.field_versionType = parcel.readInt();
        monitoredBluetoothDeviceInfo.field_entryPackage = parcel.readString();
        monitoredBluetoothDeviceInfo.field_updateTime = parcel.readLong();
        return monitoredBluetoothDeviceInfo;
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new MonitoredBluetoothDeviceInfo[i16];
    }
}
