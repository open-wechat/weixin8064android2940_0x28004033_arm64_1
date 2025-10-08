package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.webkit.ValueCallback;
import b43.r0;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.n9;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class w implements ba1.b {

    /* renamed from: a */
    public boolean f80974a = false;

    @Override // ba1.b
    public void a(final Context context, p5 p5Var, String str) {
        h7 h7Var = (h7) p5Var;
        k6 k6VarT1 = h7Var.T1();
        if (k6VarT1 == null || ((com.tencent.mm.plugin.appbrand.service.c0) k6VarT1.f70473p) == null) {
            return;
        }
        int i16 = 0;
        if (this.f80974a) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = ((com.tencent.mm.plugin.appbrand.service.c0) k6VarT1.f70473p).getF139120e();
            hd.q qVar = (hd.q) h7Var.c1().H0(hd.q.class);
            if (qVar != null) {
                qVar.y();
            }
            final String str2 = String.format("CPU_%s_%d.cpuprofile", str, Long.valueOf(jCurrentTimeMillis));
            f139120e.evaluateJavascript(";(function(profiler) {return JSON.stringify(profiler.stopCpuProfiling());})(__debug_v8_profiler);", new ValueCallback() { // from class: com.tencent.mm.plugin.appbrand.menu.devtools.w$$a
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) throws Throwable {
                    w wVar = this.f80975a;
                    wVar.getClass();
                    final String str3 = str2;
                    boolean zA = r0.a(str3, (String) obj);
                    final Context context2 = context;
                    if (!zA) {
                        x3.h(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.menu.devtools.w$$c
                            @Override // java.lang.Runnable
                            public final void run() {
                                StringBuilder sb6 = new StringBuilder();
                                String str4 = str3;
                                sb6.append(str4);
                                sb6.append(" export failed!");
                                co.a.makeText(context2, sb6.toString(), 1).show();
                                m2.e("MiroMsg.GameCpuProfile", str4 + " export failed!", null);
                            }
                        });
                        return;
                    }
                    final String str4 = vj0.b.D() + "appbrand/trace/" + str3;
                    x3.h(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.menu.devtools.w$$b
                        @Override // java.lang.Runnable
                        public final void run() {
                            StringBuilder sb6 = new StringBuilder();
                            String str5 = str4;
                            sb6.append(str5);
                            sb6.append(" exported.");
                            co.a.makeText(context2, sb6.toString(), 1).show();
                            m2.j("MiroMsg.GameCpuProfile", str5 + " exported.", null);
                        }
                    });
                    wVar.f80974a = false;
                }
            });
            List listD = d(k6VarT1);
            if (listD != null) {
                Iterator it = ((ArrayList) listD).iterator();
                while (it.hasNext()) {
                    com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var = (com.tencent.mm.plugin.appbrand.jsruntime.c0) it.next();
                    final String str3 = String.format("CPU_%s_%d_worker_%d.cpuprofile", str, Long.valueOf(jCurrentTimeMillis), Integer.valueOf(i16));
                    m2.s("MiroMsg.GameCpuProfile", "hy: not worker instance", null);
                    c0Var.evaluateJavascript(";(function(profiler) {return JSON.stringify(profiler.stopCpuProfiling());})(__debug_v8_profiler);", new ValueCallback() { // from class: com.tencent.mm.plugin.appbrand.menu.devtools.w$$a
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) throws Throwable {
                            w wVar = this.f80975a;
                            wVar.getClass();
                            final String str32 = str3;
                            boolean zA = r0.a(str32, (String) obj);
                            final Context context2 = context;
                            if (!zA) {
                                x3.h(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.menu.devtools.w$$c
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        StringBuilder sb6 = new StringBuilder();
                                        String str4 = str32;
                                        sb6.append(str4);
                                        sb6.append(" export failed!");
                                        co.a.makeText(context2, sb6.toString(), 1).show();
                                        m2.e("MiroMsg.GameCpuProfile", str4 + " export failed!", null);
                                    }
                                });
                                return;
                            }
                            final String str4 = vj0.b.D() + "appbrand/trace/" + str32;
                            x3.h(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.menu.devtools.w$$b
                                @Override // java.lang.Runnable
                                public final void run() {
                                    StringBuilder sb6 = new StringBuilder();
                                    String str5 = str4;
                                    sb6.append(str5);
                                    sb6.append(" exported.");
                                    co.a.makeText(context2, sb6.toString(), 1).show();
                                    m2.j("MiroMsg.GameCpuProfile", str5 + " exported.", null);
                                }
                            });
                            wVar.f80974a = false;
                        }
                    });
                    i16++;
                }
                return;
            }
            return;
        }
        z7 z7VarA = z7.a(vj0.b.D() + "appbrand/trace/");
        String str4 = z7VarA.f199965f;
        if (str4 != null) {
            String strK = e8.k(str4, false, false);
            if (!z7VarA.f199965f.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7VarA, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            z2 z2VarO2 = b3Var.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e2 = ((com.tencent.mm.plugin.appbrand.service.c0) k6VarT1.f70473p).getF139120e();
        hd.q qVar2 = (hd.q) h7Var.c1().H0(hd.q.class);
        if (qVar2 != null) {
            qVar2.y();
        }
        f139120e2.evaluateJavascript(";var __debug_v8_profiler = (function(profiler) {if (typeof profiler === 'undefined') { profiler = NativeGlobal.Profiler;} profiler.token = profiler.startCpuProfiling(); return profiler;})(__debug_v8_profiler);(function(profiler) { return profiler.token;})(__debug_v8_profiler);", new y(this, context));
        List listD2 = d(k6VarT1);
        if (listD2 != null) {
            ArrayList arrayList = (ArrayList) listD2;
            m2.j("MiroMsg.GameCpuProfile", "hy: trigger worker cpu profiling: %d", Integer.valueOf(arrayList.size()));
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                ((com.tencent.mm.plugin.appbrand.jsruntime.c0) it5.next()).evaluateJavascript(";var __debug_v8_profiler = (function(profiler) {if (typeof profiler === 'undefined') { profiler = NativeGlobal.Profiler;} profiler.token = profiler.startCpuProfiling(); return profiler;})(__debug_v8_profiler);(function(profiler) { return profiler.token;})(__debug_v8_profiler);", new y(this, context));
            }
        }
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        return this.f80974a ? "Stop CPU Profile" : "Start CPU Profile";
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        AppBrandSysConfigWC appBrandSysConfigWC = (AppBrandSysConfigWC) ((h7) p5Var).b(AppBrandSysConfigWC.class);
        if (appBrandSysConfigWC.f258277r.f71036d == 1 || appBrandSysConfigWC.f258277r.f71036d == 2 || vs4.c.a() || v9.f182560b) {
            return true;
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        return i6.a(str).f73919o || vs4.c.a();
    }

    public final List d(AppBrandRuntime appBrandRuntime) {
        if (appBrandRuntime.g0() == null) {
            m2.e("MiroMsg.GameCpuProfile", "hy: service released. abort walking through workers", null);
            return null;
        }
        n9 n9VarS0 = appBrandRuntime.g0().s0();
        if (n9VarS0 != null) {
            return n9VarS0.d();
        }
        return null;
    }
}
