package com.tencent.mm.plugin.multitask;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class m1 extends com.tencent.mm.app.k2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f141661d;

    public m1(p1 p1Var) {
        this.f141661d = p1Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        p1 p1Var = this.f141661d;
        m2.j(p1Var.f141668d, "onAppBackground", null);
        m0.d(p1Var.ma(), null, null, 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    @Override // com.tencent.mm.app.l2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAppForeground(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.o.g(r5, r0)
            com.tencent.mm.plugin.multitask.p1 r5 = r4.f141661d
            java.lang.String r0 = r5.f141668d
            java.lang.String r1 = "onAppForeground"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            java.lang.ref.WeakReference r0 = com.tencent.mm.app.x.k()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            if (r0 != 0) goto L2e
        L1e:
            com.tencent.mm.app.x r0 = com.tencent.mm.app.x.INSTANCE
            java.lang.ref.WeakReference r0 = r0.j()
            if (r0 == 0) goto L2d
            java.lang.Object r0 = r0.get()
            android.app.Activity r0 = (android.app.Activity) r0
            goto L2e
        L2d:
            r0 = r2
        L2e:
            if (r0 == 0) goto L3e
            java.lang.Class<w50.i> r1 = w50.i.class
            bv4.m r1 = bv4.n0.c(r1)
            w50.i r1 = (w50.i) r1
            w50.j r1 = (w50.j) r1
            r93.c r2 = r1.da(r0)
        L3e:
            r0 = 0
            if (r2 == 0) goto L4a
            r1 = r2
            com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC r1 = (com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC) r1
            boolean r1 = r1.f141787u
            r3 = 1
            if (r1 != r3) goto L4a
            goto L4b
        L4a:
            r3 = r0
        L4b:
            if (r3 == 0) goto L5c
            com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC r2 = (com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC) r2
            boolean r1 = r2.B3()
            if (r1 == 0) goto L5c
            com.tencent.mm.plugin.multitask.m0 r5 = r5.ma()
            r5.g(r0, r0)
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.multitask.m1.onAppForeground(java.lang.String):void");
    }
}
