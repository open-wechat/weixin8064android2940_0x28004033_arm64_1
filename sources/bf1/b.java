package bf1;

/* loaded from: classes8.dex */
public final class b extends w81.a {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003c  */
    @Override // w81.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public m71.d a(int r4, int r5) {
        /*
            r3 = this;
            r0 = -10000(0xffffffffffffd8f0, float:NaN)
            if (r0 < r4) goto L42
            int r0 = r4 + (-10000)
            r1 = -10001(0xffffffffffffd8ef, float:NaN)
            if (r0 == r1) goto L3f
            r1 = 1200(0x4b0, float:1.682E-42)
            if (r0 == r1) goto L3c
            r1 = 1300(0x514, float:1.822E-42)
            if (r0 == r1) goto L39
            r1 = 1210(0x4ba, float:1.696E-42)
            if (r0 == r1) goto L36
            r1 = 1211(0x4bb, float:1.697E-42)
            if (r0 == r1) goto L3c
            r1 = 1220(0x4c4, float:1.71E-42)
            if (r0 == r1) goto L36
            r1 = 1221(0x4c5, float:1.711E-42)
            if (r0 == r1) goto L3c
            r1 = 1230(0x4ce, float:1.724E-42)
            if (r0 == r1) goto L36
            r1 = 1231(0x4cf, float:1.725E-42)
            if (r0 == r1) goto L3c
            switch(r0) {
                case 1100: goto L33;
                case 1101: goto L30;
                case 1102: goto L33;
                case 1103: goto L33;
                default: goto L2d;
            }
        L2d:
            m71.d r0 = m71.d.f302980o
            goto L46
        L30:
            m71.d r0 = m71.d.f302973e
            goto L46
        L33:
            m71.d r0 = m71.d.f302974f
            goto L46
        L36:
            m71.d r0 = m71.d.f302977i
            goto L46
        L39:
            m71.d r0 = m71.d.f302978m
            goto L46
        L3c:
            m71.d r0 = m71.d.f302976h
            goto L46
        L3f:
            m71.d r0 = m71.d.f302979n
            goto L46
        L42:
            m71.d r0 = super.a(r4, r5)
        L46:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "fromErrorInfo, errorWhat: "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = ", errorExtra: "
            r1.append(r4)
            r1.append(r5)
            java.lang.String r4 = ", errorType: "
            r1.append(r4)
            r1.append(r0)
            java.lang.String r4 = r1.toString()
            r5 = 0
            java.lang.String r1 = "MicroMsg.SameLayer.AppBrandVideoProfileReport"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bf1.b.a(int, int):m71.d");
    }

    @Override // w81.a
    public boolean b(m71.e eVar) {
        return eVar != null && 3 == eVar.getPlayerType();
    }
}
