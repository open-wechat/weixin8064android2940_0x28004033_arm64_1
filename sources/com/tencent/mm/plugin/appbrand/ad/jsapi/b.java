package com.tencent.mm.plugin.appbrand.ad.jsapi;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.m f70580d;

    /* renamed from: e */
    public final /* synthetic */ int f70581e;

    /* renamed from: f */
    public final /* synthetic */ c f70582f;

    public b(com.tencent.mm.plugin.appbrand.jsapi.m mVar, int i16, c cVar) {
        this.f70580d = mVar;
        this.f70581e = i16;
        this.f70582f = cVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        boolean z16 = ((IPCBoolean) obj).f64400d;
        c cVar = this.f70582f;
        int i16 = this.f70581e;
        com.tencent.mm.plugin.appbrand.jsapi.m mVar = this.f70580d;
        if (!z16) {
            if (mVar != null) {
                cVar.getClass();
                String str = TextUtils.isEmpty("db operation failed") ? "fail:internal error" : "db operation failed";
                String str2 = z.f182616a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errno", 4);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                mVar.a(i16, cVar.u(str, jSONObject));
                return;
            }
            return;
        }
        if (mVar != null) {
            cVar.getClass();
            String str3 = TextUtils.isEmpty(null) ? "ok" : null;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            mVar.a(i16, cVar.u(str3, jSONObject2));
        }
    }
}
