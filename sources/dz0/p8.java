package dz0;

/* loaded from: classes4.dex */
public final class p8 implements a74.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pp2.k4 f217326d;

    public p8(pp2.k4 k4Var) {
        this.f217326d = k4Var;
    }

    @Override // a74.a
    public boolean a(Object surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
        return false;
    }

    @Override // a74.a
    public void b(Object surface, int i16, int i17) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    @Override // a74.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.String r0 = "surface"
            kotlin.jvm.internal.o.g(r6, r0)
            boolean r0 = r6 instanceof android.graphics.SurfaceTexture
            r1 = 0
            if (r0 == 0) goto Lf
            r0 = r6
            android.graphics.SurfaceTexture r0 = (android.graphics.SurfaceTexture) r0
            goto L10
        Lf:
            r0 = r1
        L10:
            pp2.k4 r2 = r5.f217326d
            if (r0 == 0) goto L2d
            boolean r3 = r2 instanceof pp2.q6
            if (r3 == 0) goto L1c
            r3 = r2
            pp2.q6 r3 = (pp2.q6) r3
            goto L1d
        L1c:
            r3 = r1
        L1d:
            if (r3 == 0) goto L2a
            android.view.Surface r4 = new android.view.Surface
            r4.<init>(r0)
            r3.setRenderSurface(r4)
            oh5.f0 r0 = oh5.f0.f319900a
            goto L2b
        L2a:
            r0 = r1
        L2b:
            if (r0 != 0) goto L47
        L2d:
            boolean r0 = r6 instanceof android.view.SurfaceHolder
            if (r0 == 0) goto L34
            android.view.SurfaceHolder r6 = (android.view.SurfaceHolder) r6
            goto L35
        L34:
            r6 = r1
        L35:
            if (r6 == 0) goto L47
            boolean r0 = r2 instanceof pp2.q6
            if (r0 == 0) goto L3e
            r1 = r2
            pp2.q6 r1 = (pp2.q6) r1
        L3e:
            if (r1 == 0) goto L47
            android.view.Surface r6 = r6.getSurface()
            r1.setRenderSurface(r6)
        L47:
            up2.e r6 = up2.g.f374700a
            if (r6 == 0) goto L52
            long r0 = android.os.SystemClock.elapsedRealtime()
            r6.i(r0)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.p8.c(java.lang.Object):void");
    }

    @Override // a74.a
    public void d(Object surface) {
        kotlin.jvm.internal.o.g(surface, "surface");
    }
}
