package ke5;

import he5.z;

/* loaded from: classes15.dex */
public final class f extends e {

    /* renamed from: b, reason: collision with root package name */
    public final h f288966b;

    /* renamed from: c, reason: collision with root package name */
    public final c f288967c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f288968d;

    /* renamed from: e, reason: collision with root package name */
    public int f288969e;

    /* renamed from: f, reason: collision with root package name */
    public int f288970f;

    /* renamed from: g, reason: collision with root package name */
    public int f288971g;

    /* renamed from: h, reason: collision with root package name */
    public long f288972h;

    /* renamed from: i, reason: collision with root package name */
    public int f288973i;

    /* renamed from: j, reason: collision with root package name */
    public int f288974j;

    /* renamed from: k, reason: collision with root package name */
    public int f288975k;

    /* renamed from: l, reason: collision with root package name */
    public int f288976l;

    /* renamed from: m, reason: collision with root package name */
    public int f288977m;

    /* renamed from: n, reason: collision with root package name */
    public int f288978n;

    /* renamed from: o, reason: collision with root package name */
    public int f288979o;

    /* renamed from: p, reason: collision with root package name */
    public int f288980p;

    /* renamed from: q, reason: collision with root package name */
    public int f288981q;

    /* renamed from: r, reason: collision with root package name */
    public int[] f288982r;

    /* renamed from: s, reason: collision with root package name */
    public int[] f288983s;

    /* renamed from: t, reason: collision with root package name */
    public int f288984t;

    /* renamed from: u, reason: collision with root package name */
    public int f288985u;

    /* renamed from: v, reason: collision with root package name */
    public Object f288986v;

    /* renamed from: w, reason: collision with root package name */
    public int f288987w;

    public f(h hVar, c cVar) {
        super(null);
        this.f288969e = 0;
        this.f288970f = 0;
        this.f288971g = 0;
        this.f288972h = 0L;
        this.f288973i = 0;
        this.f288974j = 0;
        this.f288975k = 0;
        this.f288976l = 0;
        this.f288977m = 0;
        this.f288978n = 0;
        this.f288979o = 0;
        this.f288980p = 0;
        this.f288981q = 0;
        this.f288982r = null;
        this.f288983s = null;
        this.f288984t = 0;
        this.f288985u = 0;
        this.f288986v = null;
        this.f288987w = 0;
        this.f288966b = hVar;
        this.f288967c = cVar;
        this.f288968d = cVar != null;
    }

    @Override // ke5.e
    public void a(int i16, int i17, Object obj, int i18, int i19) {
        this.f288969e = i17;
        this.f288986v = obj;
        this.f288987w = i18;
        this.f288985u = i19;
        this.f288973i = 0;
        this.f288974j = 0;
        this.f288975k = 0;
        this.f288976l = 0;
        this.f288977m = 0;
        this.f288978n = 0;
        this.f288979o = 0;
        this.f288980p = 0;
        b.c(this.f288966b, this);
    }

    @Override // ke5.e
    public void b(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28, int i29, int i36, int i37) {
        this.f288969e = i17;
        this.f288970f = i18;
        this.f288971g = i26;
        this.f288972h = j16;
        this.f288973i = 5;
        this.f288974j = i27;
        this.f288975k = i28;
        this.f288976l = i29;
        this.f288977m = i36;
        this.f288978n = i37;
        this.f288979o = 0;
        this.f288980p = 0;
        b.c(this.f288966b, this);
    }

    @Override // ke5.e
    public void c(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28, int i29, int i36) {
        this.f288969e = i17;
        this.f288970f = i18;
        this.f288971g = i26;
        this.f288972h = j16;
        this.f288973i = 4;
        this.f288974j = i27;
        this.f288975k = i28;
        this.f288976l = i29;
        this.f288977m = i36;
        this.f288978n = 0;
        this.f288979o = 0;
        this.f288980p = 0;
        b.c(this.f288966b, this);
    }

    @Override // ke5.e
    public void d(int i16, int i17, int i18, int i19, int i26, int[] iArr) {
        this.f288969e = i17;
        this.f288970f = i18;
        this.f288981q = i26;
        this.f288973i = iArr.length;
        this.f288974j = 0;
        this.f288975k = 0;
        this.f288976l = iArr.length > 0 ? iArr[0] : 0;
        this.f288977m = iArr.length > 1 ? iArr[1] : 0;
        this.f288978n = iArr.length > 2 ? iArr[2] : 0;
        this.f288979o = iArr.length > 3 ? iArr[3] : 0;
        this.f288980p = iArr.length > 4 ? iArr[4] : 0;
        b.c(this.f288966b, this);
    }

    @Override // ke5.e
    public void e(int i16, int i17, int i18, int i19, int i26, int i27, int i28) {
        this.f288969e = i17;
        this.f288970f = i18;
        this.f288973i = i27;
        this.f288974j = 0;
        this.f288975k = 0;
        this.f288976l = i26;
        this.f288977m = 0;
        this.f288978n = 0;
        this.f288979o = 0;
        this.f288980p = 0;
        this.f288981q = i28;
        b.c(this.f288966b, this);
    }

