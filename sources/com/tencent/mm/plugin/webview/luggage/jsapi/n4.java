package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class n4 extends q5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q5 f172373a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f172374b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f172375c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j4 f172376d;

    public n4(j4 j4Var, q5 q5Var, Intent intent, Context context) {
        this.f172376d = j4Var;
        this.f172373a = q5Var;
        this.f172374b = intent;
        this.f172375c = context;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void a(String str, JSONObject jSONObject) {
        boolean zK0 = x8.K0(str);
        q5 q5Var = this.f172373a;
        if (!zK0 || jSONObject == null) {
            q5Var.a(str, null);
            return;
        }
        String strOptString = jSONObject.optString("imgPath");
        j4 j4Var = this.f172376d;
        j4Var.f172329f = strOptString;
        if (x8.K0(j4Var.f172329f)) {
            q5Var.a("imgPath is null", null);
            return;
        }
        Intent intent = this.f172374b;
        intent.putExtra("Ksnsupload_type", 0);
        intent.putExtra("sns_kemdia_path", j4Var.f172329f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "doTimeline, start activity", null);
        oq4.l.o(this.f172375c, "sns", ".ui.SnsUploadUI", this.f172374b, 2, false);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void b(String str, JSONObject jSONObject) {
    }
}
