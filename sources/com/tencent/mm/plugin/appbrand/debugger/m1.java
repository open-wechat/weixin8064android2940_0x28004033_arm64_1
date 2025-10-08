package com.tencent.mm.plugin.appbrand.debugger;

/* loaded from: classes8.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemoteDebugMoveView f73377d;

    public m1(RemoteDebugMoveView remoteDebugMoveView) {
        this.f73377d = remoteDebugMoveView;
    }

    @Override // java.lang.Runnable
    public void run() {
        RemoteDebugMoveView remoteDebugMoveView = this.f73377d;
        if (remoteDebugMoveView.getY() + remoteDebugMoveView.getHeight() > remoteDebugMoveView.f73163e) {
            remoteDebugMoveView.setY(r2 - remoteDebugMoveView.getHeight());
        }
    }
}
