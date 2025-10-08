package com.tencent.mm.plugin.exdevice.model;

import android.os.Looper;
import android.util.Base64;
import com.tencent.mm.autogen.events.ExDeviceOnScanDeviceResultEvent;
import dl.p6;

/* loaded from: classes10.dex */
public class f0 implements v2 {

    /* renamed from: a */
    public final /* synthetic */ o0 f93340a;

    public f0(o0 o0Var) {
        this.f93340a = o0Var;
    }

    public void a(String str, byte[] bArr, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "OnScanDevice %s", str);
        this.f93340a.getClass();
        if (bArr == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "notifyOnScanDeviceResult. deviceId=%s, isCompleted=%s", str, Boolean.valueOf(z16));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.ExdeviceEventManager", "notifyOnScanDeviceResult. deviceId=%s, base64(broadcastData)=%s, isCompleted=%s", str, Base64.encodeToString(bArr, 0), Boolean.valueOf(z16));
        }
        ExDeviceOnScanDeviceResultEvent exDeviceOnScanDeviceResultEvent = new ExDeviceOnScanDeviceResultEvent();
        p6 p6Var = exDeviceOnScanDeviceResultEvent.f51501g;
        p6Var.f213817b = bArr;
        p6Var.f213816a = str;
        p6Var.f213818c = z16;
        exDeviceOnScanDeviceResultEvent.b(Looper.getMainLooper());
    }
}
