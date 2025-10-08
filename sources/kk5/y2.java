package kk5;

/* loaded from: classes14.dex */
public class y2 extends x {

    /* renamed from: e, reason: collision with root package name */
    public final String f291231e;

    public y2(String str) {
        this.f291231e = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void I0(int r9) {
        /*
            r0 = 4
            r1 = 1
            if (r9 == r1) goto L9
            if (r9 == r0) goto L9
            java.lang.String r2 = "Argument for @NotNull parameter '%s' of %s.%s must not be null"
            goto Lb
        L9:
            java.lang.String r2 = "@NotNull method %s.%s must not return null"
        Lb:
            r3 = 3
            r4 = 2
            if (r9 == r1) goto L13
            if (r9 == r0) goto L13
            r5 = r3
            goto L14
        L13:
            r5 = r4
        L14:
            java.lang.Object[] r5 = new java.lang.Object[r5]
            java.lang.String r6 = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType"
            r7 = 0
            if (r9 == r1) goto L30
            if (r9 == r4) goto L2b
            if (r9 == r3) goto L26
            if (r9 == r0) goto L30
            java.lang.String r8 = "newAttributes"
            r5[r7] = r8
            goto L32
        L26:
            java.lang.String r8 = "kotlinTypeRefiner"
            r5[r7] = r8
            goto L32
        L2b:
            java.lang.String r8 = "delegate"
            r5[r7] = r8
            goto L32
        L30:
            r5[r7] = r6
        L32:
            java.lang.String r7 = "refine"
            if (r9 == r1) goto L3e
            if (r9 == r0) goto L3b
            r5[r1] = r6
            goto L42
        L3b:
            r5[r1] = r7
            goto L42
        L3e:
            java.lang.String r6 = "toString"
            r5[r1] = r6
        L42:
            if (r9 == r1) goto L56
            if (r9 == r4) goto L52
            if (r9 == r3) goto L4f
            if (r9 == r0) goto L56
            java.lang.String r3 = "replaceAttributes"
            r5[r4] = r3
            goto L56
        L4f:
            r5[r4] = r7
            goto L56
        L52:
            java.lang.String r3 = "replaceDelegate"
            r5[r4] = r3
        L56:
            java.lang.String r2 = java.lang.String.format(r2, r5)
            if (r9 == r1) goto L64
            if (r9 == r0) goto L64
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            r9.<init>(r2)
            goto L69
        L64:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r2)
        L69:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kk5.y2.I0(int):void");
    }

    @Override // kk5.z0, kk5.c3
    public /* bridge */ /* synthetic */ c3 A0(boolean z16) {
        A0(z16);
        throw null;
    }

    @Override // kk5.x, kk5.c3
    /* renamed from: B0 */
    public c3 y0(lk5.l lVar) {
        if (lVar != null) {
            return this;
        }
        I0(3);
        throw null;
    }

    @Override // kk5.z0, kk5.c3
    public /* bridge */ /* synthetic */ c3 C0(r1 r1Var) {
        C0(r1Var);
        throw null;
    }

    @Override // kk5.z0
    /* renamed from: D0 */
    public z0 A0(boolean z16) {
        throw new IllegalStateException(this.f291231e);
    }

    @Override // kk5.z0
    /* renamed from: E0 */
    public z0 C0(r1 r1Var) {
        if (r1Var != null) {
            throw new IllegalStateException(this.f291231e);
        }
        I0(0);
        throw null;
    }

    @Override // kk5.x
    public z0 F0() {
        throw new IllegalStateException(this.f291231e);
    }

    @Override // kk5.x
    /* renamed from: G0 */
    public z0 y0(lk5.l lVar) {
        if (lVar != null) {
            return this;
        }
        I0(3);
        throw null;
    }

    @Override // kk5.x
    public x H0(z0 z0Var) {
        if (z0Var != null) {
            throw new IllegalStateException(this.f291231e);
        }
        I0(2);
        throw null;
    }

    @Override // kk5.z0
    public String toString() {
        String str = this.f291231e;
        if (str != null) {
            return str;
        }
        I0(1);
        throw null;
    }

    @Override // kk5.x, kk5.o0
    public o0 y0(lk5.l lVar) {
        if (lVar != null) {
            return this;
        }
        I0(3);
        throw null;
    }
}
