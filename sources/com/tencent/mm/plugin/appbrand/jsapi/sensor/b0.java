package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.tencent.mm.plugin.appbrand.utils.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import rd5.t0;

/* loaded from: classes8.dex */
public class b0 {

    /* renamed from: h, reason: collision with root package name */
    public static final Map f78078h = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public com.tencent.mm.plugin.appbrand.jsapi.l f78081c;

    /* renamed from: e, reason: collision with root package name */
    public e4 f78083e;

    /* renamed from: f, reason: collision with root package name */
    public e4 f78084f;

    /* renamed from: g, reason: collision with root package name */
    public e4 f78085g;

    /* renamed from: a, reason: collision with root package name */
    public boolean f78079a = false;

    /* renamed from: b, reason: collision with root package name */
    public String f78080b = "";

    /* renamed from: d, reason: collision with root package name */
    public final a0 f78082d = new a0();

    public b0() {
        e4 e4Var = e4.NONE;
        this.f78083e = e4Var;
        this.f78084f = e4Var;
        this.f78085g = e4Var;
    }

    public static b0 a(String str, boolean z16) {
        nh5.a.c(null, TextUtils.isEmpty(str));
        Map map = f78078h;
        synchronized (map) {
            b0 b0Var = (b0) ((HashMap) map).get(str);
            if (b0Var == null) {
                if (!z16) {
                    return null;
                }
                b0Var = new b0();
                b0Var.f78080b = str;
                ((HashMap) map).put(str, b0Var);
            }
            return b0Var;
        }
    }

    public static void b(String str) {
        b0 b0Var;
        nh5.a.c(null, TextUtils.isEmpty(str));
        Map map = f78078h;
        synchronized (map) {
            b0Var = (b0) ((HashMap) map).remove(str);
        }
        if (b0Var != null) {
            m2.j("MicroMsg.OrientationConfigListenerHelper", "stopListen appId:%s", b0Var.f78080b);
            b0Var.f78080b = "";
            b0Var.f78081c = null;
            b0Var.f78079a = false;
            b0Var.f78084f = e4.NONE;
        }
    }

    public final synchronized void c(e4 e4Var) {
        if (e4Var == this.f78085g) {
            m2.s("MicroMsg.OrientationConfigListenerHelper", "hy: unexpected redundant orientation fired", null);
            return;
        }
        this.f78085g = e4Var;
        a0 a0Var = this.f78082d;
        a0Var.getClass();
        String strReplace = e4Var.name().replace("_", "");
        HashMap map = new HashMap(2);
        map.put("errMsg", "ok");
        map.put("value", strReplace);
        try {
            a0Var.t(map);
            a0Var.m();
        } catch (NullPointerException unused) {
        }
    }

    public final void d(e4 e4Var) {
        Window window;
        View decorView;
        ViewTreeObserver viewTreeObserver;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f78081c;
        if (lVar == null) {
            return;
        }
        Activity activityA = mt4.a.a(lVar.getContext());
        if (activityA == null || (window = activityA.getWindow()) == null || (decorView = window.getDecorView()) == null || (viewTreeObserver = decorView.getViewTreeObserver()) == null || !viewTreeObserver.isAlive()) {
            c(e4Var);
            return;
        }
        d0 d0Var = new d0(this, e4Var);
        viewTreeObserver.addOnGlobalLayoutListener(new c0(this, viewTreeObserver, d0Var));
        t0 t0Var = (t0) t0.f344539d;
        t0Var.getClass();
        t0Var.z(d0Var, 100L, false);
    }
}
