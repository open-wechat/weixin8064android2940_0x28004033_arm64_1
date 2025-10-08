package q23;

/* loaded from: classes8.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332627d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f332628e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f332629f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f332630g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f332631h;

    public o(b1 b1Var, di5.l lVar, boolean z16, int i16, int i17) {
        this.f332627d = b1Var;
        this.f332628e = lVar;
        this.f332629f = z16;
        this.f332630g = i16;
        this.f332631h = i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r6 = this;
            q23.b1 r0 = r6.f332627d
            boolean r1 = r6.f332629f
            int r2 = r6.f332630g
            int r3 = r6.f332631h
            monitor-enter(r0)
            r4 = 0
            if (r1 == 0) goto L1a
            com.tencent.magicbrush.MagicBrush r1 = r0.f332567r     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L2a
            fg.b r1 = r1.f30030n     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L2a
            r5 = 1
            android.graphics.Bitmap r1 = r1.a(r2, r3, r5)     // Catch: java.lang.Throwable -> L28
            goto L2b
        L1a:
            com.tencent.magicbrush.MagicBrush r1 = r0.f332567r     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L2a
            fg.b r1 = r1.f30030n     // Catch: java.lang.Throwable -> L28
            if (r1 == 0) goto L2a
            r5 = 0
            android.graphics.Bitmap r1 = r1.a(r2, r3, r5)     // Catch: java.lang.Throwable -> L28
            goto L2b
        L28:
            r1 = move-exception
            goto L3d
        L2a:
            r1 = r4
        L2b:
            monitor-exit(r0)
            if (r1 != 0) goto L37
            q23.b1 r0 = r6.f332627d
            java.lang.String r0 = r0.L
            java.lang.String r2 = "hy: can not capture using readPixels!!"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r4)
        L37:
            di5.l r0 = r6.f332628e
            r0.invoke(r1)
            return
        L3d:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q23.o.run():void");
    }
}
