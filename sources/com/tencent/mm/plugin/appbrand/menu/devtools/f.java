package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import tw4.g4;
import tw4.h4;

/* loaded from: classes6.dex */
public final class f implements ba1.b {

    /* renamed from: a, reason: collision with root package name */
    public static final f f80939a = new f();

    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        Boolean boolC = com.tencent.mm.plugin.appbrand.performance.m.c();
        kotlin.jvm.internal.o.d(boolC);
        if (!boolC.booleanValue()) {
            LayoutInflater.from(context);
            i1 i1Var = new i1(context, 1, false);
            ArrayList arrayList = new ArrayList();
            new ArrayList();
            c cVar = new c(pageView);
            e eVar = new e(str, context, pageView);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                h4 h4Var = (h4) ((MenuItem) it.next());
                h4Var.f367668x = null;
                h4Var.f367669y = null;
            }
            arrayList.clear();
            g4 g4Var = new g4(context);
            cVar.onCreateMMMenu(g4Var);
            if (g4Var.z()) {
                m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
                return;
            }
            i1Var.f198461i = cVar;
            i1Var.f198469q = eVar;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
            return;
        }
        m2.j("MicroMsg.SecondaryMenuDelegateAudits", "close Audits", null);
        m2.j("MicroMsg.AppBrandPerformanceTracer", "closeAudits", null);
        com.tencent.mm.plugin.appbrand.performance.m.f82269d = Boolean.FALSE;
        if (AppBrandRuntimeWCAccessible.c(pageView)) {
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) pageView.T1().f70473p;
            if (c0Var == null) {
                m2.s("MicroMsg.EventOnGameAuditsStateChange", "service is null", null);
            } else {
                HashMap map = new HashMap();
                map.put("state", 1);
                k61.b bVar = new k61.b();
                bVar.t(map);
                bVar.u(c0Var);
                bVar.m();
            }
        } else {
            com.tencent.mm.plugin.appbrand.service.c0 c0Var2 = (com.tencent.mm.plugin.appbrand.service.c0) pageView.T1().f70473p;
            if (c0Var2 == null) {
                m2.s("MicroMsg.EventOnAppAuditsStateChange", "service is null", null);
            } else {
                HashMap map2 = new HashMap();
                map2.put("state", 1);
                k61.a aVar = new k61.a();
                aVar.t(map2);
                aVar.u(c0Var2);
                aVar.m();
            }
        }
        r31.b bVar2 = r31.b.f341769a;
        k6 k6VarT1 = pageView.T1();
        kotlin.jvm.internal.o.f(k6VarT1, "getRuntime(...)");
        Bundle bundle = new Bundle();
        bundle.putString("audits_instanceid", k6VarT1.a0().f28808w);
        bundle.putString("audits_appid", k6VarT1.f70470m);
        bundle.putLong("audits_app_start_time", k6VarT1.a0().I);
        Bundle bundle2 = (Bundle) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, bundle, r31.a.class);
        com.tencent.mm.plugin.appbrand.performance.m.g(k6VarT1.f70470m, bundle2 != null ? bundle2.getStringArrayList("audits_trace_event_list") : null);
        m2.j("MicroMsg.AppBrandAuditsUtil", "tracer to write data", null);
        k6 k6VarT12 = pageView.T1();
        if (k6VarT12.f79160h2 != null) {
            m2.j("MicroMsg.AppBrandRuntimeWC", "stopDumpTrace", null);
            k6VarT12.f79160h2.d();
            k6VarT12.f79160h2 = null;
        }
        String str2 = k6VarT12.f70470m;
        HashMap map3 = com.tencent.mm.plugin.appbrand.performance.h.f82254a;
        com.tencent.mm.plugin.appbrand.performance.f fVar = (com.tencent.mm.plugin.appbrand.performance.f) map3.get(str2);
        if (fVar != null) {
            map3.remove(str2);
            fVar.h();
        }
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        Boolean boolC = com.tencent.mm.plugin.appbrand.performance.m.c();
        kotlin.jvm.internal.o.d(boolC);
        if (boolC.booleanValue()) {
            String string = context.getString(R.string.euv);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(R.string.eux);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        return string2;
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        if (AppBrandRuntimeWCAccessible.c(pageView) && pageView.T1().N1()) {
            return false;
        }
        com.tencent.mm.plugin.appbrand.jsapi.f0 f0VarB = pageView.b(AppBrandSysConfigWC.class);
        kotlin.jvm.internal.o.f(f0VarB, "getConfig(...)");
        AppBrandSysConfigWC appBrandSysConfigWC = (AppBrandSysConfigWC) f0VarB;
        if ((Boolean.parseBoolean(pageView.T1().l2(false).Uc("supportAudits")) && (appBrandSysConfigWC.f258277r.f71036d == 1 || appBrandSysConfigWC.f258277r.f71036d == 2)) || vs4.c.a() || v9.f182560b) {
            return true;
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        return false;
    }
}
