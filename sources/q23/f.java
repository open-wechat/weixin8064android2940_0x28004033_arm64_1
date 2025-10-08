package q23;

/* loaded from: classes8.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332588d;

    public f(b1 b1Var) {
        this.f332588d = b1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ea  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r11 = this;
            q23.b1 r0 = r11.f332588d
            r0.getClass()
            com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJniParams r1 = new com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJniParams
            r1.<init>()
            java.lang.Class<yr.n3> r2 = yr.n3.class
            bv4.m r2 = bv4.n0.c(r2)
            yr.n3 r2 = (yr.n3) r2
            xr.k r2 = (xr.k) r2
            r2.getClass()
            java.lang.String r2 = com.tencent.mm.plugin.appbrand.jsruntime.d2.a()
            r1.wasmCachePath = r2
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            r3 = 1
            if (r2 != 0) goto L2c
            java.lang.String r2 = r1.wasmCachePath
            java.lang.String r2 = com.tencent.mm.vfs.w6.i(r2, r3)
            r1.wasmCachePath = r2
        L2c:
            b43.g0 r2 = b43.g0.f11874a
            r2.getClass()
            android.content.SharedPreferences r2 = com.tencent.mm.sdk.platformtools.a3.l()
            java.lang.String r4 = "enable"
            java.lang.String r5 = "disable"
            r6 = 0
            java.lang.String r7 = "MBServerUtil"
            r8 = -2
            if (r2 == 0) goto L59
            android.content.SharedPreferences r2 = com.tencent.mm.sdk.platformtools.a3.l()
            java.lang.String r9 = "appbrand_wasm_opt"
            int r2 = r2.getInt(r9, r8)
            if (r2 == r8) goto L59
            java.lang.Object[] r3 = new java.lang.Object[r3]
            if (r2 == 0) goto L50
            goto L51
        L50:
            r4 = r5
        L51:
            r3[r6] = r4
            java.lang.String r4 = "[mb] wasm opt force %s by cmd"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r4, r3)
            goto L78
        L59:
            java.lang.Class<iw1.e0> r2 = iw1.e0.class
            bv4.m r2 = bv4.n0.c(r2)
            iw1.e0 r2 = (iw1.e0) r2
            iw1.d0 r9 = iw1.d0.clicfg_magic_emoji_wasm_opt_state
            oy1.e r2 = (oy1.e) r2
            int r2 = r2.sa(r9, r8)
            if (r2 == r8) goto L79
            java.lang.Object[] r3 = new java.lang.Object[r3]
            if (r2 == 0) goto L70
            goto L71
        L70:
            r4 = r5
        L71:
            r3[r6] = r4
            java.lang.String r4 = "[mb] wasm opt force %s by abtest"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r4, r3)
        L78:
            r8 = r2
        L79:
            r1.wasmOptState = r8
            boolean r2 = r0.E()
            r1.enableInspector = r2
            com.tencent.mm.plugin.magicbrush.MBBuildConfig r2 = r0.f332561i
            if (r2 == 0) goto Lea
            boolean r2 = r2.f139133m
            r1.enableBindingJsContextInterface = r2
            com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni r2 = r0.f332569t
            r2.notifyCreate(r1)
            oh5.g r1 = r0.f332570u
            r2 = r1
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            com.tencent.mm.appbrand.commonjni.buffer.BufferURLManager r2 = (com.tencent.mm.appbrand.commonjni.buffer.BufferURLManager) r2
            s23.a r3 = r0.F()
            s23.g r3 = (s23.g) r3
            long r3 = r3.Q()
            s23.a r5 = r0.F()
            s23.g r5 = (s23.g) r5
            long r5 = r5.L()
            r2.a(r3, r5)
            s23.a r2 = r0.F()
            b43.b r3 = new b43.b
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            com.tencent.mm.appbrand.commonjni.buffer.BufferURLManager r1 = (com.tencent.mm.appbrand.commonjni.buffer.BufferURLManager) r1
            r3.<init>(r1)
            s23.g r2 = (s23.g) r2
            r2.D(r3)
            com.tencent.mm.appbrand.commonjni.AppBrandCommonBindingJni r4 = r0.f332569t
            s23.a r1 = r0.F()
            s23.g r1 = (s23.g) r1
            long r5 = r1.Q()
            s23.a r1 = r0.F()
            s23.g r1 = (s23.g) r1
            long r7 = r1.L()
            s23.a r0 = r0.F()
            s23.g r0 = (s23.g) r0
            long r9 = r0.B()
            r4.notifyBindTo(r5, r7, r9)
            return
        Lea:
            java.lang.String r0 = "config"
            kotlin.jvm.internal.o.o(r0)
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q23.f.run():void");
    }
}
