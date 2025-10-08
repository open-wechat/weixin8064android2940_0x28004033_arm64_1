package com.tencent.mm.plugin.appbrand.page;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.view.PixelCopy;

/* loaded from: classes8.dex */
public final class yd implements PixelCopy.OnPixelCopyFinishedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f82197a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bitmap f82198b;

    public yd(String str, long j16, di5.l lVar, Bitmap bitmap) {
        this.f82197a = lVar;
        this.f82198b = bitmap;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i16) {
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        SystemClock.elapsedRealtime();
        di5.l lVar = this.f82197a;
        Bitmap bitmap = this.f82198b;
        if (i16 == 0) {
            lVar.invoke(bitmap);
        } else {
            ne.j0.f310591a.c(bitmap);
            lVar.invoke(null);
        }
    }
}
