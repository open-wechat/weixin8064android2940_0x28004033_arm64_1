package com.tencent.mm.ui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class qi implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f196397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SplashWelcomeView f196398e;

    public qi(SplashWelcomeView splashWelcomeView, String str) {
        this.f196398e = splashWelcomeView;
        this.f196397d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SplashWelcomeView splashWelcomeView;
        if (!com.tencent.mm.vfs.w6.k(this.f196397d)) {
            com.tencent.mm.sdk.platformtools.m2.j("SplashWelcomeView", "cannot find %s", this.f196397d);
            return;
        }
        try {
            try {
                String str = this.f196397d;
                byte[] bArrO = com.tencent.mm.vfs.w6.O(str, 0, (int) com.tencent.mm.vfs.w6.l(str));
                if (bArrO != null && bArrO.length > 0) {
                    SplashWelcomeView splashWelcomeView2 = this.f196398e;
                    int length = bArrO.length;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(length));
                    arrayList.add(0);
                    arrayList.add(bArrO);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/SplashWelcomeView$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
                    ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/ui/SplashWelcomeView$1", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                    splashWelcomeView2.f185504g = bitmapDecodeByteArray;
                    com.tencent.mm.sdk.platformtools.m2.j("SplashWelcomeView", "ready to play animation, hasDrawed %s", Boolean.valueOf(this.f196398e.f185501d));
                    this.f196398e.f185503f = true;
                }
                splashWelcomeView = this.f196398e;
                if (!splashWelcomeView.f185501d) {
                    return;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("SplashWelcomeView", e16, "decode new welcome image error: %s", e16.getMessage());
                splashWelcomeView = this.f196398e;
                if (!splashWelcomeView.f185501d) {
                    return;
                }
            }
            splashWelcomeView.d();
        } catch (Throwable th6) {
            SplashWelcomeView splashWelcomeView3 = this.f196398e;
            if (splashWelcomeView3.f185501d) {
                splashWelcomeView3.d();
            }
            throw th6;
        }
    }
}
