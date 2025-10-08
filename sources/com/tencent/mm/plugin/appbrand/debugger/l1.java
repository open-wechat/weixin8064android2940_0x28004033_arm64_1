package com.tencent.mm.plugin.appbrand.debugger;

import android.view.ViewTreeObserver;

/* loaded from: classes8.dex */
public class l1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public int f73356d = 0;

    /* renamed from: e */
    public final /* synthetic */ RemoteDebugMoveView f73357e;

    public l1(RemoteDebugMoveView remoteDebugMoveView) {
        this.f73357e = remoteDebugMoveView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        int i16 = this.f73356d + 1;
        this.f73356d = i16;
        if (i16 < 2) {
            return;
        }
        RemoteDebugMoveView remoteDebugMoveView = this.f73357e;
        remoteDebugMoveView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        remoteDebugMoveView.post(new k1(this));
    }
}
