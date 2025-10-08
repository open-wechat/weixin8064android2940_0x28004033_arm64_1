package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes9.dex */
public class k3 implements Runnable {
    public k3(l3 l3Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zHasSystemFeature = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().hasSystemFeature("android.hardware.sensor.stepcounter");
        boolean zHasSystemFeature2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().hasSystemFeature("android.hardware.sensor.stepdetector");
        if (zHasSystemFeature && zHasSystemFeature2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.e(11891, "3", true, true);
        } else if (zHasSystemFeature) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.e(11891, "1", true, true);
        } else if (zHasSystemFeature2) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.e(11891, "2", true, true);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.SubCoreExDevice", "[hakon][step] deviceFeatures stepCounter %s, stepDetector %s", Boolean.valueOf(zHasSystemFeature), Boolean.valueOf(zHasSystemFeature2));
    }
}
