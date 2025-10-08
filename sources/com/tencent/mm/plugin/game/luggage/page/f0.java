package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f131471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f131472e;

    public f0(x0 x0Var, int i16) {
        this.f131472e = x0Var;
        this.f131471d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = String.format("javascript:(function(){ window.wgclient = window.wgclient || {}; window.wgclient.__currentFontSize__= %d; })()", Integer.valueOf(this.f131471d));
        m2.j("MicroMsg.GameWebPage", "initFontSize, fontSize:%s", str);
        this.f131472e.o(str, null);
    }
}
