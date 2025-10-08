package com.tencent.mm.plugin.appbrand.debugger;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes8.dex */
public class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemoteDebugMoveView f73350d;

    public j1(RemoteDebugMoveView remoteDebugMoveView) {
        this.f73350d = remoteDebugMoveView;
    }

    @Override // java.lang.Runnable
    public void run() {
        RemoteDebugMoveView remoteDebugMoveView = this.f73350d;
        int i16 = remoteDebugMoveView.f73162d;
        int width = remoteDebugMoveView.getWidth();
        if (width <= 0) {
            width = is4.a.b(remoteDebugMoveView.getContext(), 200);
        }
        remoteDebugMoveView.setX(i16 - width);
        remoteDebugMoveView.setY((int) (is4.a.g(a3.f181960a) * 120.0f));
    }
}
