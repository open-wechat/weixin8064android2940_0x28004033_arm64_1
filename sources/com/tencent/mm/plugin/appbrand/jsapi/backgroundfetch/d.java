package com.tencent.mm.plugin.appbrand.jsapi.backgroundfetch;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d implements r {

    /* renamed from: d */
    public final /* synthetic */ l f75378d;

    /* renamed from: e */
    public final /* synthetic */ int f75379e;

    /* renamed from: f */
    public final /* synthetic */ g f75380f;

    public d(g gVar, l lVar, int i16) {
        this.f75380f = gVar;
        this.f75378d = lVar;
        this.f75379e = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        IPCBoolean iPCBoolean = (IPCBoolean) obj;
        g gVar = this.f75380f;
        int i16 = this.f75379e;
        l lVar = this.f75378d;
        if (iPCBoolean == null || !iPCBoolean.f64400d) {
            m2.j("MicroMsg.AppBrand.JsApiSetBackgroundFetchToken", "setBackgroundFetchToken fail", null);
            lVar.a(i16, gVar.o("fail"));
            return;
        }
        m2.j("MicroMsg.AppBrand.JsApiSetBackgroundFetchToken", "setBackgroundFetchToken success", null);
        gVar.getClass();
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(i16, gVar.u(str, jSONObject));
    }
}
