package com.tencent.mm.plugin.appbrand.task;

import com.tencent.mm.plugin.appbrand.appcache.p7;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.xweb.WebView;
import com.tencent.xweb.z2;
import java.util.Objects;
import java.util.Queue;

/* loaded from: classes8.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ je.c f83976d;

    /* renamed from: e */
    public final /* synthetic */ w f83977e;

    public s(w wVar, je.c cVar) {
        this.f83977e = wVar;
        this.f83976d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        x3.m(-8);
        w wVar = this.f83977e;
        v0 v0Var = wVar.f83996d;
        z zVar = q.f83951a;
        if (!WebView.K0()) {
            if (a3.m() && !com.tencent.mm.plugin.appbrand.l.f()) {
                z2.A(true);
                ((nc0.a0) ((mc0.e) bv4.n0.c(mc0.e.class))).aa(a3.f181960a);
            }
            m2.e("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "preloadPageView tried but kernel incompatible", null);
        } else {
            Queue queue = (Queue) q.f83953c.get(v0Var);
            Objects.requireNonNull(queue);
            if (!queue.isEmpty()) {
                m2.e("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "preloadPageView skipped cause already cached", null);
            } else if (v0Var == v0.WAGAME) {
                m2.e("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "preloadPageView skipped in request[%s]", v0Var);
            } else {
                h7 h7Var = new h7();
                h7Var.c0(p7.b());
                h7Var.X1(com.tencent.mm.plugin.appbrand.report.quality.m0.PreloadOnProcessCreated);
                h7Var.G1 = wVar.f83997e;
                queue.add(h7Var);
                m2.j("MicroMsg.AppBrandProcessPreloader[applaunch][preload]", "preloadPageView done", null);
            }
        }
        this.f83976d.a();
    }
}
