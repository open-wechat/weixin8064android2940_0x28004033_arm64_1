package com.tencent.mm.plugin.webview.luggage;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.sz2;

/* loaded from: classes6.dex */
public class a1 implements com.tencent.mm.plugin.webview.permission.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f172106a;

    public a1(e0 e0Var) {
        this.f172106a = e0Var;
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void b(int i16, String str, String str2) {
        e0 e0Var = this.f172106a;
        e0Var.Q = false;
        e0Var.F(new y0(this, str, str2));
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void c(int i16, String str, int i17, int i18, String str2) {
        e0 e0Var = this.f172106a;
        e0Var.Q = false;
        e0Var.F(new z0(this, i16, str, i17, i18, str2));
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void d(int i16, String str) {
        kk4.d0 d0Var = ((com.tencent.mm.plugin.game.luggage.page.x0) this.f172106a).I1;
        if (d0Var.f291029f == 0) {
            d0Var.f291029f = System.currentTimeMillis();
        }
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void e(int i16, String str, String str2, Object obj) {
        this.f172106a.Q = false;
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void f(int i16, String str) {
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public /* bridge */ /* synthetic */ boolean g(int i16, String str, Object obj) {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void h(int i16, boolean z16, final String str, final String str2, Object obj) throws JSONException {
        e0 e0Var = this.f172106a;
        e0Var.Q = false;
        final Map mapG = com.tencent.mm.plugin.webview.permission.d.g(((sz2) obj).f410315x);
        if (z16) {
            final com.tencent.mm.plugin.game.luggage.page.x0 x0Var = (com.tencent.mm.plugin.game.luggage.page.x0) e0Var;
            x0Var.F(new Runnable() { // from class: com.tencent.mm.plugin.webview.luggage.e0$$a
                @Override // java.lang.Runnable
                public final void run() {
                    e0 e0Var2 = x0Var;
                    zc.o0 o0Var = e0Var2.f443451i;
                    o0Var.f443437t = false;
                    if (e0Var2.y(str) || e0Var2.T || e0Var2.f172147p0) {
                        return;
                    }
                    Map map = mapG;
                    String str3 = str2;
                    if (map == null || map.size() <= 0) {
                        o0Var.j(str3);
                    } else {
                        o0Var.f443429i.loadUrl(str3, map);
                    }
                }
            });
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameWebPage", "onUrlForceRedirect reqUrl = " + str, null);
            if (!x0Var.X1) {
                x0Var.X1 = true;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("uia", 1000);
                    jSONObject.put("pid", "000");
                    jSONObject.put("url", str);
                } catch (JSONException unused) {
                }
                com.tencent.mm.game.report.l.c(x0Var.f172153s.getContext(), 36, 0, 0, 56, 0, jSONObject.toString());
            }
        }
        e0Var.F(new x0(this, str, str2, mapG));
    }
}
