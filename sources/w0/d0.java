package w0;

/* loaded from: classes12.dex */
public abstract class d0 {
    /* JADX WARN: Removed duplicated region for block: B:62:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(y0.o r3, j1.u2 r4, j1.o r5, int r6) {
        /*
            java.lang.String r0 = "interactionSource"
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.String r0 = "pressedInteraction"
            kotlin.jvm.internal.o.g(r4, r0)
            java.lang.Object r0 = j1.e1.f275590a
            j1.y0 r5 = (j1.y0) r5
            r0 = 1761107222(0x68f85d16, float:9.382912E24)
            r5.V(r0)
            r0 = r6 & 14
            if (r0 != 0) goto L23
            boolean r0 = r5.e(r3)
            if (r0 == 0) goto L20
            r0 = 4
            goto L21
        L20:
            r0 = 2
        L21:
            r0 = r0 | r6
            goto L24
        L23:
            r0 = r6
        L24:
            r1 = r6 & 112(0x70, float:1.57E-43)
            if (r1 != 0) goto L34
            boolean r1 = r5.e(r4)
            if (r1 == 0) goto L31
            r1 = 32
            goto L33
        L31:
            r1 = 16
        L33:
            r0 = r0 | r1
        L34:
            r1 = r0 & 91
            r2 = 18
            if (r1 != r2) goto L45
            boolean r1 = r5.v()
            if (r1 != 0) goto L41
            goto L45
        L41:
            r5.O()
            goto L73
        L45:
            r1 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r5.U(r1)
            boolean r1 = r5.e(r4)
            boolean r2 = r5.e(r3)
            r1 = r1 | r2
            java.lang.Object r2 = r5.y()
            if (r1 != 0) goto L60
            int r1 = j1.o.f275753a
            java.lang.Object r1 = j1.n.f275719a
            if (r2 != r1) goto L68
        L60:
            w0.o r2 = new w0.o
            r2.<init>(r4, r3)
            r5.g0(r2)
        L68:
            r1 = 0
            r5.o(r1)
            di5.l r2 = (di5.l) r2
            r0 = r0 & 14
            j1.c2.a(r3, r2, r5, r0)
        L73:
            j1.e4 r5 = r5.q()
            if (r5 != 0) goto L7a
            goto L83
        L7a:
            w0.p r0 = new w0.p
            r0.<init>(r3, r4, r6)
            j1.k3 r5 = (j1.k3) r5
            r5.f275697d = r0
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: w0.d0.a(y0.o, j1.u2, j1.o, int):void");
    }

    public static final v1.t b(v1.t clickable, y0.o interactionSource, r1 r1Var, boolean z16, String str, u2.h hVar, di5.a onClick) {
        kotlin.jvm.internal.o.g(clickable, "$this$clickable");
        kotlin.jvm.internal.o.g(interactionSource, "interactionSource");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        boolean z17 = androidx.compose.ui.platform.f3.f6243a;
        return v1.m.a(clickable, androidx.compose.ui.platform.e3.f6234d, new w(onClick, z16, interactionSource, r1Var, str, hVar));
    }

    public static /* synthetic */ v1.t c(v1.t tVar, y0.o oVar, r1 r1Var, boolean z16, String str, u2.h hVar, di5.a aVar, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        return b(tVar, oVar, r1Var, z16, (i16 & 8) != 0 ? null : str, (i16 & 16) != 0 ? null : hVar, aVar);
    }

    public static v1.t d(v1.t clickable, boolean z16, String str, u2.h hVar, di5.a onClick, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        if ((i16 & 2) != 0) {
            str = null;
        }
        if ((i16 & 4) != 0) {
            hVar = null;
        }
        kotlin.jvm.internal.o.g(clickable, "$this$clickable");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        boolean z17 = androidx.compose.ui.platform.f3.f6243a;
        return v1.m.a(clickable, androidx.compose.ui.platform.e3.f6234d, new q(z16, str, hVar, onClick));
    }
}
