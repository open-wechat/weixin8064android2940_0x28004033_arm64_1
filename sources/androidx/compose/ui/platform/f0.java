package androidx.compose.ui.platform;

/* loaded from: classes12.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y3 f6240d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f6241e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(y3 y3Var, x xVar) {
        super(0);
        this.f6240d = y3Var;
        this.f6241e = xVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r17 = this;
            r0 = r17
            androidx.compose.ui.platform.y3 r1 = r0.f6240d
            u2.i r2 = r1.f6519h
            u2.i r3 = r1.f6520i
            java.lang.Float r4 = r1.f6517f
            java.lang.Float r5 = r1.f6518g
            r6 = 0
            if (r2 == 0) goto L23
            if (r4 == 0) goto L23
            di5.a r7 = r2.f369047a
            java.lang.Object r7 = r7.invoke()
            java.lang.Number r7 = (java.lang.Number) r7
            float r7 = r7.floatValue()
            float r4 = r4.floatValue()
            float r7 = r7 - r4
            goto L24
        L23:
            r7 = r6
        L24:
            if (r3 == 0) goto L3a
            if (r5 == 0) goto L3a
            di5.a r4 = r3.f369047a
            java.lang.Object r4 = r4.invoke()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r5 = r5.floatValue()
            float r4 = r4 - r5
            goto L3b
        L3a:
            r4 = r6
        L3b:
            int r5 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            r8 = 0
            r9 = 1
            if (r5 != 0) goto L43
            r5 = r9
            goto L44
        L43:
            r5 = r8
        L44:
            if (r5 == 0) goto L4d
            int r5 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r5 != 0) goto L4b
            r8 = r9
        L4b:
            if (r8 != 0) goto Lbe
        L4d:
            androidx.compose.ui.platform.x r5 = r0.f6241e
            int r6 = r1.f6515d
            int r6 = r5.p(r6)
            androidx.compose.ui.platform.x r10 = r0.f6241e
            r12 = 2048(0x800, float:2.87E-42)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            r14 = 0
            r15 = 8
            r16 = 0
            r11 = r6
            androidx.compose.ui.platform.x.s(r10, r11, r12, r13, r14, r15, r16)
            r8 = 4096(0x1000, float:5.74E-42)
            android.view.accessibility.AccessibilityEvent r6 = r5.c(r6, r8)
            if (r2 == 0) goto L8e
            di5.a r8 = r2.f369047a
            java.lang.Object r8 = r8.invoke()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            int r8 = (int) r8
            r6.setScrollX(r8)
            di5.a r8 = r2.f369048b
            java.lang.Object r8 = r8.invoke()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            int r8 = (int) r8
            r6.setMaxScrollX(r8)
        L8e:
            if (r3 == 0) goto Lb0
            di5.a r8 = r3.f369047a
            java.lang.Object r8 = r8.invoke()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            int r8 = (int) r8
            r6.setScrollY(r8)
            di5.a r8 = r3.f369048b
            java.lang.Object r8 = r8.invoke()
            java.lang.Number r8 = (java.lang.Number) r8
            float r8 = r8.floatValue()
            int r8 = (int) r8
            r6.setMaxScrollY(r8)
        Lb0:
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 28
            if (r8 < r9) goto Lbb
            int r7 = (int) r7
            int r4 = (int) r4
            androidx.compose.ui.platform.a0.a(r6, r7, r4)
        Lbb:
            r5.q(r6)
        Lbe:
            if (r2 == 0) goto Lca
            di5.a r2 = r2.f369047a
            java.lang.Object r2 = r2.invoke()
            java.lang.Float r2 = (java.lang.Float) r2
            r1.f6517f = r2
        Lca:
            if (r3 == 0) goto Ld6
            di5.a r2 = r3.f369047a
            java.lang.Object r2 = r2.invoke()
            java.lang.Float r2 = (java.lang.Float) r2
            r1.f6518g = r2
        Ld6:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.f0.invoke():java.lang.Object");
    }
}
