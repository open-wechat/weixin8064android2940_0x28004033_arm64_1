package com.tencent.mm.plugin.game.luggage.page;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class r0 implements ValueCallback {

    /* renamed from: a */
    public final /* synthetic */ long f131518a;

    /* renamed from: b */
    public final /* synthetic */ x0 f131519b;

    public r0(x0 x0Var, long j16) {
        this.f131519b = x0Var;
        this.f131518a = j16;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        m2.j("MicroMsg.GameWebPage", "execute game_performance.js costtime:%d", Long.valueOf(System.currentTimeMillis() - this.f131518a));
        this.f131519b.M.post(new q0(this));
    }
}
