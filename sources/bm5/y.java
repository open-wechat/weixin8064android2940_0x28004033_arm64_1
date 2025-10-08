package bm5;

/* loaded from: classes14.dex */
public final class y implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public final k f17089d;

    /* renamed from: e, reason: collision with root package name */
    public c0 f17090e;

    /* renamed from: f, reason: collision with root package name */
    public int f17091f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f17092g;

    /* renamed from: h, reason: collision with root package name */
    public long f17093h;

    /* renamed from: i, reason: collision with root package name */
    public final m f17094i;

    public y(m upstream) {
        kotlin.jvm.internal.o.g(upstream, "upstream");
        this.f17094i = upstream;
        k buffer = upstream.getBuffer();
        this.f17089d = buffer;
        c0 c0Var = buffer.f17065d;
        this.f17090e = c0Var;
        this.f17091f = c0Var != null ? c0Var.f17030b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f17092g = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    @Override // bm5.h0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long f0(bm5.k r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            kotlin.jvm.internal.o.g(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r2 < 0) goto Lf
            r5 = r4
            goto L10
        Lf:
            r5 = r3
        L10:
            if (r5 == 0) goto L81
            boolean r5 = r8.f17092g
            r5 = r5 ^ r4
            if (r5 == 0) goto L75
            bm5.c0 r5 = r8.f17090e
            bm5.k r6 = r8.f17089d
            if (r5 == 0) goto L2a
            bm5.c0 r7 = r6.f17065d
            if (r5 != r7) goto L2b
            int r5 = r8.f17091f
            kotlin.jvm.internal.o.d(r7)
            int r7 = r7.f17030b
            if (r5 != r7) goto L2b
        L2a:
            r3 = r4
        L2b:
            if (r3 == 0) goto L69
            if (r2 != 0) goto L30
            return r0
        L30:
            long r0 = r8.f17093h
            r2 = 1
            long r0 = r0 + r2
            bm5.m r2 = r8.f17094i
            boolean r0 = r2.d(r0)
            if (r0 != 0) goto L40
            r9 = -1
            return r9
        L40:
            bm5.c0 r0 = r8.f17090e
            if (r0 != 0) goto L51
            bm5.c0 r0 = r6.f17065d
            if (r0 == 0) goto L51
            r8.f17090e = r0
            kotlin.jvm.internal.o.d(r0)
            int r0 = r0.f17030b
            r8.f17091f = r0
        L51:
            long r0 = r6.f17066e
            long r2 = r8.f17093h
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            bm5.k r2 = r8.f17089d
            long r4 = r8.f17093h
            r3 = r9
            r6 = r10
            r2.b(r3, r4, r6)
            long r0 = r8.f17093h
            long r0 = r0 + r10
            r8.f17093h = r0
            return r10
        L69:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L75:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L81:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "byteCount < 0: "
            r9.<init>(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: bm5.y.f0(bm5.k, long):long");
    }

    @Override // bm5.h0
    public j0 h() {
        return this.f17094i.h();
    }
}
