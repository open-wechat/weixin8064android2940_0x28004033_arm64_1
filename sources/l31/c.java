package l31;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f295512d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f295513e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f295514f;

    public c(e eVar, int i16, String str) {
        this.f295514f = eVar;
        this.f295512d = i16;
        this.f295513e = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r9 = this;
            java.lang.String r0 = "MicroMsg.WAGameCanvasSecurityGuard"
            l31.e r1 = r9.f295514f
            r2 = 0
            boolean r3 = r1.d()     // Catch: java.lang.Throwable -> L6e
            r4 = 0
            if (r3 != 0) goto L12
            java.lang.String r1 = "hy: game extension is null. stop"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r4)     // Catch: java.lang.Throwable -> L6e
            return
        L12:
            wq4.q17 r3 = r1.f295515a
            if (r3 == 0) goto Lc5
            boolean r5 = r3.f407927d     // Catch: java.lang.Throwable -> L6e
            if (r5 != 0) goto L1c
            goto Lc5
        L1c:
            java.lang.ref.WeakReference r5 = r1.f295516b     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r6 = r5.get()     // Catch: java.lang.Throwable -> L6e
            if (r6 == 0) goto L4d
            if (r3 == 0) goto L4d
            int r6 = r3.f407930g     // Catch: java.lang.Throwable -> L6e
            if (r6 == 0) goto L4d
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L6e
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r5 = (com.tencent.mm.plugin.appbrand.AppBrandRuntime) r5     // Catch: java.lang.Throwable -> L6e
            android.app.Activity r5 = r5.U()     // Catch: java.lang.Throwable -> L6e
            int r5 = com.tencent.mm.sdk.platformtools.w4.i(r5)     // Catch: java.lang.Throwable -> L6e
            int r3 = r3.f407930g     // Catch: java.lang.Throwable -> L6e
            r6 = 3
            r7 = 1
            if (r3 == r7) goto L40
            if (r3 != r6) goto L43
        L40:
            if (r5 != 0) goto L43
            goto L4e
        L43:
            r8 = 2
            if (r3 == r8) goto L48
            if (r3 != r6) goto L4d
        L48:
            r3 = 10
            if (r5 != r3) goto L4d
            goto L4e
        L4d:
            r7 = r2
        L4e:
            if (r7 != 0) goto L56
            java.lang.String r1 = "hy: network not match!"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r4)     // Catch: java.lang.Throwable -> L6e
            return
        L56:
            int r3 = r9.f295512d     // Catch: java.lang.Throwable -> L6e
            if (r3 > 0) goto L96
            jd.g r3 = r1.c()     // Catch: java.lang.Throwable -> L6e
            jd.o r3 = (jd.o) r3     // Catch: java.lang.Throwable -> L6e
            android.graphics.Bitmap r5 = r3.f279272p     // Catch: java.lang.Throwable -> L6e
            java.lang.String r6 = "hy: getCanvasSecurityGuardBitmap"
            java.lang.String r7 = "Luggage.Game.WAGamePageViewRenderer"
            if (r5 == 0) goto L70
            com.tencent.mm.sdk.platformtools.m2.j(r7, r6, r4)     // Catch: java.lang.Throwable -> L6e
            android.graphics.Bitmap r3 = r3.f279272p     // Catch: java.lang.Throwable -> L6e
            goto L71
        L6e:
            r1 = move-exception
            goto Lcb
        L70:
            r3 = r4
        L71:
            if (r3 == 0) goto L83
            jd.g r3 = r1.c()     // Catch: java.lang.Throwable -> L6e
            jd.o r3 = (jd.o) r3     // Catch: java.lang.Throwable -> L6e
            android.graphics.Bitmap r5 = r3.f279272p     // Catch: java.lang.Throwable -> L6e
            if (r5 == 0) goto Lb6
            com.tencent.mm.sdk.platformtools.m2.j(r7, r6, r4)     // Catch: java.lang.Throwable -> L6e
            android.graphics.Bitmap r3 = r3.f279272p     // Catch: java.lang.Throwable -> L6e
            goto Lb7
        L83:
            jd.g r3 = r1.c()     // Catch: java.lang.Throwable -> L6e
            jd.o r3 = (jd.o) r3     // Catch: java.lang.Throwable -> L6e
            com.tencent.magicbrush.ui.MagicBrushView r3 = r3.f279266g     // Catch: java.lang.Throwable -> L6e
            com.tencent.magicbrush.MagicBrush r3 = r3.getMagicBrush()     // Catch: java.lang.Throwable -> L6e
            fg.b r3 = r3.f30030n     // Catch: java.lang.Throwable -> L6e
            android.graphics.Bitmap r3 = r3.d()     // Catch: java.lang.Throwable -> L6e
            goto Lb7
        L96:
            com.tencent.mm.plugin.appbrand.page.h7 r3 = r1.b()     // Catch: java.lang.Throwable -> L6e
            c81.r1 r3 = r3.f2()     // Catch: java.lang.Throwable -> L6e
            if (r3 == 0) goto Lb1
            com.tencent.mm.plugin.appbrand.page.h7 r3 = r1.b()     // Catch: java.lang.Throwable -> L6e
            c81.r1 r3 = r3.f2()     // Catch: java.lang.Throwable -> L6e
            com.tencent.mm.ui.widget.MMWebView r3 = r3.getWebView()     // Catch: java.lang.Throwable -> L6e
            android.graphics.Bitmap r3 = r3.getBitmap()     // Catch: java.lang.Throwable -> L6e
            goto Lb7
        Lb1:
            java.lang.String r3 = "hy: current html webview is null!!"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r4)     // Catch: java.lang.Throwable -> L6e
        Lb6:
            r3 = r4
        Lb7:
            if (r3 == 0) goto Lbf
            java.lang.String r4 = r9.f295513e     // Catch: java.lang.Throwable -> L6e
            l31.e.a(r1, r4, r3)     // Catch: java.lang.Throwable -> L6e
            goto Ld2
        Lbf:
            java.lang.String r1 = "hy: current screen capture is null!!"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r4)     // Catch: java.lang.Throwable -> L6e
            goto Ld2
        Lc5:
            java.lang.String r1 = "hy: no server config or should not do sample!"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r4)     // Catch: java.lang.Throwable -> L6e
            return
        Lcb:
            java.lang.String r3 = "hy: exception when trigger event"
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r0, r1, r3, r2)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l31.c.run():void");
    }
}
