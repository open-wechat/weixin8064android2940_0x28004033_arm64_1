package com.tencent.mm.plugin.exdevice.model;

import android.os.Bundle;
import com.tencent.mm.autogen.events.ExDeviceOnBluetoothStateChangeEvent;

/* loaded from: classes8.dex */
public class a extends yv1.p0 {

    /* renamed from: d, reason: collision with root package name */
    public static final a f93297d = new a();

    @Override // yv1.q0
    public Bundle Fa(int i16, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExDeviceInvokerHandler", "onExdeviceInvoke, action code = %d", Integer.valueOf(i16));
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExDeviceInvokerHandler", "null == aData", null);
            return null;
        }
        if (i16 != 0) {
            return null;
        }
        if (bundle == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExDeviceInvokerHandler", "null == aData", null);
        } else {
            int i17 = bundle.getInt("key_state");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExDeviceInvokerHandler", "handleOnBluetoothStateChange, state = %d", Integer.valueOf(i17));
            if (-1 == i17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExDeviceInvokerHandler", "invalid state, just leave!!!", null);
            } else {
                ExDeviceOnBluetoothStateChangeEvent exDeviceOnBluetoothStateChangeEvent = new ExDeviceOnBluetoothStateChangeEvent();
                exDeviceOnBluetoothStateChangeEvent.f51498g.f213574a = i17;
                if (!exDeviceOnBluetoothStateChangeEvent.e()) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExDeviceInvokerHandler", "EventCenter.instance.publish failed!!!", null);
                }
            }
        }
        return null;
    }
}