    @Override // ke5.e
    public void f(int i16, int i17, int i18, int i19, int i26, long j16, int i27) {
        boolean z16 = this.f288968d;
        if (z16) {
            i26 = this.f288967c.m(i26);
        }
        if (i17 == 26) {
            if (z16) {
                if (i18 > 65535) {
                    i17 = 27;
                }
            } else if (i18 > 65535) {
                throw new z("string index out of bound: " + le5.a.d(i18) + ", perhaps you need to enable force jumbo mode.");
            }
        }
        this.f288969e = i17;
        this.f288970f = i18;
        this.f288971g = i26;
        this.f288972h = j16;
        this.f288973i = 1;
        this.f288974j = i27;
        this.f288975k = 0;
        this.f288976l = 0;
        this.f288977m = 0;
        this.f288978n = 0;
        this.f288979o = 0;
        this.f288980p = 0;
        b.c(this.f288966b, this);
    }

    @Override // ke5.e
    public void g(int i16, int i17, int i18, int[] iArr) {
        this.f288969e = i17;
        this.f288984t = i18;
        if (this.f288968d) {
            this.f288983s = new int[iArr.length];
            for (int i19 = 0; i19 < iArr.length; i19++) {
                this.f288983s[i19] = this.f288967c.m(iArr[i19]);
            }
        } else {
            this.f288983s = iArr;
        }
        this.f288973i = 0;
        this.f288974j = 0;
        this.f288975k = 0;
        this.f288976l = 0;
        this.f288977m = 0;
        this.f288978n = 0;
        this.f288979o = 0;
        this.f288980p = 0;
        b.c(this.f288966b, this);
    }

    @Override // ke5.e
    public void h(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28) {
        this.f288969e = i17;
        this.f288970f = i18;
        this.f288971g = i26;
        this.f288972h = j16;
        this.f288973i = i28;
        this.f288974j = i27;
        this.f288975k = 0;
        this.f288976l = 0;
        this.f288977m = 0;
        this.f288978n = 0;
        this.f288979o = 0;
        this.f288980p = 0;
        b.c(this.f288966b, this);
    }

    @Override // ke5.e
    public void i(int i16, int i17, int[] iArr, int[] iArr2) {
        this.f288969e = i17;
        this.f288982r = iArr;
        if (this.f288968d) {
            this.f288983s = new int[iArr2.length];
            for (int i18 = 0; i18 < iArr2.length; i18++) {
                this.f288983s[i18] = this.f288967c.m(iArr2[i18]);
            }
        } else {
            this.f288983s = iArr2;
        }
        this.f288973i = 0;
        this.f288974j = 0;
        this.f288975k = 0;
        this.f288976l = 0;
        this.f288977m = 0;
        this.f288978n = 0;
        this.f288979o = 0;
        this.f288980p = 0;
        b.c(this.f288966b, this);
    }

    @Override // ke5.e
    public void j(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28, int i29) {
        this.f288969e = i17;
        this.f288970f = i18;
        this.f288971g = i26;
        this.f288972h = j16;
        this.f288973i = 3;
        this.f288974j = i27;
        this.f288975k = i28;
        this.f288976l = i29;
        this.f288977m = 0;
        this.f288978n = 0;
        this.f288979o = 0;
        this.f288980p = 0;
        b.c(this.f288966b, this);
    }

    @Override // ke5.e
    public void k(int i16, int i17, int i18, int i19, int i26, long j16, int i27, int i28) {
        if (this.f288968d) {
            i26 = this.f288967c.m(i26);
        }
        this.f288969e = i17;
        this.f288970f = i18;
        this.f288971g = i26;
        this.f288972h = j16;
        this.f288973i = 2;
        this.f288974j = i27;
        this.f288975k = i28;
        this.f288976l = 0;
        this.f288977m = 0;
        this.f288978n = 0;
        this.f288979o = 0;
        this.f288980p = 0;
        b.c(this.f288966b, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    @Override // ke5.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(int r4, int r5, int r6, int r7, int r8, long r9) {
        /*
            r3 = this;
            boolean r4 = r3.f288968d
            ke5.h r7 = r3.f288966b
            if (r4 == 0) goto L2b
            ke5.c r4 = r3.f288967c
            int r8 = r4.m(r8)
            r4 = 40
            r0 = 42
            r1 = 41
            if (r5 == r4) goto L20
            if (r5 == r1) goto L17
            goto L2b
        L17:
            int r4 = r7.f288961b
            int r4 = r8 - r4
            short r1 = (short) r4
            if (r4 == r1) goto L2b
        L1e:
            r5 = r0
            goto L2b
        L20:
            int r4 = r7.f288961b
            int r4 = r8 - r4
            byte r2 = (byte) r4
            if (r4 == r2) goto L2b
            short r5 = (short) r4
            if (r4 != r5) goto L1e
            r5 = r1
        L2b:
            r3.f288969e = r5
            r3.f288970f = r6
            r3.f288971g = r8
            r3.f288972h = r9
            r4 = 0
            r3.f288973i = r4
            r3.f288974j = r4
            r3.f288975k = r4
            r3.f288976l = r4
            r3.f288977m = r4
            r3.f288978n = r4
            r3.f288979o = r4
            r3.f288980p = r4
            ke5.b.c(r7, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ke5.f.l(int, int, int, int, int, long):void");
    }
}
