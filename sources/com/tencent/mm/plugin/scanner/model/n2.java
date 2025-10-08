package com.tencent.mm.plugin.scanner.model;

import android.graphics.Bitmap;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public final class n2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f149670d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f149671e;

    public n2(p2 p2Var, String str) {
        this.f149670d = p2Var;
        this.f149671e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p2 p2Var = this.f149670d;
        p2Var.getClass();
        String str = this.f149671e;
        if (x8.K0(str)) {
            return;
        }
        int orientationInDegree = Exif.fromFile(str).getOrientationInDegree();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanTranslateHandler", "processImage degree %s", Integer.valueOf(orientationInDegree));
        Bitmap bitmapG = com.tencent.mm.sdk.platformtools.x.G(str);
        if (bitmapG != null) {
            Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapG, orientationInDegree);
            kotlin.jvm.internal.o.d(str);
            kotlin.jvm.internal.o.d(bitmapS0);
            p2Var.e(str, 1, bitmapS0, 0L);
        }
    }
}
