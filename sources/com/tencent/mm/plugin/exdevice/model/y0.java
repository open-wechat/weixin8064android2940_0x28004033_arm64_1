package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;

/* loaded from: classes10.dex */
public class y0 implements Runnable {
    public y0(z0 z0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceSendDataToNetworkDevice", "releaseWCLanDeviceLib...", null);
        Java2CExDevice.releaseWCLanDeviceLibV2();
    }
}
