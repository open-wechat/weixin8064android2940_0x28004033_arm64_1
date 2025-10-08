package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.view.MenuItem;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsApiChooseMedia$ChooseRequest f76969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76970e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ JSONObject f76971f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f76972g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x3 f76973h;

    public g3(x3 x3Var, JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        this.f76973h = x3Var;
        this.f76969d = jsApiChooseMedia$ChooseRequest;
        this.f76970e = lVar;
        this.f76971f = jSONObject;
        this.f76972g = i16;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        int i17 = this.f76972g;
        JSONObject jSONObject = this.f76971f;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76970e;
        x3 x3Var = this.f76973h;
        JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest = this.f76969d;
        if (itemId == 1) {
            jsApiChooseMedia$ChooseRequest.f76805e = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "reset toAlbum to false", null);
            x3Var.C(lVar, jSONObject, i17, jsApiChooseMedia$ChooseRequest);
        } else {
            if (itemId != 2) {
                return;
            }
            jsApiChooseMedia$ChooseRequest.f76806f = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "reset toCamera to false", null);
            x3Var.C(lVar, jSONObject, i17, jsApiChooseMedia$ChooseRequest);
        }
    }
}
