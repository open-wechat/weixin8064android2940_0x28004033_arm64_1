package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes8.dex */
public final class w0 implements com.tencent.mm.plugin.appbrand.widget.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final k6 f86000a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.widget.f0 f86001b;

    /* renamed from: c, reason: collision with root package name */
    public View.OnAttachStateChangeListener f86002c;

    public w0(k6 k6Var, com.tencent.mm.plugin.appbrand.widget.f0 f0Var, kotlin.jvm.internal.i iVar) {
        this.f86000a = k6Var;
        this.f86001b = f0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public com.tencent.mm.plugin.appbrand.widget.o0 getCurrentStatus() {
        return this.f86001b.getCurrentStatus();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public void m(int i16) {
        this.f86001b.m(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean n(android.view.MotionEvent r4) {
        /*
            r3 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.o.g(r4, r0)
            com.tencent.mm.plugin.appbrand.k6 r0 = r3.f86000a
            com.tencent.mm.plugin.appbrand.page.l5 r1 = r0.d0()
            r2 = 0
            if (r1 == 0) goto L24
            com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 r1 = r0.f79175w2
            boolean r1 = r1.z()
            if (r1 == 0) goto L24
            com.tencent.mm.plugin.appbrand.widget.q r0 = r0.f70478r
            if (r0 == 0) goto L1f
            boolean r0 = r0.isAttachedToWindow()
            goto L20
        L1f:
            r0 = r2
        L20:
            if (r0 == 0) goto L24
            r0 = 1
            goto L25
        L24:
            r0 = r2
        L25:
            if (r0 != 0) goto L28
            return r2
        L28:
            com.tencent.mm.plugin.appbrand.widget.f0 r0 = r3.f86001b
            boolean r4 = r0.n(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.w0.n(android.view.MotionEvent):boolean");
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public void o(int i16, int i17, int i18, int i19) {
        this.f86001b.o(i16, i17, i18, i19);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public boolean p(Animator.AnimatorListener listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        return this.f86001b.p(listener);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public void q(int i16, int i17) {
        this.f86001b.q(i16, i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public void r() {
        this.f86001b.r();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public void s(com.tencent.mm.plugin.appbrand.widget.c0 type, AnimatorListenerAdapter animatorListenerAdapter, boolean z16) {
        com.tencent.mm.plugin.appbrand.widget.q qVar;
        kotlin.jvm.internal.o.g(type, "type");
        k6 k6Var = this.f86000a;
        com.tencent.mm.plugin.appbrand.widget.q qVar2 = k6Var.f70478r;
        if (qVar2 != null ? qVar2.isAttachedToWindow() : false) {
            this.f86001b.s(type, animatorListenerAdapter, z16);
            return;
        }
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.f86002c;
        if (onAttachStateChangeListener != null && (qVar = k6Var.f70478r) != null) {
            qVar.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        }
        v0 v0Var = new v0(this, type, animatorListenerAdapter, z16);
        this.f86002c = v0Var;
        com.tencent.mm.plugin.appbrand.widget.q qVar3 = k6Var.f70478r;
        if (qVar3 != null) {
            qVar3.addOnAttachStateChangeListener(v0Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean t(android.view.MotionEvent r6) {
        /*
            r5 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.o.g(r6, r0)
            com.tencent.mm.plugin.appbrand.k6 r0 = r5.f86000a
            com.tencent.mm.plugin.appbrand.page.l5 r1 = r0.d0()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L25
            com.tencent.mm.plugin.appbrand.widget.halfscreen.j0 r1 = r0.f79175w2
            boolean r1 = r1.z()
            if (r1 == 0) goto L25
            com.tencent.mm.plugin.appbrand.widget.q r1 = r0.f70478r
            if (r1 == 0) goto L20
            boolean r1 = r1.isAttachedToWindow()
            goto L21
        L20:
            r1 = r3
        L21:
            if (r1 == 0) goto L25
            r1 = r2
            goto L26
        L25:
            r1 = r3
        L26:
            if (r1 != 0) goto L29
            return r3
        L29:
            com.tencent.mm.plugin.appbrand.page.l5 r1 = r0.d0()
            int r4 = r6.getAction()
            if (r4 != 0) goto L62
            int r4 = r1.getPageCount()
            if (r4 != r2) goto L62
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r4 = r0.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r4 = r4.D1
            boolean r4 = r4.c()
            if (r4 == 0) goto L59
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r0 = r0.a0()
            com.tencent.mm.plugin.appbrand.config.HalfScreenConfig r0 = r0.D1
            boolean r0 = r0.f72943n
            if (r0 == 0) goto L59
            com.tencent.mm.plugin.appbrand.page.u2 r0 = r1.getCurrentPage()
            if (r0 == 0) goto L62
            r0.setEnableGesture(r3)
            goto L62
        L59:
            com.tencent.mm.plugin.appbrand.page.u2 r0 = r1.getCurrentPage()
            if (r0 == 0) goto L62
            r0.setEnableGesture(r2)
        L62:
            com.tencent.mm.plugin.appbrand.widget.f0 r0 = r5.f86001b
            boolean r6 = r0.t(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.widget.halfscreen.w0.t(android.view.MotionEvent):boolean");
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public void u(com.tencent.mm.plugin.appbrand.widget.e0 e0Var) {
        this.f86001b.u(e0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.f0
    public void v(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27) {
        if (this.f86000a.a0().D1.c()) {
            this.f86001b.v(z16, z17, z18, z19, z26, z27);
        }
    }
}
