package ai5;

import java.io.File;

/* loaded from: classes14.dex */
public final class i extends f {

    /* renamed from: b */
    public boolean f3712b;

    /* renamed from: c */
    public File[] f3713c;

    /* renamed from: d */
    public int f3714d;

    /* renamed from: e */
    public final /* synthetic */ j f3715e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, File rootDir) {
        super(rootDir);
        kotlin.jvm.internal.o.g(rootDir, "rootDir");
        this.f3715e = jVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x003e, code lost:
    
        if (r0.length == 0) goto L48;
     */
    @Override // ai5.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.io.File a() {
        /*
            r5 = this;
            boolean r0 = r5.f3712b
            java.io.File r1 = r5.f3718a
            ai5.j r2 = r5.f3715e
            if (r0 != 0) goto L11
            ai5.l r0 = r2.f3717g
            r0.getClass()
            r0 = 1
            r5.f3712b = r0
            return r1
        L11:
            java.io.File[] r0 = r5.f3713c
            r3 = 0
            if (r0 == 0) goto L25
            int r4 = r5.f3714d
            kotlin.jvm.internal.o.d(r0)
            int r0 = r0.length
            if (r4 >= r0) goto L1f
            goto L25
        L1f:
            ai5.l r0 = r2.f3717g
            r0.getClass()
            return r3
        L25:
            java.io.File[] r0 = r5.f3713c
            if (r0 != 0) goto L46
            java.io.File[] r0 = r1.listFiles()
            r5.f3713c = r0
            if (r0 != 0) goto L36
            ai5.l r0 = r2.f3717g
            r0.getClass()
        L36:
            java.io.File[] r0 = r5.f3713c
            if (r0 == 0) goto L40
            kotlin.jvm.internal.o.d(r0)
            int r0 = r0.length
            if (r0 != 0) goto L46
        L40:
            ai5.l r0 = r2.f3717g
            r0.getClass()
            return r3
        L46:
            java.io.File[] r0 = r5.f3713c
            kotlin.jvm.internal.o.d(r0)
            int r1 = r5.f3714d
            int r2 = r1 + 1
            r5.f3714d = r2
            r0 = r0[r1]
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ai5.i.a():java.io.File");
    }
}
