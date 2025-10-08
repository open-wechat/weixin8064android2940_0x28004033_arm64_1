package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.plugin.exdevice.jni.Java2CExDevice;

/* loaded from: classes10.dex */
public class i1 implements Runnable {
    public i1(j1 j1Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceWCLanSDKUtil", "releaseWCLanDeviceLib...", null);
        Java2CExDevice.releaseWCLanDeviceLibV2();
    }
}
