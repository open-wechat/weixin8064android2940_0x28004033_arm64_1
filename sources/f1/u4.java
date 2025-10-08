package f1;

/* loaded from: classes12.dex */
public final class u4 {

    /* renamed from: f, reason: collision with root package name */
    public static final s1.x f225321f = s1.b.a(s4.f225305d, t4.f225310d);

    /* renamed from: a, reason: collision with root package name */
    public final j1.u2 f225322a;

    /* renamed from: b, reason: collision with root package name */
    public final j1.u2 f225323b;

    /* renamed from: c, reason: collision with root package name */
    public z1.g f225324c;

    /* renamed from: d, reason: collision with root package name */
    public long f225325d;

    /* renamed from: e, reason: collision with root package name */
    public final j1.u2 f225326e;

    public u4(x0.y1 initialOrientation, float f16) {
        kotlin.jvm.internal.o.g(initialOrientation, "initialOrientation");
        this.f225322a = j1.r4.c(Float.valueOf(f16), null, 2, null);
        this.f225323b = j1.r4.c(Float.valueOf(0.0f), null, 2, null);
        this.f225324c = z1.g.f441012e;
        int i16 = w2.m1.f388579c;
        this.f225325d = w2.m1.f388578b;
        this.f225326e = j1.r4.b(initialOrientation, j1.g5.f275617a);
    }

    public final float a() {
        return ((Number) this.f225322a.getValue()).floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(x0.y1 r8, z1.g r9, int r10, int r11) {
        /*
            r7 = this;
            java.lang.String r0 = "orientation"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "cursorRect"
            kotlin.jvm.internal.o.g(r9, r0)
            int r11 = r11 - r10
            float r11 = (float) r11
            j1.u2 r0 = r7.f225323b
            java.lang.Float r1 = java.lang.Float.valueOf(r11)
            j1.p4 r0 = (j1.p4) r0
            r0.setValue(r1)
            z1.g r0 = r7.f225324c
            float r1 = r0.f441013a
            float r2 = r9.f441013a
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L25
            r1 = r3
            goto L26
        L25:
            r1 = r4
        L26:
            j1.u2 r5 = r7.f225322a
            float r6 = r9.f441014b
            if (r1 == 0) goto L37
            float r0 = r0.f441014b
            int r0 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r0 != 0) goto L34
            r0 = r3
            goto L35
        L34:
            r0 = r4
        L35:
            if (r0 != 0) goto L78
        L37:
            x0.y1 r0 = x0.y1.Vertical
            if (r8 != r0) goto L3c
            goto L3d
        L3c:
            r3 = r4
        L3d:
            if (r3 == 0) goto L40
            r2 = r6
        L40:
            if (r3 == 0) goto L45
            float r8 = r9.f441016d
            goto L47
        L45:
            float r8 = r9.f441015c
        L47:
            float r0 = r7.a()
            float r10 = (float) r10
            float r10 = r10 + r0
            int r1 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r1 >= 0) goto L62
            float r8 = r7.a()
            float r0 = r0 - r2
            float r8 = r8 - r0
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r10 = r5
            j1.p4 r10 = (j1.p4) r10
            r10.setValue(r8)
            goto L76
        L62:
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 <= 0) goto L76
            float r0 = r7.a()
            float r8 = r8 - r10
            float r0 = r0 + r8
            java.lang.Float r8 = java.lang.Float.valueOf(r0)
            r10 = r5
            j1.p4 r10 = (j1.p4) r10
            r10.setValue(r8)
        L76:
            r7.f225324c = r9
        L78:
            float r8 = r7.a()
            r9 = 0
            float r8 = ji5.p.e(r8, r9, r11)
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            j1.p4 r5 = (j1.p4) r5
            r5.setValue(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.u4.b(x0.y1, z1.g, int, int):void");
    }
}
