package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f131537d;

    public y(z zVar, String str) {
        this.f131537d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.GameWebCoreImpl", this.f131537d, null);
    }
}
