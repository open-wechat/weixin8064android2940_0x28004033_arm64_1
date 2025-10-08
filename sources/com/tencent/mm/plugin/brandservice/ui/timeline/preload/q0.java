package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.util.HashMap;
import wq4.mz2;

/* loaded from: classes6.dex */
public final class q0 extends lh4.z {

    /* renamed from: c */
    public final oh5.g f89049c = oh5.h.a(k0.f88969d);

    @Override // lh4.z
    public boolean d(int i16, lh4.a manifest, String script, di5.l onCallback) {
        kotlin.jvm.internal.o.g(manifest, "manifest");
        kotlin.jvm.internal.o.g(script, "script");
        kotlin.jvm.internal.o.g(onCallback, "onCallback");
        if (i16 != 1) {
            return false;
        }
        String strA = manifest.f298196g;
        if (strA == null) {
            StringBuilder sb6 = new StringBuilder();
            mz2 mz2Var = manifest.f298191b;
            sb6.append(mz2Var.f405270i);
            sb6.append('-');
            sb6.append(mz2Var.f405266e);
            strA = lh4.a0.a(sb6.toString());
        }
        HashMap map = this.f298241b;
        if (map == null) {
            kotlin.jvm.internal.o.o("contextMap");
            throw null;
        }
        if (map.containsKey(strA)) {
            kh4.w wVarC = c();
            HashMap map2 = this.f298241b;
            if (map2 == null) {
                kotlin.jvm.internal.o.o("contextMap");
                throw null;
            }
            Object obj = map2.get(strA);
            kotlin.jvm.internal.o.d(obj);
            ((com.tencent.mm.plugin.appbrand.jsruntime.n) wVarC.J0(((Number) obj).intValue())).evaluateJavascript(script, new j0(onCallback));
            return true;
        }
        i0 i0Var = new i0(script, onCallback);
        String str = manifest.f298190a.f404521d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MpWebPrefetcherJsEngineInterceptor", "create domain:" + str + '#' + strA, null);
        try {
            com.tencent.mm.plugin.appbrand.jsruntime.r rVarF0 = c().F0();
            kotlin.jvm.internal.o.d(str);
            e(rVarF0, strA, str);
            kh4.w.L0(c(), rVarF0, "MpWebPrefetcherManifest#" + strA, "manifest", null, new kh4.i("__Mp_Prefetcher_FakeAppId", c().M0("manifest").getLong("idKey")), 8, null);
            HashMap map3 = this.f298241b;
            if (map3 == null) {
                kotlin.jvm.internal.o.o("contextMap");
                throw null;
            }
            map3.put(strA, Integer.valueOf(((com.tencent.mm.plugin.appbrand.jsruntime.q) rVarF0).f79117h));
            i0Var.invoke(rVarF0);
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MpWebPrefetcherJsEngineInterceptor", e16, "create id=" + strA, new Object[0]);
            return true;
        }
    }

    public final void e(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, String str, String str2) {
        new jh4.v(new l0(str, this)).a(tVar);
        new jh4.x(new m0()).a(tVar);
        new jh4.q(new o0(this, str2)).a(tVar);
        new jh4.m(new p0(this)).a(tVar);
    }
}
