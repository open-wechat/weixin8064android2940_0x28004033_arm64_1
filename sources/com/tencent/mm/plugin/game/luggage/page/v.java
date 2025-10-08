package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f131526d;

    public v(b0 b0Var) {
        this.f131526d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (b0.f131455q1) {
            if (this.f131526d.getSettings().c()) {
                m2.j("MicroMsg.GameWebCoreImpl", "setBlockNetworkImage time out", null);
                this.f131526d.getSettings().q(false);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(949L, 0L, 1L);
            }
        }
    }
}
