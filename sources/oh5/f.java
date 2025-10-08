package oh5;

/* loaded from: classes5.dex */
public final class f implements Comparable {

    /* renamed from: h, reason: collision with root package name */
    public static final f f319895h = new f(2, 0, 21);

    /* renamed from: d, reason: collision with root package name */
    public final int f319896d;

    /* renamed from: e, reason: collision with root package name */
    public final int f319897e;

    /* renamed from: f, reason: collision with root package name */
    public final int f319898f;

    /* renamed from: g, reason: collision with root package name */
    public final int f319899g;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public f(int r5, int r6, int r7) {
        /*
            r4 = this;
            r4.<init>()
            r4.f319896d = r5
            r4.f319897e = r6
            r4.f319898f = r7
            r0 = 256(0x100, float:3.59E-43)
            r1 = 1
            r2 = 0
            if (r5 < 0) goto L13
            if (r5 >= r0) goto L13
            r3 = r1
            goto L14
        L13:
            r3 = r2
        L14:
            if (r3 == 0) goto L29
            if (r6 < 0) goto L1c
            if (r6 >= r0) goto L1c
            r3 = r1
            goto L1d
        L1c:
            r3 = r2
        L1d:
            if (r3 == 0) goto L29
            if (r7 < 0) goto L25
            if (r7 >= r0) goto L25
            r0 = r1
            goto L26
        L25:
            r0 = r2
        L26:
            if (r0 == 0) goto L29
            goto L2a
        L29:
            r1 = r2
        L2a:
            if (r1 == 0) goto L35
            int r5 = r5 << 16
            int r6 = r6 << 8
            int r5 = r5 + r6
            int r5 = r5 + r7
            r4.f319899g = r5
            return
        L35:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Version components are out of range: "
            r0.<init>(r1)
            r0.append(r5)
            r5 = 46
            r0.append(r5)
            r0.append(r6)
            r0.append(r5)
            r0.append(r7)
            java.lang.String r5 = r0.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oh5.f.<init>(int, int, int):void");
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        f other = (f) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return this.f319899g - other.f319899g;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        f fVar = obj instanceof f ? (f) obj : null;
        return fVar != null && this.f319899g == fVar.f319899g;
    }

    public int hashCode() {
        return this.f319899g;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f319896d);
        sb6.append('.');
        sb6.append(this.f319897e);
        sb6.append('.');
        sb6.append(this.f319898f);
        return sb6.toString();
    }
}
