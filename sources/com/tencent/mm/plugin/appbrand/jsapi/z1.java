package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Intent;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes.dex */
public class z1 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ c0 f79019a;

    /* renamed from: b */
    public final /* synthetic */ a2 f79020b;

    public z1(a2 a2Var, c0 c0Var) {
        this.f79020b = a2Var;
        this.f79019a = c0Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        JSONArray jSONArray;
        a2 a2Var = this.f79020b;
        if (i16 != a2Var.f74260g) {
            return false;
        }
        c0 c0Var = this.f79019a;
        if (i17 == -1) {
            if (intent == null) {
                c0Var.a(a2Var.f74261h, a2Var.o("fail:internal error"));
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddCard", "location result is empty!", null);
                return true;
            }
            HashMap map = new HashMap();
            try {
                jSONArray = new JSONArray(intent.getStringExtra("card_list"));
            } catch (JSONException e16) {
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddCard", "parse fail result:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
                jSONArray = null;
            }
            if (jSONArray != null) {
                map.put("cardList", jSONArray);
                c0Var.a(a2Var.f74261h, a2Var.r("ok", map));
            } else {
                c0Var.a(a2Var.f74261h, a2Var.r("fail: cardList is empty", map));
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddCard", "add card result is fail! cardList is empty", null);
            }
        } else if (i17 == 0) {
            c0Var.a(a2Var.f74261h, a2Var.o("cancel"));
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAddCard", "add card result is cancel!", null);
        } else {
            int intExtra = intent != null ? intent.getIntExtra("result_code", 2) : 2;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddCard", "mmSetOnActivityResultCallback ret_code:%d", Integer.valueOf(intExtra));
            if (intExtra == 2) {
                c0Var.a(a2Var.f74261h, a2Var.o("fail:internal error"));
            } else {
                c0Var.a(a2Var.f74261h, a2Var.o("cancel"));
            }
        }
        return true;
    }
}
