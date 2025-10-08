package lt4;

/* loaded from: classes4.dex */
public final class f extends z0 {

    /* renamed from: c, reason: collision with root package name */
    public final String f300479c;

    /* renamed from: d, reason: collision with root package name */
    public final String f300480d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String table, String str, String[] strArr) {
        super("", strArr);
        kotlin.jvm.internal.o.g(table, "table");
        this.f300479c = table;
        this.f300480d = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    @Override // lt4.z0, lt4.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String c() {
        /*
            r3 = this;
            java.lang.String r0 = r3.f300480d
            if (r0 == 0) goto L21
            boolean r1 = wk5.n0.K(r0)
            r1 = r1 ^ 1
            if (r1 == 0) goto Le
            r1 = r0
            goto Lf
        Le:
            r1 = 0
        Lf:
            if (r1 == 0) goto L21
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = " WHERE "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            if (r0 != 0) goto L23
        L21:
            java.lang.String r0 = ""
        L23:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DELETE FROM "
            r1.<init>(r2)
            java.lang.String r2 = r3.f300479c
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: lt4.f.c():java.lang.String");
    }

    public final int f(ht4.i0 i0Var) {
        if (i0Var != null) {
            return i0Var.delete(this.f300479c, this.f300480d, this.f300525b);
        }
        return -1;
    }
}
