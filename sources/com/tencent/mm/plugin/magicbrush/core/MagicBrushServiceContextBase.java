package com.tencent.mm.plugin.magicbrush.core;

import android.app.Service;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import bv4.n0;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.plugin.magicbrush.p4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import n23.t;
import n23.u;
import n23.v;
import n23.w;
import oh5.g;
import oh5.h;
import oh5.n;
import org.json.JSONObject;
import y33.i;
import y33.j;
import yr.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/core/MagicBrushServiceContextBase;", "Landroid/app/Service;", "<init>", "()V", "mb-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class MagicBrushServiceContextBase extends Service {

    /* renamed from: f */
    public static final /* synthetic */ int f139172f = 0;

    /* renamed from: d */
    public final g f139173d = h.a(new w(this));

    /* renamed from: e */
    public final u f139174e = new u(this);

    public final t a() {
        return (t) ((n) this.f139173d).getValue();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        o.g(intent, "intent");
        return a();
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        o.g(newConfig, "newConfig");
        t tVarA = a();
        synchronized (tVarA) {
            boolean zD = oj.D(newConfig);
            m2.j("MagicBrushServerMgr", "onConfigurationChange: lastDarkMode = " + tVarA.f308375n + ", newDarkMode = " + zD, null);
            if (tVarA.f308375n != zD) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("theme", zD ? "dark" : "light");
                String string = jSONObject.toString();
                o.f(string, "toString(...)");
                m2.j("MagicBrushServerMgr", "onConfigurationChange: sendData = ".concat(string), null);
                tVarA.h("onThemeChange", string);
                tVarA.f308375n = zD;
            }
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m2.j("MagicBrushServiceContext", "service created", null);
        p4 p4Var = p4.f139357a;
        p4.f139358b = true;
        AppUIForegroundOwner.INSTANCE.addLifecycleCallback(this.f139174e);
        com.tencent.mm.plugin.magicbrush.core.event.g.f139182a.a(new v(this));
        i.Lb(j.f429387e, "magicbrush", "PRELOAD_SERVICE", p4.f139365i, null, 1.0E-4f, 8, null);
    }

    @Override // android.app.Service
    public void onDestroy() {
        AppUIForegroundOwner.INSTANCE.removeLifecycleCallback(this.f139174e);
        a().d("");
        p4 p4Var = p4.f139357a;
        p4.f139358b = false;
        com.tencent.mm.plugin.magicbrush.core.event.g.f139182a.b();
        ((e) n0.c(e.class)).P5();
    }
}
