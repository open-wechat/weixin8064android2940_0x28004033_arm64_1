package vd4;

/* loaded from: classes13.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c0 f381132d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(c0 c0Var) {
        super(0);
        this.f381132d = c0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0077  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r7 = this;
            vd4.c0 r0 = r7.f381132d
            di5.a r0 = r0.f380998p
            if (r0 == 0) goto Lc
            java.lang.Object r0 = r0.invoke()
            oh5.f0 r0 = (oh5.f0) r0
        Lc:
            vd4.c0 r0 = r7.f381132d
            android.graphics.SurfaceTexture r1 = r0.f380988f
            if (r1 == 0) goto L7c
            boolean r2 = r0.f380993k
            if (r2 == 0) goto L18
            goto L7c
        L18:
            lm0.c r2 = r0.f380991i
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L24
            boolean r2 = r2.f298745d
            if (r2 != r3) goto L24
            r2 = r3
            goto L25
        L24:
            r2 = r4
        L25:
            r5 = 0
            java.lang.String r6 = "MicroMsg.PboSurfaceRender"
            if (r2 != 0) goto L77
            r2 = 26
            boolean r2 = eo.h.c(r2)
            if (r2 == 0) goto L41
            android.graphics.SurfaceTexture r2 = r0.f380988f
            if (r2 == 0) goto L3d
            boolean r2 = r2.isReleased()
            if (r2 != r3) goto L3d
            goto L3e
        L3d:
            r3 = r4
        L3e:
            if (r3 == 0) goto L41
            goto L77
        L41:
            r1.updateTexImage()     // Catch: java.lang.Exception -> L45
            goto L4e
        L45:
            r1 = move-exception
            java.lang.String r2 = "updateTexImage error"
            java.lang.Object[] r3 = new java.lang.Object[r4]
            com.tencent.mm.sdk.platformtools.m2.n(r6, r1, r2, r3)
        L4e:
            vd4.q1 r1 = r0.f380987e
            if (r1 == 0) goto L55
            r1.o()
        L55:
            boolean r1 = r0.f380990h
            if (r1 == 0) goto L7c
            java.util.ArrayList r1 = r0.f380996n
            java.util.Iterator r1 = r1.iterator()
        L5f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L7c
            java.lang.Object r2 = r1.next()
            di5.l r2 = (di5.l) r2
            vd4.q1 r3 = r0.f380987e
            if (r3 == 0) goto L72
            lm0.c r3 = r3.E
            goto L73
        L72:
            r3 = r5
        L73:
            r2.invoke(r3)
            goto L5f
        L77:
            java.lang.String r0 = "render external texture is released"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r0, r5)
        L7c:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: vd4.u.invoke():java.lang.Object");
    }
}
