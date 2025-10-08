package b3;

import j1.d5;

/* loaded from: classes12.dex */
public final class k implements g {

    /* renamed from: a, reason: collision with root package name */
    public final u f11469a;

    /* renamed from: b, reason: collision with root package name */
    public final x f11470b;

    /* renamed from: c, reason: collision with root package name */
    public final e0 f11471c;

    /* renamed from: d, reason: collision with root package name */
    public final o f11472d;

    /* renamed from: e, reason: collision with root package name */
    public final t f11473e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f11474f;

    public k(u platformFontLoader, x platformResolveInterceptor, e0 typefaceRequestCache, o fontListFontFamilyTypefaceAdapter, t platformFamilyTypefaceAdapter, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 2) != 0) {
            int i17 = x.f11492a;
            platformResolveInterceptor = w.f11491a;
        }
        typefaceRequestCache = (i16 & 4) != 0 ? l.f11475a : typefaceRequestCache;
        fontListFontFamilyTypefaceAdapter = (i16 & 8) != 0 ? new o(l.f11476b, null, 2, null) : fontListFontFamilyTypefaceAdapter;
        platformFamilyTypefaceAdapter = (i16 & 16) != 0 ? new t() : platformFamilyTypefaceAdapter;
        kotlin.jvm.internal.o.g(platformFontLoader, "platformFontLoader");
        kotlin.jvm.internal.o.g(platformResolveInterceptor, "platformResolveInterceptor");
        kotlin.jvm.internal.o.g(typefaceRequestCache, "typefaceRequestCache");
        kotlin.jvm.internal.o.g(fontListFontFamilyTypefaceAdapter, "fontListFontFamilyTypefaceAdapter");
        kotlin.jvm.internal.o.g(platformFamilyTypefaceAdapter, "platformFamilyTypefaceAdapter");
        this.f11469a = platformFontLoader;
        this.f11470b = platformResolveInterceptor;
        this.f11471c = typefaceRequestCache;
        this.f11472d = fontListFontFamilyTypefaceAdapter;
        this.f11473e = platformFamilyTypefaceAdapter;
        this.f11474f = new i(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final j1.d5 a(b3.c0 r6) {
        /*
            r5 = this;
            b3.e0 r0 = r5.f11471c
            b3.j r1 = new b3.j
            r1.<init>(r5, r6)
            r0.getClass()
            java.lang.String r2 = "typefaceRequest"
            kotlin.jvm.internal.o.g(r6, r2)
            e3.h r2 = r0.f11461a
            monitor-enter(r2)
            a3.b r3 = r0.f11462b     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r3 = r3.a(r6)     // Catch: java.lang.Throwable -> L5d
            b3.g0 r3 = (b3.g0) r3     // Catch: java.lang.Throwable -> L5d
            if (r3 == 0) goto L2c
            boolean r4 = r3.a()     // Catch: java.lang.Throwable -> L5d
            if (r4 == 0) goto L24
            monitor-exit(r2)
            goto L50
        L24:
            a3.b r3 = r0.f11462b     // Catch: java.lang.Throwable -> L5d
            java.lang.Object r3 = r3.c(r6)     // Catch: java.lang.Throwable -> L5d
            b3.g0 r3 = (b3.g0) r3     // Catch: java.lang.Throwable -> L5d
        L2c:
            monitor-exit(r2)
            b3.d0 r2 = new b3.d0     // Catch: java.lang.Exception -> L54
            r2.<init>(r0, r6)     // Catch: java.lang.Exception -> L54
            java.lang.Object r1 = r1.invoke(r2)     // Catch: java.lang.Exception -> L54
            r3 = r1
            b3.g0 r3 = (b3.g0) r3     // Catch: java.lang.Exception -> L54
            e3.h r1 = r0.f11461a
            monitor-enter(r1)
            a3.b r2 = r0.f11462b     // Catch: java.lang.Throwable -> L51
            java.lang.Object r2 = r2.a(r6)     // Catch: java.lang.Throwable -> L51
            if (r2 != 0) goto L4f
            boolean r2 = r3.a()     // Catch: java.lang.Throwable -> L51
            if (r2 == 0) goto L4f
            a3.b r0 = r0.f11462b     // Catch: java.lang.Throwable -> L51
            r0.b(r6, r3)     // Catch: java.lang.Throwable -> L51
        L4f:
            monitor-exit(r1)
        L50:
            return r3
        L51:
            r6 = move-exception
            monitor-exit(r1)
            throw r6
        L54:
            r6 = move-exception
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Could not load font"
            r0.<init>(r1, r6)
            throw r0
        L5d:
            r6 = move-exception
            monitor-exit(r2)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.k.a(b3.c0):j1.d5");
    }

    public d5 b(h hVar, r fontWeight, int i16, int i17) {
        kotlin.jvm.internal.o.g(fontWeight, "fontWeight");
        x xVar = this.f11470b;
        h hVarA = xVar.a(hVar);
        r rVarC = xVar.c(fontWeight);
        int iB = xVar.b(i16);
        int iD = xVar.d(i17);
        this.f11469a.getClass();
        return a(new c0(hVarA, rVarC, iB, iD, null, null));
    }
}
