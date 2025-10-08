package m3;

/* loaded from: classes14.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public Object f302099a;

    /* renamed from: b, reason: collision with root package name */
    public o f302100b;

    /* renamed from: c, reason: collision with root package name */
    public t f302101c = new t();

    /* renamed from: d, reason: collision with root package name */
    public boolean f302102d;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 1
            r5.f302102d = r0
            m3.o r1 = r5.f302100b
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L23
            m3.j r1 = r1.f302105e
            r1.getClass()
            if (r6 != 0) goto L12
            java.lang.Object r6 = m3.j.f302095m
        L12:
            m3.b r4 = m3.j.f302094i
            boolean r6 = r4.b(r1, r2, r6)
            if (r6 == 0) goto L1f
            m3.j.b(r1)
            r6 = r0
            goto L20
        L1f:
            r6 = r3
        L20:
            if (r6 == 0) goto L23
            goto L24
        L23:
            r0 = r3
        L24:
            if (r0 == 0) goto L2c
            r5.f302099a = r2
            r5.f302100b = r2
            r5.f302101c = r2
        L2c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.k.a(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(java.lang.Throwable r6) {
        /*
            r5 = this;
            r0 = 1
            r5.f302102d = r0
            m3.o r1 = r5.f302100b
            r2 = 0
            r3 = 0
            if (r1 == 0) goto L27
            m3.j r1 = r1.f302105e
            r1.getClass()
            m3.e r4 = new m3.e
            r6.getClass()
            r4.<init>(r6)
            m3.b r6 = m3.j.f302094i
            boolean r6 = r6.b(r1, r2, r4)
            if (r6 == 0) goto L23
            m3.j.b(r1)
            r6 = r0
            goto L24
        L23:
            r6 = r3
        L24:
            if (r6 == 0) goto L27
            goto L28
        L27:
            r0 = r3
        L28:
            if (r0 == 0) goto L30
            r5.f302099a = r2
            r5.f302100b = r2
            r5.f302101c = r2
        L30:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m3.k.b(java.lang.Throwable):boolean");
    }

    public void finalize() {
        t tVar;
        o oVar = this.f302100b;
        if (oVar != null && !oVar.isDone()) {
            l lVar = new l("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f302099a);
            j jVar = oVar.f302105e;
            jVar.getClass();
            if (j.f302094i.b(jVar, null, new e(lVar))) {
                j.b(jVar);
            }
        }
        if (this.f302102d || (tVar = this.f302101c) == null) {
            return;
        }
        tVar.i(null);
    }
}
