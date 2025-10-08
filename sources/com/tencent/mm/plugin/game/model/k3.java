package com.tencent.mm.plugin.game.model;

import android.os.Bundle;
import com.tencent.mm.autogen.events.NotifyGameWebviewOperationEvent;

/* loaded from: classes6.dex */
public class k3 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NotifyGameWebviewOperationEvent f131919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NotifyGameWebviewOperationListener f131920e;

    public k3(NotifyGameWebviewOperationListener notifyGameWebviewOperationListener, NotifyGameWebviewOperationEvent notifyGameWebviewOperationEvent) {
        this.f131920e = notifyGameWebviewOperationListener;
        this.f131919d = notifyGameWebviewOperationEvent;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "preload complete. total time:%d", Long.valueOf(System.currentTimeMillis() - NotifyGameWebviewOperationListener.f131752g));
        if (bundle == null) {
            return;
        }
        this.f131920e.h(this.f131919d, bundle);
    }
}
