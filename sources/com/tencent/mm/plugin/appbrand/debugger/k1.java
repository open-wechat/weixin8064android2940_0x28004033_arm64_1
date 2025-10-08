package com.tencent.mm.plugin.appbrand.debugger;

import android.view.View;

/* loaded from: classes8.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f73355d;

    public k1(l1 l1Var) {
        this.f73355d = l1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l1 l1Var = this.f73355d;
        if (l1Var.f73357e.getParent() instanceof View) {
            View view = (View) l1Var.f73357e.getParent();
            l1Var.f73357e.f73162d = view.getMeasuredWidth();
            l1Var.f73357e.f73163e = view.getMeasuredHeight();
            RemoteDebugMoveView remoteDebugMoveView = l1Var.f73357e;
            float fMax = Math.max(0.0f, Math.min(remoteDebugMoveView.f73162d - remoteDebugMoveView.getWidth(), l1Var.f73357e.getX()));
            RemoteDebugMoveView remoteDebugMoveView2 = l1Var.f73357e;
            float fMax2 = Math.max(0.0f, Math.min(remoteDebugMoveView2.f73163e - remoteDebugMoveView2.getHeight(), l1Var.f73357e.getY()));
            l1Var.f73357e.setX(fMax);
            l1Var.f73357e.setY(fMax2);
            l1Var.f73357e.requestLayout();
        }
    }
}
