package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.media.AudioManager;

/* loaded from: classes.dex */
public final class i1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f131255d;

    /* renamed from: e */
    public final /* synthetic */ double f131256e;

    /* renamed from: f */
    public final /* synthetic */ j1 f131257f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131258g;

    public i1(Context context, double d16, j1 j1Var, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131255d = context;
        this.f131256e = d16;
        this.f131257f = j1Var;
        this.f131258g = q5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object systemService = this.f131255d.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        double d16 = this.f131256e;
        sn.a.c(audioManager, 3, (int) (streamMaxVolume * d16), 0);
        this.f131257f.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("handleDeviceInfo", "setVolume, maxVolume=" + streamMaxVolume + ", volume=" + d16, null);
        this.f131258g.a(null, null);
    }
}
