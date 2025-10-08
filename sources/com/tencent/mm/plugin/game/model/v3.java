package com.tencent.mm.plugin.game.model;

import com.tencent.mm.autogen.events.NotifyGameWebviewOperationEvent;

/* loaded from: classes6.dex */
public class v3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final NotifyGameWebviewOperationEvent f132061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NotifyGameWebviewOperationListener f132062e;

    public v3(NotifyGameWebviewOperationListener notifyGameWebviewOperationListener, NotifyGameWebviewOperationEvent notifyGameWebviewOperationEvent) {
        this.f132062e = notifyGameWebviewOperationListener;
        this.f132061d = notifyGameWebviewOperationEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "time out, turn page", null);
        String str = NotifyGameWebviewOperationListener.f131753h;
        this.f132062e.h(this.f132061d, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(939L, 2L, 1L);
    }
}
