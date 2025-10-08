package com.tencent.mm.plugin.appbrand.debugger;

import android.view.ViewGroup;

/* loaded from: classes8.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l2 f73210d;

    public b2(l2 l2Var) {
        this.f73210d = l2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l2 l2Var = this.f73210d;
        RemoteDebugMoveView remoteDebugMoveView = l2Var.f73360f;
        int width = l2Var.getWidth();
        int height = l2Var.getHeight();
        remoteDebugMoveView.getClass();
        remoteDebugMoveView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        remoteDebugMoveView.f73162d = width;
        remoteDebugMoveView.f73163e = height;
        remoteDebugMoveView.post(new j1(remoteDebugMoveView));
        l2Var.addView(l2Var.f73360f);
    }
}
