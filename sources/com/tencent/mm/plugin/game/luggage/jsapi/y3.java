package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.mm.modelmulti.SourceImgInfo;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class y3 extends com.tencent.mm.plugin.webview.luggage.jsapi.q5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc.b f131364a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f131365b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x3 f131366c;

    public y3(x3 x3Var, zc.b bVar, JSONObject jSONObject) {
        this.f131366c = x3Var;
        this.f131364a = bVar;
        this.f131365b = jSONObject;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void a(String str, JSONObject jSONObject) {
        zc.b bVar = this.f131364a;
        if (jSONObject == null) {
            bVar.c(str, null);
            return;
        }
        bVar.e(jSONObject);
        String strOptString = jSONObject.optString(gl.d4.COL_LOCALID);
        this.f131366c.getClass();
        JSONObject jSONObject2 = this.f131365b;
        if (jSONObject2 == null) {
            return;
        }
        SourceImgInfo sourceImgInfo = new SourceImgInfo(jSONObject2.optString("url", ""), 1);
        ((com.tencent.mm.modelimage.z1) ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).ma()).getClass();
        sourceImgInfo.toString();
        com.tencent.mm.modelimage.z1.f67107a.z(strOptString, sourceImgInfo);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void b(String str, JSONObject jSONObject) {
    }
}
