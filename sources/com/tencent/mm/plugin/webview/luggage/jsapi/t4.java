package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.view.MenuItem;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class t4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f172431d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f172432e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f172433f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z4 f172434g;

    public t4(z4 z4Var, JSONObject jSONObject, String str, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        this.f172434g = z4Var;
        this.f172431d = jSONObject;
        this.f172432e = str;
        this.f172433f = i1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int itemId = menuItem.getItemId();
        f5 f5Var = f5.GAME_SHARE_TYPE_IMG;
        String str = this.f172432e;
        z4 z4Var = this.f172434g;
        JSONObject jSONObject = this.f172431d;
        if (itemId == 1) {
            j4 j4Var = z4Var.f172509g;
            f5 f5Var2 = j4Var.f172328e;
            q5 q5Var = z4Var.f172507e;
            Context context = z4Var.f172508f;
            if (f5Var2 == f5Var) {
                j4.g(j4Var, context, jSONObject, str, q5Var);
            } else {
                if (!j4.h(j4Var, context, jSONObject, q5Var, false)) {
                    j4.g(z4Var.f172509g, context, jSONObject, str, q5Var);
                }
                com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 20, 2001, 2, 2, 0, this.f172432e);
            }
        } else if (itemId == 2) {
            j4 j4Var2 = z4Var.f172509g;
            f5 f5Var3 = j4Var2.f172328e;
            q5 q5Var2 = z4Var.f172507e;
            Context context2 = z4Var.f172508f;
            if (f5Var3 == f5Var) {
                j4.i(j4Var2, context2, jSONObject, str, q5Var2);
            } else if (!j4.h(j4Var2, context2, jSONObject, q5Var2, true)) {
                j4.i(z4Var.f172509g, context2, jSONObject, str, q5Var2);
            }
            com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 20, 2001, 3, 2, 0, this.f172432e);
        } else {
            z4Var.f172509g.getClass();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(gl.d4.COL_ID, itemId - 1000);
            } catch (JSONException unused) {
            }
            q5 q5Var3 = z4Var.f172507e;
            q5Var3.b("onShareCustomMenuItemClick", jSONObject2);
            q5Var3.a(null, null);
        }
        this.f172433f.t();
    }
}
