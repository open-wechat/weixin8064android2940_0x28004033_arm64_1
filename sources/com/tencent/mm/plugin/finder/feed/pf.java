package com.tencent.mm.plugin.finder.feed;

import android.view.View;

/* loaded from: classes3.dex */
public final class pf implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qf f102867d;

    public pf(qf qfVar) {
        this.f102867d = qfVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    @Override // android.view.View.OnAttachStateChangeListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onViewAttachedToWindow(android.view.View r4) {
        /*
            r3 = this;
            java.lang.String r0 = "v"
            kotlin.jvm.internal.o.g(r4, r0)
            com.tencent.mm.plugin.finder.feed.qf r4 = r3.f102867d
            kotlinx.coroutines.x0 r0 = r4.f102981v
            if (r0 == 0) goto L18
            r1 = 0
            if (r0 == 0) goto L16
            boolean r0 = kotlinx.coroutines.y0.h(r0)
            r2 = 1
            if (r0 != r2) goto L16
            r1 = r2
        L16:
            if (r1 != 0) goto L1e
        L18:
            kotlinx.coroutines.x0 r0 = kotlinx.coroutines.y0.b()
            r4.f102981v = r0
        L1e:
            com.tencent.mm.plugin.finder.feed.jf r0 = r4.f102969j
            boolean r1 = r0.L
            if (r1 == 0) goto L2c
            sd2.g r0 = r0.f101214p
            if (r0 == 0) goto L33
            r0.onAttach()
            goto L33
        L2c:
            wa2.p0 r0 = r0.c()
            r0.onAttach()
        L33:
            java.lang.String r4 = r4.h()
            r0 = 0
            java.lang.String r1 = "feedCoverScope onViewAttachedToWindow"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.pf.onViewAttachedToWindow(android.view.View):void");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        qf qfVar = this.f102867d;
        kotlinx.coroutines.x0 x0Var = qfVar.f102981v;
        if (x0Var != null) {
            kotlinx.coroutines.y0.c(x0Var, null);
        }
        qfVar.f102981v = null;
        jf jfVar = qfVar.f102969j;
        if (!jfVar.L) {
            jfVar.c().getClass();
        }
        com.tencent.mm.sdk.platformtools.m2.j(qfVar.h(), "feedCoverScope onViewDetachedFromWindow", null);
    }
}
