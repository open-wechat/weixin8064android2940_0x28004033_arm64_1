package o3;

/* loaded from: classes15.dex */
public class g {

    /* renamed from: b, reason: collision with root package name */
    public final i f316133b;

    /* renamed from: c, reason: collision with root package name */
    public final f f316134c;

    /* renamed from: d, reason: collision with root package name */
    public g f316135d;

    /* renamed from: i, reason: collision with root package name */
    public n3.j f316140i;

    /* renamed from: a, reason: collision with root package name */
    public final o f316132a = new o(this);

    /* renamed from: e, reason: collision with root package name */
    public int f316136e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f316137f = -1;

    /* renamed from: g, reason: collision with root package name */
    public e f316138g = e.NONE;

    /* renamed from: h, reason: collision with root package name */
    public int f316139h = 0;

    public g(i iVar, f fVar) {
        this.f316133b = iVar;
        this.f316134c = fVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:52:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(o3.g r9, int r10, int r11, o3.e r12, int r13, boolean r14) {
        /*
            r8 = this;
            r0 = 1
            r1 = 0
            if (r9 != 0) goto L14
            r9 = 0
            r8.f316135d = r9
            r8.f316136e = r1
            r9 = -1
            r8.f316137f = r9
            o3.e r9 = o3.e.NONE
            r8.f316138g = r9
            r9 = 2
            r8.f316139h = r9
            return r0
        L14:
            if (r14 != 0) goto L82
            o3.f r14 = o3.f.BASELINE
            o3.f r2 = r8.f316134c
            o3.i r3 = r9.f316133b
            o3.f r4 = r9.f316134c
            if (r4 != r2) goto L37
            if (r2 != r14) goto L7c
            int r14 = r3.Q
            if (r14 <= 0) goto L28
            r14 = r0
            goto L29
        L28:
            r14 = r1
        L29:
            if (r14 == 0) goto L7e
            o3.i r14 = r8.f316133b
            int r14 = r14.Q
            if (r14 <= 0) goto L33
            r14 = r0
            goto L34
        L33:
            r14 = r1
        L34:
            if (r14 != 0) goto L7c
            goto L7e
        L37:
            int r5 = r2.ordinal()
            o3.f r6 = o3.f.CENTER_Y
            o3.f r7 = o3.f.CENTER_X
            switch(r5) {
                case 0: goto L7e;
                case 1: goto L68;
                case 2: goto L53;
                case 3: goto L68;
                case 4: goto L53;
                case 5: goto L7e;
                case 6: goto L4c;
                case 7: goto L7e;
                case 8: goto L7e;
                default: goto L42;
            }
        L42:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            java.lang.String r10 = r2.name()
            r9.<init>(r10)
            throw r9
        L4c:
            if (r4 == r14) goto L7e
            if (r4 == r7) goto L7e
            if (r4 == r6) goto L7e
            goto L7c
        L53:
            o3.f r14 = o3.f.TOP
            if (r4 == r14) goto L5e
            o3.f r14 = o3.f.BOTTOM
            if (r4 != r14) goto L5c
            goto L5e
        L5c:
            r14 = r1
            goto L5f
        L5e:
            r14 = r0
        L5f:
            boolean r2 = r3 instanceof o3.l
            if (r2 == 0) goto L7f
            if (r14 != 0) goto L7c
            if (r4 != r6) goto L7e
            goto L7c
        L68:
            o3.f r14 = o3.f.LEFT
            if (r4 == r14) goto L73
            o3.f r14 = o3.f.RIGHT
            if (r4 != r14) goto L71
            goto L73
        L71:
            r14 = r1
            goto L74
        L73:
            r14 = r0
        L74:
            boolean r2 = r3 instanceof o3.l
            if (r2 == 0) goto L7f
            if (r14 != 0) goto L7c
            if (r4 != r7) goto L7e
        L7c:
            r14 = r0
            goto L7f
        L7e:
            r14 = r1
        L7f:
            if (r14 != 0) goto L82
            return r1
        L82:
            r8.f316135d = r9
            if (r10 <= 0) goto L89
            r8.f316136e = r10
            goto L8b
        L89:
            r8.f316136e = r1
        L8b:
            r8.f316137f = r11
            r8.f316138g = r12
            r8.f316139h = r13
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.g.a(o3.g, int, int, o3.e, int, boolean):boolean");
    }

    public int b() {
        g gVar;
        if (this.f316133b.Y == 8) {
            return 0;
        }
        int i16 = this.f316137f;
        return (i16 <= -1 || (gVar = this.f316135d) == null || gVar.f316133b.Y != 8) ? this.f316136e : i16;
    }

    public boolean c() {
        return this.f316135d != null;
    }

    public void d() {
        this.f316135d = null;
        this.f316136e = 0;
        this.f316137f = -1;
        this.f316138g = e.STRONG;
        this.f316139h = 0;
        this.f316132a.j();
    }

    public void e(n3.c cVar) {
        n3.j jVar = this.f316140i;
        if (jVar == null) {
            this.f316140i = new n3.j(n3.i.UNRESTRICTED, null);
        } else {
            jVar.c();
        }
    }

    public String toString() {
        return this.f316133b.Z + ":" + this.f316134c.toString();
    }
}
