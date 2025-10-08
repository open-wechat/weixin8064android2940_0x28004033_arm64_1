package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

import android.bluetooth.BluetoothGatt;

/* loaded from: classes8.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BluetoothGatt f73525d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(BluetoothGatt bluetoothGatt) {
        super(0);
        this.f73525d = bluetoothGatt;
    }

    @Override // di5.a
    public Object invoke() {
        BluetoothGatt bluetoothGatt = this.f73525d;
        bluetoothGatt.disconnect();
        bluetoothGatt.close();
        return oh5.f0.f319900a;
    }
}
