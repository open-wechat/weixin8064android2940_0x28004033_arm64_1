package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.appstorage.ZipJNI;

/* loaded from: classes6.dex */
public class r implements Runnable {
    public r(p pVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("[ZIP]", "unzip JNI %d, cost %d", Integer.valueOf(ZipJNI.unzip("/sdcard/test_zip.zip", "/sdcard/test_zip/", null)), Long.valueOf(System.currentTimeMillis() - System.currentTimeMillis()));
    }
}
