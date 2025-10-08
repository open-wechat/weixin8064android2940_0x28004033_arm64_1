package com.tencent.mm.legacy.app;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f64492d;

    public b0(k0 k0Var) {
        this.f64492d = k0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.WeChatSplashStartup", "Replay pending messages.", null);
        this.f64492d.f64503a.b();
    }
}
