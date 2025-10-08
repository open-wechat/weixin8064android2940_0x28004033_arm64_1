package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a5 extends q5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q5 f172221a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JSONObject f172222b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Intent f172223c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f172224d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f172225e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j4 f172226f;

    public a5(j4 j4Var, q5 q5Var, JSONObject jSONObject, Intent intent, Context context, String str) {
        this.f172226f = j4Var;
        this.f172221a = q5Var;
        this.f172222b = jSONObject;
        this.f172223c = intent;
        this.f172224d = context;
        this.f172225e = str;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void a(String str, JSONObject jSONObject) {
        boolean zK0 = x8.K0(str);
        q5 q5Var = this.f172221a;
        if (!zK0 || jSONObject == null) {
            q5Var.a(str, null);
            return;
        }
        String strOptString = jSONObject.optString("imgPath");
        j4 j4Var = this.f172226f;
        j4Var.f172329f = strOptString;
        if (x8.K0(strOptString)) {
            q5Var.a("imgPath is null", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("img_path", j4Var.f172329f);
        JSONObject jSONObjectOptJSONObject = this.f172222b.optJSONObject("tailInfo");
        if (jSONObjectOptJSONObject != null) {
            map.put("tail_url", jSONObjectOptJSONObject.optString("url", ""));
        }
        String str2 = j4Var.f172329f;
        Intent intent = this.f172223c;
        intent.putExtra("image_path", str2);
        intent.putExtra("webview_params", map);
        this.f172226f.n(this.f172223c, this.f172224d, this.f172222b, map, this.f172225e, this.f172221a);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.q5
    public void b(String str, JSONObject jSONObject) {
    }
}
