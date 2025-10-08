package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class ij implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ kotlin.jvm.internal.h0 f104411a;

    /* renamed from: b */
    public final /* synthetic */ FinderSharePostUI f104412b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f104413c;

    public ij(kotlin.jvm.internal.h0 h0Var, FinderSharePostUI finderSharePostUI, di5.l lVar) {
        this.f104411a = h0Var;
        this.f104412b = finderSharePostUI;
        this.f104413c = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    @Override // a65.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call(java.lang.Object r12) {
        /*
            r11 = this;
            com.tencent.mm.modelbase.f r12 = (com.tencent.mm.modelbase.f) r12
            int r0 = r12.f66520a
            com.tencent.mm.plugin.finder.feed.ui.FinderSharePostUI r1 = r11.f104412b
            kotlin.jvm.internal.h0 r2 = r11.f104411a
            r3 = 0
            if (r0 != 0) goto L27
            int r0 = r12.f66521b
            if (r0 != 0) goto L27
            com.tencent.mm.protobuf.f r12 = r12.f66523d
            wq4.nl2 r12 = (wq4.nl2) r12
            if (r12 == 0) goto L23
            r0 = 2
            java.util.LinkedList r12 = r12.getList(r0)
            if (r12 == 0) goto L23
            java.lang.Object r12 = ph5.n0.X(r12)
            wq4.sw0 r12 = (wq4.sw0) r12
            goto L24
        L23:
            r12 = r3
        L24:
            r2.f292782d = r12
            goto L5b
        L27:
            com.tencent.mm.plugin.report.service.g0 r4 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r5 = 1253(0x4e5, double:6.19E-321)
            r7 = 71
            r9 = 1
            r4.B(r5, r7, r9)
            java.lang.String r0 = r1.f103800q
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "errorType = "
            r4.<init>(r5)
            int r5 = r12.f66520a
            r4.append(r5)
            java.lang.String r5 = " errorCode = "
            r4.append(r5)
            int r5 = r12.f66521b
            r4.append(r5)
            java.lang.String r5 = "  errorMsg = "
            r4.append(r5)
            java.lang.String r12 = r12.f66522c
            r4.append(r12)
            java.lang.String r12 = r4.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r12, r3)
        L5b:
            java.lang.String r12 = r1.f103800q
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "eventInfo = "
            r0.<init>(r1)
            java.lang.Object r1 = r2.f292782d
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r12, r0, r3)
            java.lang.Object r12 = r2.f292782d
            wq4.sw0 r12 = (wq4.sw0) r12
            if (r12 == 0) goto L80
            r0 = 12
            int r12 = r12.getInteger(r0)
            r0 = 1
            if (r12 != r0) goto L80
            goto L81
        L80:
            r0 = 0
        L81:
            di5.l r12 = r11.f104413c
            if (r0 == 0) goto L94
            com.tencent.mm.plugin.report.service.g0 r4 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r5 = 1253(0x4e5, double:6.19E-321)
            r7 = 72
            r9 = 1
            r4.B(r5, r7, r9)
            r12.invoke(r3)
            goto L99
        L94:
            java.lang.Object r0 = r2.f292782d
            r12.invoke(r0)
        L99:
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.ij.call(java.lang.Object):java.lang.Object");
    }
}
