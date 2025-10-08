package com.tencent.mm.plugin.aa.ui;

import android.graphics.Bitmap;
import com.tencent.mm.compatible.util.Exif;

/* loaded from: classes7.dex */
public class u4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68615d;

    public u4(LaunchAAUI launchAAUI) {
        this.f68615d = launchAAUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        LaunchAAUI launchAAUI = this.f68615d;
        Bitmap bitmapH = com.tencent.mm.sdk.platformtools.x.H(launchAAUI.f68331q1, launchAAUI.A.getWidth(), launchAAUI.A.getHeight());
        int orientationInDegree = Exif.fromFile(launchAAUI.f68331q1).getOrientationInDegree();
        Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapH, orientationInDegree);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "exifPath : %s degree : %d", launchAAUI.f68331q1, Integer.valueOf(orientationInDegree));
        launchAAUI.A.setImageBitmap(bitmapS0);
        launchAAUI.A.sendAccessibilityEvent(128);
    }
}
