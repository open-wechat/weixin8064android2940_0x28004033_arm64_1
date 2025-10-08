package com.tencent.mm.plugin.game.model;

import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131937d;

    public m3(NotifyGameWebviewOperationListener notifyGameWebviewOperationListener, String str) {
        this.f131937d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Set set = NotifyGameWebviewOperationListener.f131755m;
        String str = this.f131937d;
        if (((HashSet) set).contains(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "preload webcore, time out", null);
            ((HashSet) set).remove(str);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(939L, 3L, 1L);
        }
    }
}
