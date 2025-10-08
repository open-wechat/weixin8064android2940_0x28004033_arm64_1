package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.i6;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.Locale;

/* loaded from: classes6.dex */
public class d0 implements ba1.b {
    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        h7 h7Var = (h7) p5Var;
        if (h7Var.T1() instanceof k6) {
            k6 k6VarT1 = h7Var.T1();
            String str2 = vj0.b.D() + "appbrand/trace/";
            z7 z7VarA = z7.a(str2);
            String str3 = z7VarA.f199965f;
            if (str3 != null) {
                String strK = e8.k(str3, false, false);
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
            Locale locale = Locale.ENGLISH;
            String dumpFullPath = str2 + String.format(locale, "HEAP_%s_%d.heapsnapshot", str, Long.valueOf(System.currentTimeMillis()));
            kotlin.jvm.internal.o.g(dumpFullPath, "dumpFullPath");
            ((com.tencent.mm.plugin.appbrand.service.c0) k6VarT1.f70473p).getF139120e().evaluateJavascript("(function() {var profiler = NativeGlobal.Profiler;var snapshot = profiler.takeHeapSnapshot();return snapshot.serialize('" + dumpFullPath + "');})()", new c0(this, context, dumpFullPath));
            if (k6VarT1.L1() || h7Var.m1()) {
                return;
            }
            if (!vs4.c.a()) {
                String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
                return;
            }
            String str5 = str2 + String.format(locale, "WebView_HEAP_%s_%d.heapsnapshot", str, Long.valueOf(System.currentTimeMillis()));
            m2.j("MiroMsg.GameHeapProfile", "WebViewDumpSnapshot to :%s suc:%b", str5, Boolean.valueOf(h7Var.j2().savePage(new r6(str5).o(), null, 100000)));
        }
    }

    @Override // ba1.b
    public /* bridge */ /* synthetic */ String b(Context context, p5 p5Var, String str) {
        return "Take Heap Snapshot";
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
}
