package com.tencent.mm.plugin.webview.luggage.jsapi;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class y4 implements nj4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JSONObject f172492a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f172493b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z4 f172494c;

    public y4(z4 z4Var, JSONObject jSONObject, String str) {
        this.f172494c = z4Var;
        this.f172492a = jSONObject;
        this.f172493b = str;
    }

    @Override // nj4.o
    public void a(String str, JSONObject jSONObject) throws JSONException {
        z4 z4Var = this.f172494c;
        j4 j4Var = z4Var.f172509g;
        f5 f5Var = j4Var.f172328e;
        f5 f5Var2 = f5.GAME_SHARE_TYPE_IMG;
        JSONObject jSONObject2 = this.f172492a;
        if (f5Var == f5Var2) {
            j4Var.k(jSONObject2, z4Var.f172508f, new w4(this, str));
        } else {
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("friend");
            if (jSONObjectOptJSONObject != null) {
                nj4.u.b(z4Var.f172508f, str, jSONObjectOptJSONObject.optString("link"), jSONObjectOptJSONObject, z4Var.f172507e, new x4(this));
            }
        }
        com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 20, 2001, 2, 2, 0, this.f172493b);
    }
}
