package com.tencent.mm.splash;

import com.tencent.mm.legacy.app.WeChatSplashStartup;
import com.tencent.mm.legacy.app.w0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class r implements w {
    public void a(v vVar) throws SecurityException, IllegalArgumentException {
        m2.j("MicroMsg.SplashInit", "do one more thing", null);
        if (!t.f183199c || vVar == null) {
            return;
        }
        WeChatSplashStartup weChatSplashStartup = (WeChatSplashStartup) t.f183198b;
        if (!weChatSplashStartup.f64489c) {
            weChatSplashStartup.a(vVar);
            return;
        }
        w0 w0Var = weChatSplashStartup.f64491e;
        w0Var.c();
        w0Var.f64528a = vVar;
        if (w0Var.f64529b) {
            vVar.b();
            w0Var.f64529b = false;
        }
        if (w0Var.f64530c) {
            w0Var.f64528a.a();
        }
    }
}
