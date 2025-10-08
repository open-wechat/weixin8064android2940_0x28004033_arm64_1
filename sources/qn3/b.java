package qn3;

/* loaded from: classes4.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f338219d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f338220e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f338221f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f338222g;

    public b(long j16, String str, di5.p pVar, di5.l lVar) {
        this.f338219d = j16;
        this.f338220e = str;
        this.f338221f = pVar;
        this.f338222g = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r11 = this;
            oh5.g r0 = qn3.d.f338224a
            java.lang.String r0 = r11.f338220e
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L11
            int r3 = r0.length()
            if (r3 != 0) goto Lf
            goto L11
        Lf:
            r3 = r2
            goto L12
        L11:
            r3 = r1
        L12:
            long r4 = r11.f338219d
            r6 = 0
            java.lang.String r7 = "MicroMsg.BizImageOCRManager"
            if (r3 != 0) goto L64
            boolean r3 = com.tencent.mm.vfs.w6.k(r0)
            if (r3 == 0) goto L64
            java.lang.Class<ne0.e> r3 = ne0.e.class
            bv4.m r3 = bv4.n0.c(r3)
            ne0.e r3 = (ne0.e) r3
            java.lang.String[] r8 = new java.lang.String[r1]
            java.lang.String r9 = ""
            if (r0 != 0) goto L2f
            r10 = r9
            goto L30
        L2f:
            r10 = r0
        L30:
            r8[r2] = r10
            java.util.ArrayList r8 = ph5.c0.d(r8)
            bl4.w r3 = (bl4.w) r3
            java.util.ArrayList r3 = r3.ga(r8)
            java.lang.Object r8 = ph5.n0.X(r3)
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            if (r8 == 0) goto L4d
            int r8 = r8.length()
            if (r8 != 0) goto L4b
            goto L4d
        L4b:
            r8 = r2
            goto L4e
        L4d:
            r8 = r1
        L4e:
            if (r8 != 0) goto L69
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            java.lang.Object r3 = ph5.n0.X(r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L5d
            goto L5e
        L5d:
            r9 = r3
        L5e:
            di5.p r3 = r11.f338221f
            r3.invoke(r2, r9)
            goto L6a
        L64:
            java.lang.String r1 = "doLocalOCRInner imagePath invalid"
            com.tencent.mm.sdk.platformtools.m2.e(r7, r1, r6)
        L69:
            r1 = r2
        L6a:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "doLocalOCR request: "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r3 = ", imagePath: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = ", success: "
            r2.append(r0)
            r2.append(r1)
            java.lang.String r0 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r0, r6)
            if (r1 != 0) goto L96
            java.lang.Long r0 = java.lang.Long.valueOf(r4)
            di5.l r1 = r11.f338222g
            r1.invoke(r0)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qn3.b.run():void");
    }
}
