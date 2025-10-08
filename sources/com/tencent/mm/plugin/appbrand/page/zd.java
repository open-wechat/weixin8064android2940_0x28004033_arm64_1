package com.tencent.mm.plugin.appbrand.page;

import android.graphics.Bitmap;
import android.os.Looper;
import android.os.SystemClock;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.View;
import com.tencent.magicbrush.ui.MagicBrushView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class zd {

    /* renamed from: a, reason: collision with root package name */
    public final p5 f82220a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f82221b;

    public zd(p5 page) {
        kotlin.jvm.internal.o.g(page, "page");
        this.f82220a = page;
        com.tencent.mm.sdk.platformtools.q3 q3Var = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        q3Var.setLogging(false);
        this.f82221b = q3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(long r8, java.lang.String r10, boolean r11, kotlin.coroutines.Continuation r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof com.tencent.mm.plugin.appbrand.page.sd
            if (r0 == 0) goto L13
            r0 = r12
            com.tencent.mm.plugin.appbrand.page.sd r0 = (com.tencent.mm.plugin.appbrand.page.sd) r0
            int r1 = r0.f81997i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f81997i = r1
            goto L18
        L13:
            com.tencent.mm.plugin.appbrand.page.sd r0 = new com.tencent.mm.plugin.appbrand.page.sd
            r0.<init>(r7, r12)
        L18:
            java.lang.Object r12 = r0.f81995g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f81997i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r12)
            goto L6b
        L2a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L32:
            boolean r8 = r0.f81994f
            java.lang.Object r9 = r0.f81993e
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r0.f81992d
            com.tencent.mm.plugin.appbrand.page.zd r10 = (com.tencent.mm.plugin.appbrand.page.zd) r10
            kotlin.ResultKt.throwOnFailure(r12)
            r11 = r8
            goto L5b
        L41:
            kotlin.ResultKt.throwOnFailure(r12)
            r5 = 0
            int r12 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r12 <= 0) goto L59
            r0.f81992d = r7
            r0.f81993e = r10
            r0.f81994f = r11
            r0.f81997i = r4
            java.lang.Object r8 = kotlinx.coroutines.j1.b(r8, r0)
            if (r8 != r1) goto L59
            return r1
        L59:
            r9 = r10
            r10 = r7
        L5b:
            com.tencent.mm.plugin.appbrand.page.p5 r8 = r10.f82220a
            r12 = 0
            r0.f81992d = r12
            r0.f81993e = r12
            r0.f81997i = r3
            java.lang.Object r12 = r10.b(r8, r9, r11, r0)
            if (r12 != r1) goto L6b
            return r1
        L6b:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.zd.a(long, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(com.tencent.mm.plugin.appbrand.page.p5 r23, java.lang.String r24, boolean r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.zd.b(com.tencent.mm.plugin.appbrand.page.p5, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c(p5 p5Var, String str, di5.l lVar) {
        MagicBrushView magicBrushView;
        ng.r f30090e;
        jd.g gVar = (jd.g) p5Var.P0(jd.g.class);
        if (gVar == null || (magicBrushView = ((jd.o) gVar).f279266g) == null || (f30090e = magicBrushView.getF30090e()) == null) {
            lVar.invoke(null);
            return;
        }
        View thisView = f30090e.getThisView();
        if (thisView == null) {
            lVar.invoke(null);
            return;
        }
        if (!thisView.isLaidOut()) {
            lVar.invoke(null);
            return;
        }
        Surface surface = (Surface) f30090e.getSurface();
        if (surface == null) {
            lVar.invoke(null);
            return;
        }
        if (!surface.isValid()) {
            lVar.invoke(null);
            return;
        }
        int width = thisView.getWidth();
        int height = thisView.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height));
        arrayList.add(Integer.valueOf(width));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/PageSnapshotStore", "takeSnapshotForGame", "(Lcom/tencent/mm/plugin/appbrand/page/AppBrandPageView;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/appbrand/page/PageSnapshotStore", "takeSnapshotForGame", "(Lcom/tencent/mm/plugin/appbrand/page/AppBrandPageView;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        PixelCopy.request(surface, bitmapCreateBitmap, new yd(str, SystemClock.elapsedRealtime(), lVar, bitmapCreateBitmap), com.tencent.mm.sdk.platformtools.q3.createFreeHandler(Looper.getMainLooper()));
    }
}
