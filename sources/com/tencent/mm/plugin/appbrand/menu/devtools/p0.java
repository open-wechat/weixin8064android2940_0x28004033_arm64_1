package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import com.eclipsesource.mmv8.V8;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.n9;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class p0 implements ba1.b {
    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        k6 k6VarT1 = ((h7) p5Var).T1();
        if (k6VarT1 == null || ((com.tencent.mm.plugin.appbrand.service.c0) k6VarT1.f70473p) == null) {
            return;
        }
        if (V8.isV8TracingRunning()) {
            ((com.tencent.mm.plugin.appbrand.service.c0) k6VarT1.f70473p).getF139120e().evaluateJavascript("(function(){if(!stopV8Tracing)return false;return stopV8Tracing();})()", new o0(this, context));
            List listD = d(k6VarT1);
            if (listD != null) {
                Iterator it = ((ArrayList) listD).iterator();
                while (it.hasNext()) {
                    ((com.tencent.mm.plugin.appbrand.jsruntime.c0) it.next()).evaluateJavascript("(function(){if(!stopV8Tracing)return false;return stopV8Tracing();})()", new o0(this, context));
                }
                return;
            }
            return;
        }
        ((com.tencent.mm.plugin.appbrand.service.c0) k6VarT1.f70473p).getF139120e().evaluateJavascript("(function(){if(!startV8Tracing)return false;return startV8Tracing();})()", new m0(this, context));
        List listD2 = d(k6VarT1);
        if (listD2 != null) {
            ArrayList arrayList = (ArrayList) listD2;
            m2.j("MiroMsg.V8Tracing", "hy: trigger worker v8 tracing: %d", Integer.valueOf(arrayList.size()));
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                ((com.tencent.mm.plugin.appbrand.jsruntime.c0) it5.next()).evaluateJavascript("(function(){if(!startV8Tracing)return false;return startV8Tracing();})()", new m0(this, context));
            }
        }
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        return V8.isV8TracingRunning() ? "Stop V8 Tracing" : "Start V8 Tracing";
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        return vs4.c.a() || v9.f182560b || i6.a(str).f73919o;
    }

    public final List d(AppBrandRuntime appBrandRuntime) {
        if (appBrandRuntime.g0() == null) {
            m2.e("MiroMsg.V8Tracing", "hy: service released. abort walking through workers", null);
            return null;
        }
        n9 n9VarS0 = appBrandRuntime.g0().s0();
        if (n9VarS0 != null) {
            return n9VarS0.d();
        }
        return null;
    }
}
