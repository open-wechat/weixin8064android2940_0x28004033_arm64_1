package com.tencent.mm.plugin.webview.luggage;

import android.os.Bundle;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.tencent.mm.R;
import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class b1 extends zc.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f172114a;

    public b1(e0 e0Var) {
        this.f172114a = e0Var;
    }

    @Override // zc.t0
    public WebResourceResponse a(WebResourceRequest webResourceRequest, Bundle bundle) {
        e0 e0Var = this.f172114a;
        try {
            int i16 = bundle.getInt("resourceType");
            if (i16 == 1 || i16 == 7) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageMMWebPage", "get resoutce type is iframe : %d, start geta8key", Integer.valueOf(i16));
                String string = webResourceRequest.getUrl().toString();
                com.tencent.mm.plugin.webview.permission.d dVar = e0Var.f172144J;
                com.tencent.mm.plugin.webview.permission.a aVar = e0Var.f172158u1;
                synchronized (dVar) {
                    dVar.t(string, false, 5, aVar);
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuggageMMWebPage", "get resource type failed Exception ; %s", e16.getMessage());
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuggageMMWebPage", "get resource type failed Throwable ; %s", th6.getMessage());
        }
        if (webResourceRequest != null) {
            webResourceRequest.getUrl().toString();
        }
        e0Var.getClass();
        return null;
    }

    @Override // zc.t0
    public void c(zc.u0 u0Var, String str) {
        this.f172114a.C(str);
    }

    @Override // zc.t0
    public void d(zc.u0 u0Var, String str) {
        int iL;
        com.tencent.mm.plugin.game.luggage.page.x0 x0Var = (com.tencent.mm.plugin.game.luggage.page.x0) this.f172114a;
        com.tencent.mm.plugin.game.luggage.page.w0 w0Var = x0Var.Z1;
        if (w0Var != null) {
            w0Var.a();
        }
        com.tencent.mm.sdk.platformtools.q3 q3Var = x0Var.M;
        q3Var.postUI(new com.tencent.mm.plugin.game.luggage.page.l0(x0Var));
        cm4.x xVarS = x0Var.S();
        nj4.n nVar = x0Var.f172146p;
        xVarS.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new cm4.u(xVarS, nVar));
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameWebPage", "onUrlLoadingStarted, url = %s, __Time__, time = %d", str, Long.valueOf(jCurrentTimeMillis));
        int iA = vk4.b0.a(x0Var.f443406d);
        if (iA < 1 || iA > 8) {
            iA = 2;
        }
        x0Var.z(iA);
        q3Var.postUI(new com.tencent.mm.plugin.game.luggage.page.f0(x0Var, iA));
        boolean zV = x0Var.V(str);
        zc.o0 o0Var = x0Var.f443451i;
        if (zV && ((iL = x0Var.f172144J.l(str, false)) == 0 || iL == 2 || iL == 8)) {
            o0Var.f443429i.stopLoading();
        } else {
            com.tencent.mm.plugin.webview.model.k.b(x0Var.f172146p);
            x2 x2Var = x0Var.D;
            if (x2Var != null) {
                x2Var.e2("rawUrl", str);
                x2Var.w2(str);
            }
            HandOffURL handOffURL = x0Var.F;
            if (handOffURL != null) {
                handOffURL.setUrl(str == null ? "" : str);
                ((mx2.i) bv4.n0.c(mx2.i.class)).qb(x0Var.F);
            }
            x0Var.f172155t.setOptionEnable(false);
            x0Var.U();
            x0Var.H(str);
        }
        GameWebPerformanceInfo gameWebPerformanceInfo = x0Var.F1;
        if (gameWebPerformanceInfo.E == 0) {
            gameWebPerformanceInfo.E = jCurrentTimeMillis;
        }
        kk4.d0 d0Var = x0Var.I1;
        if (d0Var.f291027d == 0) {
            d0Var.f291027d = jCurrentTimeMillis;
        }
        String strM = x8.M(str);
        if (strM == null || !strM.equals(w9.a(R.string.fxy))) {
            o0Var.f443415e = x0Var.L;
        } else {
            o0Var.f443415e = ad.c.f2452a;
        }
        kk4.v vVar = x0Var.E1.f291108f.f291102a;
        vVar.f291107e = null;
        vVar.f291104b = 0L;
        vVar.f291105c = 0L;
        vVar.f291106d = 0L;
    }
}
