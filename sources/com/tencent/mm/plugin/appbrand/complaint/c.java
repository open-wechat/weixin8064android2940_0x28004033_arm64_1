package com.tencent.mm.plugin.appbrand.complaint;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;

/* loaded from: classes8.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f72758a = new c();

    /* JADX WARN: Removed duplicated region for block: B:12:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String b(com.tencent.mm.plugin.appbrand.page.h7 r7) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "pageView"
            kotlin.jvm.internal.o.g(r7, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "tryTakeScreenshot, pageView:"
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MicroMsg.AppBrandComplaintHelper"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            java.lang.Class<com.tencent.mm.plugin.appbrand.complaint.s> r0 = com.tencent.mm.plugin.appbrand.complaint.s.class
            bv4.m r0 = bv4.n0.c(r0)
            com.tencent.mm.plugin.appbrand.complaint.s r0 = (com.tencent.mm.plugin.appbrand.complaint.s) r0
            com.tencent.mm.plugin.appbrand.complaint.f r0 = (com.tencent.mm.plugin.appbrand.complaint.f) r0
            r0.getClass()
            java.lang.String r0 = com.tencent.mm.plugin.appbrand.complaint.f.f72763f
            if (r0 != 0) goto L32
            java.lang.String r7 = "tryTakeScreenshot, null image cache dir"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r7, r2)
            return r2
        L32:
            com.tencent.mm.vfs.r6 r3 = new com.tencent.mm.vfs.r6
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            r0 = 47
            r4.append(r0)
            java.lang.String r0 = r7.getAppId()
            r4.append(r0)
            r0 = 95
            r4.append(r0)
            long r5 = java.lang.System.currentTimeMillis()
            r4.append(r5)
            java.lang.String r0 = ".jpeg"
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r3.<init>(r0)
            com.tencent.luggage.sdk.jsapi.component.j r0 = new com.tencent.luggage.sdk.jsapi.component.j
            r0.<init>(r7)
            r7.p(r0)
            java.lang.String r0 = r3.o()
            java.lang.String r3 = "getAbsolutePath(...)"
            kotlin.jvm.internal.o.f(r0, r3)
            com.tencent.mm.plugin.appbrand.complaint.b r3 = new com.tencent.mm.plugin.appbrand.complaint.b
            r3.<init>(r7, r0)
            s31.a r4 = s31.b.f351673a
            com.tencent.mm.plugin.appbrand.k6 r5 = r7.T1()
            java.lang.String r6 = "getRuntime(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            boolean r5 = r4.c(r5)
            if (r5 != 0) goto L99
            com.tencent.mm.plugin.appbrand.k6 r5 = r7.T1()
            kotlin.jvm.internal.o.f(r5, r6)
            boolean r4 = r4.b(r5)
            if (r4 == 0) goto L95
            goto L99
        L95:
            r3.invoke()
            goto Le0
        L99:
            com.tencent.mm.plugin.appbrand.k6 r7 = r7.T1()
            cb1.v r4 = r7.f70493y
            if (r4 == 0) goto Lb9
            r4.j()
            cb1.v r4 = r7.f70493y
            cb1.h r5 = r4.f21684b
            if (r5 == 0) goto Lb9
            cb1.h r4 = r4.c()
            r5 = 4
            r4.setVisibility(r5)
            java.lang.String r4 = "AppBrandCapsuleBarManager"
            java.lang.String r5 = "hideCapsuleBar"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r2)
        Lb9:
            com.tencent.mm.plugin.appbrand.widget.q r4 = r7.f70478r
            android.view.View r4 = r4.getRootView()
            r5 = 2131297337(0x7f090439, float:1.8212616E38)
            android.view.View r4 = r4.findViewById(r5)
            if (r4 != 0) goto Lca
            r4 = r2
            goto Ld5
        Lca:
            android.graphics.Bitmap r4 = com.tencent.mm.plugin.appbrand.page.ee.b(r4)
            cb1.v r7 = r7.f70493y
            if (r7 == 0) goto Ld5
            r7.i()
        Ld5:
            if (r4 == 0) goto Ldd
            com.tencent.mm.plugin.appbrand.complaint.c r7 = com.tencent.mm.plugin.appbrand.complaint.c.f72758a
            r7.a(r4, r0)
            goto Le0
        Ldd:
            r3.invoke()
        Le0:
            java.lang.String r7 = com.tencent.mm.plugin.webview.model.i5.a(r0)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "tryTakeScreenshot, localId:"
            r3.<init>(r4)
            r3.append(r7)
            java.lang.String r4 = ", imagePath:"
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.complaint.c.b(com.tencent.mm.plugin.appbrand.page.h7):java.lang.String");
    }

    public final void a(Bitmap bitmap, String str) throws Throwable {
        Bitmap bitmap2 = null;
        if (bitmap == null) {
            if (bitmap != null) {
                bitmap.toString();
                bitmap.recycle();
            }
            if (bitmap2 != null) {
                return;
            } else {
                return;
            }
        }
        try {
            try {
                if (!bitmap.isRecycled()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Bitmap bitmapN = x.N(bitmap, 640, 640, false, true);
                    try {
                        x.z0(bitmapN, 100, Bitmap.CompressFormat.JPEG, str, true);
                        m2.j("MicroMsg.AppBrandComplaintHelper", "tryTakeScreenshot, save bitmap to file:" + str + ", cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                        ((f) ((s) n0.c(s.class))).da(str);
                        bitmap2 = bitmapN;
                    } catch (Exception e16) {
                        e = e16;
                        bitmap2 = bitmapN;
                        m2.n("MicroMsg.AppBrandComplaintHelper", e, "tryTakeScreenshot, save bitmap to file fail", new Object[0]);
                        if (!bitmap.isRecycled()) {
                            bitmap.toString();
                            bitmap.recycle();
                        }
                        if (bitmap2 == null || bitmap2.isRecycled()) {
                            return;
                        }
                        bitmap2.toString();
                        bitmap2.recycle();
                    } catch (Throwable th6) {
                        th = th6;
                        bitmap2 = bitmapN;
                        if (!bitmap.isRecycled()) {
                            bitmap.toString();
                            bitmap.recycle();
                        }
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            bitmap2.toString();
                            bitmap2.recycle();
                        }
                        throw th;
                    }
                }
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.toString();
                    bitmap.recycle();
                }
                if (bitmap2 != null || bitmap2.isRecycled()) {
                    return;
                }
            } catch (Exception e17) {
                e = e17;
            }
        } catch (Throwable th7) {
            th = th7;
        }
        bitmap2.toString();
        bitmap2.recycle();
    }
}
