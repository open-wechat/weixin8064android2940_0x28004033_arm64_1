package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.os.Bundle;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class c5 implements sj1.a0 {

    /* renamed from: a */
    public final /* synthetic */ long f175915a;

    /* renamed from: b */
    public final /* synthetic */ Bundle f175916b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f175917c;

    public c5(long j16, Bundle bundle, com.tencent.mm.ipcinvoker.r rVar) {
        this.f175915a = j16;
        this.f175916b = bundle;
        this.f175917c = rVar;
    }

    @Override // sj1.a0
    public void a(List list) throws JSONException {
        ql3.f.INSTANCE.t(1454L, 191L, 1L);
        sj1.f0 f0Var = (sj1.f0) rg0.j1.s(sj1.f0.class);
        long j16 = this.f175915a;
        ((rj1.c1) f0Var).getClass();
        com.tencent.mm.plugin.brandservice.ui.timeline.preload.x2 x2Var = com.tencent.mm.plugin.brandservice.ui.timeline.preload.x2.f89097a;
        ((rd5.t0) rd5.t0.f344539d).h(new com.tencent.mm.plugin.brandservice.ui.timeline.preload.w2(j16), "MicroMsg.WebPrefetcherCallbackManager");
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sj1.d0 d0Var = (sj1.d0) it.next();
                int i16 = d0Var.f356778b;
                JSONObject jSONObject = new JSONObject();
                sj1.b0 b0Var = d0Var.f356777a;
                String str = b0Var != null ? b0Var.f356750a : null;
                if (str == null) {
                    str = "";
                }
                jSONObject.put("url", str);
                jSONObject.put("result", d0Var.f356778b);
                jSONArray.put(jSONObject);
            }
        }
        String string = jSONArray.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOnWebPageUrlExposed", "onPrefetchResult result: %s", string);
        Bundle bundle = this.f175916b;
        bundle.putString("url_result", string);
        com.tencent.mm.ipcinvoker.r rVar = this.f175917c;
        if (rVar != null) {
            rVar.a(bundle);
        }
    }
}
