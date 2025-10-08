package com.tencent.mm.plugin.game.model;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import com.tencent.mm.autogen.events.NotifyGameWebviewOperationEvent;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import dl.nl;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public class NotifyGameWebviewOperationListener extends IListener<NotifyGameWebviewOperationEvent> {

    /* renamed from: f */
    public static volatile long f131751f;

    /* renamed from: g */
    public static volatile long f131752g;

    /* renamed from: h */
    public static volatile String f131753h;

    /* renamed from: i */
    public static final Set f131754i = new HashSet();

    /* renamed from: m */
    public static final Set f131755m = new HashSet();

    /* renamed from: d */
    public long f131756d;

    /* renamed from: e */
    public v3 f131757e;

    @ve0.a
    public static class a implements com.tencent.mm.ipcinvoker.j {
        private a() {
        }

        @Override // com.tencent.mm.ipcinvoker.j
        public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
            Bundle bundle = (Bundle) obj;
            if (bundle == null) {
                if (rVar != null) {
                    rVar.a(bundle);
                    return;
                }
                return;
            }
            String string = bundle.getString("call_raw_url");
            boolean z16 = bundle.getBoolean("preload_webcore", false);
            if (z16) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "preload webcore", null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "preload entrance url:%s, isToolsProcess:%b", string, Boolean.valueOf(com.tencent.mm.sdk.platformtools.a3.v()));
            if (com.tencent.mm.ipcinvoker.d0.g(com.tencent.mm.sdk.platformtools.a3.f181961b)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "preload wepkg", null);
                com.tencent.mm.plugin.wepkg.utils.n.d().postToWorker(new s3(this, bundle, z16, rVar));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "prestart WepkgMainProcessService and preload wepkg", null);
                com.tencent.mm.plugin.wepkg.utils.n.a(string, new u3(this, bundle, z16, rVar));
            }
        }
    }

    public NotifyGameWebviewOperationListener() {
        super(com.tencent.mm.app.b0.f50648d);
        this.__eventId = 1423904129;
    }

    public static void d(Bundle bundle, boolean z16, com.tencent.mm.ipcinvoker.r rVar) {
        synchronized (NotifyGameWebviewOperationListener.class) {
            boolean z17 = bundle.getBoolean("is_luggage", false);
            String string = bundle.getString("call_raw_url");
            String string2 = bundle.getString("float_layer_url");
            GameWebPerformanceInfo gameWebPerformanceInfoB = GameWebPerformanceInfo.b(string);
            if (z17) {
                zc.o0 o0VarC = com.tencent.mm.plugin.game.luggage.p1.c(string);
                if (o0VarC != null) {
                    if (z16) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "has preloaded webcore, return", null);
                    } else {
                        com.tencent.mm.ipcinvoker.w0.c(true, new p3(o0VarC));
                        com.tencent.mm.plugin.game.luggage.v0.b(o0VarC, string, true);
                    }
                    bundle.putBoolean("has_preload_webcore", true);
                    if (rVar != null) {
                        rVar.a(bundle);
                    }
                } else if (!z16) {
                    f(string2);
                    f(string);
                    if (rVar != null) {
                        rVar.a(bundle);
                    }
                } else {
                    if (gameWebPerformanceInfoB.f64189t != 0) {
                        rVar.a(bundle);
                        return;
                    }
                    if (!f(string)) {
                        if (rVar != null) {
                            rVar.a(bundle);
                        }
                    } else {
                        f(string2);
                        gameWebPerformanceInfoB.f64180h = 1;
                        gameWebPerformanceInfoB.f64192w = System.currentTimeMillis();
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(939L, 0L, 1L);
                        com.tencent.mm.plugin.game.luggage.p1.e(com.tencent.mm.plugin.game.luggage.s1.class, string, new r3(string, gameWebPerformanceInfoB, rVar, bundle));
                    }
                }
            } else {
                f(string2);
                f(string);
                if (rVar != null) {
                    rVar.a(bundle);
                }
            }
        }
    }

    public static boolean f(String str) {
        if (x8.K0(str) || !com.tencent.mm.plugin.wepkg.utils.n.f(str)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "preloadWePkg, url: %s", str);
        GameWebPerformanceInfo gameWebPerformanceInfoB = GameWebPerformanceInfo.b(str);
        gameWebPerformanceInfoB.f64190u = System.currentTimeMillis();
        com.tencent.mm.plugin.wepkg.model.s sVarC = cm4.s.c(str);
        gameWebPerformanceInfoB.f64191v = System.currentTimeMillis();
        return sVarC.f178179a == 0;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public /* bridge */ /* synthetic */ boolean callback(IEvent iEvent) {
        e((NotifyGameWebviewOperationEvent) iEvent);
        return false;
    }

    public boolean e(NotifyGameWebviewOperationEvent notifyGameWebviewOperationEvent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "callback, type = %d", Integer.valueOf(notifyGameWebviewOperationEvent.f51888g.f213676a));
        nl nlVar = notifyGameWebviewOperationEvent.f51888g;
        if (nlVar.f213678c == null) {
            return false;
        }
        if (nlVar.f213676a == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "interval: %d, lastActionTime: %d", Long.valueOf(System.currentTimeMillis() - this.f131756d), Long.valueOf(this.f131756d));
            if (System.currentTimeMillis() - this.f131756d < 500) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "interval smaller than 500 ms, return", null);
                return false;
            }
        }
        this.f131756d = System.currentTimeMillis();
        nl nlVar2 = notifyGameWebviewOperationEvent.f51888g;
        int i16 = nlVar2.f213676a;
        if (i16 == 0 || i16 == 1 || i16 == 2) {
            Object[] objArr = new Object[5];
            objArr[0] = Integer.valueOf(i16);
            objArr[1] = Integer.valueOf(hashCode());
            objArr[2] = Integer.valueOf(notifyGameWebviewOperationEvent.hashCode());
            objArr[3] = Long.valueOf(Thread.currentThread().getId());
            objArr[4] = Boolean.valueOf(Thread.currentThread() == Looper.getMainLooper().getThread());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "on NotifyGameWebviewOperationListener operation listener, type:%d, hashcode:%s, event hashcode:%s, threadId:%s, isUIThead:%s", objArr);
            String stringExtra = "";
            try {
                stringExtra = notifyGameWebviewOperationEvent.f51888g.f213678c.getStringExtra("rawUrl");
            } catch (Exception unused) {
            }
            String stringExtra2 = notifyGameWebviewOperationEvent.f51888g.f213678c.getStringExtra("game_float_layer_url");
            synchronized (NotifyGameWebviewOperationListener.class) {
                String str = f131753h;
                boolean z16 = x8.f182599a;
                if (str == null) {
                    str = "";
                }
                if (str.equalsIgnoreCase(stringExtra)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "forbid to open same page two times", null);
                    return false;
                }
                f131753h = stringExtra;
                f131751f = System.currentTimeMillis();
                f131752g = System.currentTimeMillis();
                if (com.tencent.mm.plugin.wepkg.utils.n.f(stringExtra)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "exist pkgid:%s, to reload", ec0.i.a(stringExtra));
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(rj.k.g((stringExtra == null ? "" : stringExtra).getBytes()));
                    sb6.append("_");
                    sb6.append(System.currentTimeMillis());
                    notifyGameWebviewOperationEvent.f51888g.f213679d = sb6.toString();
                    v3 v3Var = new v3(this, notifyGameWebviewOperationEvent);
                    this.f131757e = v3Var;
                    com.tencent.mm.sdk.platformtools.x3.i(v3Var, 500L);
                    Bundle bundle = new Bundle();
                    bundle.putString("call_raw_url", stringExtra);
                    if (!x8.K0(stringExtra2)) {
                        bundle.putString("float_layer_url", stringExtra2);
                    }
                    if (notifyGameWebviewOperationEvent.f51888g.f213676a == 2) {
                        bundle.putBoolean("is_luggage", true);
                    }
                    com.tencent.mm.plugin.game.luggage.p.a(bundle, a.class, new k3(this, notifyGameWebviewOperationEvent));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "dont have pkgid or disable wepkg, normal turn page.", null);
                    h(notifyGameWebviewOperationEvent, null);
                }
            }
        } else if (i16 == 3) {
            String stringExtra3 = nlVar2.f213678c.getStringExtra("rawUrl");
            Set set = f131755m;
            if (!((HashSet) set).contains(stringExtra3) && com.tencent.mm.plugin.wepkg.utils.n.f(stringExtra3)) {
                ((HashSet) set).add(stringExtra3);
                Bundle bundle2 = new Bundle();
                bundle2.putString("call_raw_url", stringExtra3);
                bundle2.putBoolean("preload_webcore", true);
                bundle2.putBoolean("is_luggage", true);
                com.tencent.mm.plugin.game.luggage.p.a(bundle2, a.class, new l3(this, stringExtra3));
                com.tencent.mm.ipcinvoker.w0.d(new m3(this, stringExtra3), 10000L);
            }
        }
        return false;
    }

    public final synchronized void h(NotifyGameWebviewOperationEvent notifyGameWebviewOperationEvent, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "turnPage", null);
        com.tencent.mm.sdk.platformtools.x3.l(this.f131757e);
        com.tencent.mm.sdk.platformtools.x3.i(new n3(this), 1000L);
        if (notifyGameWebviewOperationEvent == null) {
            return;
        }
        if (!x8.K0(notifyGameWebviewOperationEvent.f51888g.f213679d)) {
            Set set = f131754i;
            if (((HashSet) set).contains(notifyGameWebviewOperationEvent.f51888g.f213679d)) {
                ((HashSet) set).remove(notifyGameWebviewOperationEvent.f51888g.f213679d);
                return;
            }
            ((HashSet) set).add(notifyGameWebviewOperationEvent.f51888g.f213679d);
        }
        nl nlVar = notifyGameWebviewOperationEvent.f51888g;
        Context context = nlVar.f213677b;
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        if (nlVar.f213678c == null) {
            nlVar.f213678c = new Intent();
        }
        String stringExtra = notifyGameWebviewOperationEvent.f51888g.f213678c.getStringExtra("rawUrl");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "turn page, start web ui, time: " + System.currentTimeMillis(), null);
        notifyGameWebviewOperationEvent.f51888g.f213678c.putExtra("start_activity_time", System.currentTimeMillis());
        nl nlVar2 = notifyGameWebviewOperationEvent.f51888g;
        int i16 = nlVar2.f213676a;
        if (i16 == 0) {
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", nlVar2.f213678c, null);
        } else if (i16 == 1) {
            oq4.l.j(context, "webview", ".ui.tools.TransparentWebViewUI", nlVar2.f213678c, null);
        } else if (i16 == 2) {
            com.tencent.mm.ipcinvoker.w0.d(new o3(this, context, notifyGameWebviewOperationEvent), bundle != null ? bundle.getBoolean("has_preload_webcore", false) : false ? 100L : 0L);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - f131751f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.NotifyGameWebviewOperationListener", "turn to GameWebViewUI time:%d", Long.valueOf(jCurrentTimeMillis));
        try {
            notifyGameWebviewOperationEvent.f51888g.f213677b = null;
        } catch (Exception unused) {
        }
        Object obj = com.tencent.mm.plugin.wepkg.utils.n.f178285a;
        com.tencent.mm.plugin.wepkg.utils.a.c("preloadWebTime", stringExtra, ec0.i.a(stringExtra), null, -1L, jCurrentTimeMillis, null);
    }
}
