package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.scanner.i1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class j implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ t8 f78056a;

    /* renamed from: b */
    public final /* synthetic */ int f78057b;

    /* renamed from: c */
    public final /* synthetic */ k f78058c;

    public j(k kVar, t8 t8Var, int i16) {
        this.f78058c = kVar;
        this.f78056a = t8Var;
        this.f78057b = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) throws JSONException {
        k.f78059g = false;
        if (i16 != (this.f78058c.hashCode() & 65535)) {
            return false;
        }
        m2.j("MicroMsg.JsApiOpenQRCode", "onActivityResult requestCode:%d  resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i17 != -1) {
            if (i17 != 0) {
                this.f78056a.a(this.f78057b, this.f78058c.o("fail"));
            } else {
                this.f78056a.a(this.f78057b, this.f78058c.o("cancel"));
            }
        } else {
            if (intent == null) {
                m2.e("MicroMsg.JsApiOpenQRCode", "data is null, err", null);
                this.f78056a.a(this.f78057b, this.f78058c.o("fail:unknown err"));
                return true;
            }
            HashMap map = new HashMap();
            String stringExtra = intent.getStringExtra("key_scan_result");
            String stringExtra2 = intent.getStringExtra("key_scan_result_code_name");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("scan_type", i1.c(stringExtra2) ? "qrcode" : "barcode");
                jSONObject.put("scan_result", stringExtra);
            } catch (JSONException e16) {
                m2.n("MicroMsg.JsApiOpenQRCode", e16, "", new Object[0]);
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("scan_code", jSONObject);
            } catch (JSONException e17) {
                m2.n("MicroMsg.JsApiOpenQRCode", e17, "", new Object[0]);
            }
            map.put("resultStr", jSONObject2.toString());
            this.f78056a.a(this.f78057b, this.f78058c.r("ok", map));
        }
        return true;
    }
}
