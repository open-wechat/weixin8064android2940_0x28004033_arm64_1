package com.tencent.mm.plugin.game.chatroom.ui;

import java.util.TimerTask;
import zc1.k0;

/* loaded from: classes9.dex */
public final class b extends TimerTask {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f130428d;

    public b(c cVar) {
        this.f130428d = cVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        k0.b(new a(this.f130428d));
    }
}
