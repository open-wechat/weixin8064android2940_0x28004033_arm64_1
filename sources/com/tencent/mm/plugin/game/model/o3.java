package com.tencent.mm.plugin.game.model;

import android.content.Context;
import com.tencent.mm.autogen.events.NotifyGameWebviewOperationEvent;

/* loaded from: classes6.dex */
public class o3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f131960d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ NotifyGameWebviewOperationEvent f131961e;

    public o3(NotifyGameWebviewOperationListener notifyGameWebviewOperationListener, Context context, NotifyGameWebviewOperationEvent notifyGameWebviewOperationEvent) {
        this.f131960d = context;
        this.f131961e = notifyGameWebviewOperationEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        oq4.l.j(this.f131960d, "webview", ".ui.tools.WebViewUI", this.f131961e.f51888g.f213678c, null);
    }
}
