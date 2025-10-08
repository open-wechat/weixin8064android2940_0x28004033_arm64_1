package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class v4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w4 f172450d;

    public v4(w4 w4Var, Bitmap bitmap) {
        this.f172450d = w4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        w4 w4Var = this.f172450d;
        y4 y4Var = w4Var.f172468b;
        z4 z4Var = y4Var.f172494c;
        final q5 q5Var = z4Var.f172507e;
        final String str = w4Var.f172467a;
        final JSONObject jSONObject = y4Var.f172492a;
        final Context context = z4Var.f172508f;
        final String str2 = y4Var.f172493b;
        com.tencent.mm.ui.widget.dialog.g gVar = new com.tencent.mm.ui.widget.dialog.g() { // from class: com.tencent.mm.plugin.webview.luggage.jsapi.v4$$a
            @Override // com.tencent.mm.ui.widget.dialog.g
            public final void a(boolean z16, String str3, int i16) {
                String str4 = str;
                Context context2 = context;
                String str5 = str2;
                v4 v4Var = this.f172451a;
                q5 q5Var2 = q5Var;
                if (!z16) {
                    v4Var.getClass();
                    q5Var2.a("cancel", null);
                    com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 20, 2001, 2, 56, 0, str5);
                    return;
                }
                w4 w4Var2 = v4Var.f172450d;
                if (x8.K0(w4Var2.f172468b.f172494c.f172509g.f172329f)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "get filepath fail", null);
                    q5Var2.a("get filepath fail", null);
                    return;
                }
                ((b45.u5) p53.s1.a()).ma(str3, str4);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tailInfo");
                ((b45.u5) p53.s1.a()).Ca(context2, str4, w4Var2.f172468b.f172494c.f172509g.f172329f, 0, "", "", null, null, jSONObjectOptJSONObject != null ? new SourceImgInfo(jSONObjectOptJSONObject.optString("url", ""), 1) : null);
                q5Var2.a(null, null);
                com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 20, 2001, 2, 48, 0, str5);
            }
        };
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        ey4.a aVar = new ey4.a();
        aVar.s(w4Var.f172468b.f172494c.f172509g.f172329f);
        ds2.a0 a0Var = (ds2.a0) bv4.n0.c(ds2.a0.class);
        Context context2 = w4Var.f172468b.f172494c.f172508f;
        String str3 = w4Var.f172467a;
        ds2.t tVarA = ds2.t.a(gVar);
        tVarA.f215829e.f215830a = 3;
        ((b45.b0) a0Var).aa(context2, aVar, str3, tVarA);
    }
}
