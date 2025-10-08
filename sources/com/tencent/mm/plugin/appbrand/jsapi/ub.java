package com.tencent.mm.plugin.appbrand.jsapi;

/* loaded from: classes.dex */
public final class ub implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ vb f78574a;

    /* renamed from: b */
    public final /* synthetic */ c0 f78575b;

    /* renamed from: c */
    public final /* synthetic */ int f78576c;

    public ub(vb vbVar, c0 c0Var, int i16) {
        this.f78574a = vbVar;
        this.f78575b = c0Var;
        this.f78576c = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x002c  */
    @Override // ue.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(int r8, int r9, android.content.Intent r10) {
        /*
            r7 = this;
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.JsApiRequestSnsPayment"
            java.lang.String r2 = "on Activity result: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            com.tencent.mm.plugin.appbrand.jsapi.vb r0 = r7.f78574a
            int r1 = r0.f78601g
            r2 = 0
            if (r8 == r1) goto L17
            return r2
        L17:
            r8 = 1
            r1 = 0
            if (r10 == 0) goto L2c
            java.lang.String r3 = "ret"
            java.lang.String r3 = r10.getStringExtra(r3)
            if (r3 == 0) goto L2c
            r4 = -1
            if (r9 != r4) goto L28
            r9 = r8
            goto L29
        L28:
            r9 = r2
        L29:
            if (r9 == 0) goto L2c
            goto L2d
        L2c:
            r3 = r1
        L2d:
            java.lang.String r9 = "transaction_id"
            if (r10 == 0) goto L36
            java.lang.String r4 = r10.getStringExtra(r9)
            goto L37
        L36:
            r4 = r1
        L37:
            if (r3 != 0) goto L3c
            java.lang.String r5 = "fail"
            goto L3d
        L3c:
            r5 = r3
        L3d:
            if (r3 == 0) goto L42
            f51.d r3 = f51.f.f225946a
            goto L44
        L42:
            f51.d r3 = f51.f.f225949d
        L44:
            oh5.l r6 = new oh5.l
            r6.<init>(r9, r4)
            oh5.l[] r9 = new oh5.l[]{r6}
            java.util.HashMap r9 = ph5.c1.h(r9)
            java.lang.String r9 = r0.p(r5, r3, r9)
            int r0 = r7.f78576c
            com.tencent.mm.plugin.appbrand.jsapi.c0 r3 = r7.f78575b
            r3.a(r0, r9)
            com.tencent.mm.plugin.appbrand.AppBrandRuntime r9 = r3.getRuntime()
            if (r10 == 0) goto L6b
            java.lang.String r0 = "closeWindow"
            int r10 = r10.getIntExtra(r0, r2)
            if (r10 != r8) goto L6b
            r2 = r8
        L6b:
            if (r2 == 0) goto L6e
            r1 = r9
        L6e:
            if (r1 == 0) goto L73
            r1.n()
        L73:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.ub.a(int, int, android.content.Intent):boolean");
    }
}
