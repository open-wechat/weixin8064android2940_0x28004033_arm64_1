package com.tencent.mm.legacy.app;

import android.os.Handler;
import com.tencent.mm.app.WeChatSplashActivity;
import com.tencent.mm.app.WeChatSplashFallbackActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Field;
import java.util.Set;

/* loaded from: classes11.dex */
public class WeChatSplash {

    /* renamed from: a */
    public static vg0.c f64486a;

    public static void a() {
        com.tencent.mm.splash.j.d("MicroMsg.SplashInit", "applicationOnCreate", new Object[0]);
        if (com.tencent.mm.splash.j.f183167k) {
            try {
                if (!com.tencent.mm.splash.j.j()) {
                    com.tencent.mm.splash.j.d("WxSplash.Splash", "double check found problem!", new Object[0]);
                    Field field = com.tencent.mm.splash.q.f183194f;
                    com.tencent.mm.splash.q.f183193e.f183187f = (Handler.Callback) field.get(com.tencent.mm.splash.q.f183190b);
                    field.setAccessible(true);
                    field.set(com.tencent.mm.splash.q.f183190b, com.tencent.mm.splash.q.f183193e);
                    com.tencent.mm.splash.j.f183175s.a(675L, 31L, 1L);
                    com.tencent.mm.splash.h hVar = new com.tencent.mm.splash.h();
                    Set set = com.tencent.mm.splash.p.f183183h;
                    if (com.tencent.mm.splash.j.j()) {
                        com.tencent.mm.splash.j.d("WxSplash.Splash", "verify mH callback hack, result ok.", new Object[0]);
                    } else {
                        hVar.run();
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.splash.j.e(e16, "double check exception.");
            }
        } else {
            com.tencent.mm.splash.j.d("WxSplash.Splash", "double check: you must do the hack first.", new Object[0]);
        }
        com.tencent.mm.splash.t.f183199c = true;
        if (com.tencent.mm.splash.t.f183197a) {
            WeChatSplashStartup weChatSplashStartup = (WeChatSplashStartup) com.tencent.mm.splash.t.f183198b;
            if (weChatSplashStartup.f64489c) {
                return;
            }
            weChatSplashStartup.a(null);
            return;
        }
        synchronized (com.tencent.mm.splash.j.class) {
            synchronized (com.tencent.mm.splash.j.class) {
                if (!com.tencent.mm.splash.j.f183169m) {
                    com.tencent.mm.splash.j.f183169m = true;
                    com.tencent.mm.splash.w wVar = com.tencent.mm.splash.j.f183168l;
                    if (wVar == null) {
                        com.tencent.mm.splash.j.a();
                    } else {
                        ((com.tencent.mm.splash.r) wVar).a(com.tencent.mm.splash.j.f183177u);
                    }
                }
            }
        }
    }

    public static void b(vg0.c cVar, com.tencent.mm.splash.s sVar) {
        f64486a = cVar;
        com.tencent.mm.splash.j.f183170n = new z();
        com.tencent.mm.splash.j.f183163g = new a0();
        if (sVar == null) {
            m2.j("WxSplash.WeChatSplash", "splash callback class is null, return.", null);
            return;
        }
        long applicationStartMillisTime = cVar.f381493f.getApplicationStartMillisTime();
        long applicationStartElapsedTime = cVar.f381493f.getApplicationStartElapsedTime();
        ol.a.f320392x = applicationStartMillisTime;
        ol.a.f320393y = applicationStartElapsedTime;
        ol.a.f320394z = applicationStartMillisTime;
        com.tencent.mm.splash.j.f183160d = "com.tencent.mm.ui.LauncherUI";
        com.tencent.mm.splash.j.f183172p = WeChatSplashActivity.class;
        com.tencent.mm.splash.j.f183174r = WeChatSplashFallbackActivity.class;
        if (!e12.a.c(cVar.f381490c)) {
            com.tencent.mm.splash.j.f183176t.add("com.google.firebase.provider.FirebaseInitProvider");
        }
        com.tencent.mm.splash.t.a(cVar.f381490c, cVar.f381488a, sVar);
    }

    public static vg0.c profile() {
        return f64486a;
    }
}
