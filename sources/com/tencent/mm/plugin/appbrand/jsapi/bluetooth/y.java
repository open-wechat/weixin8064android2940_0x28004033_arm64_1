package com.tencent.mm.plugin.appbrand.jsapi.bluetooth;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75636d;

    /* renamed from: e */
    public final /* synthetic */ int f75637e;

    /* renamed from: f */
    public final /* synthetic */ z f75638f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(com.tencent.mm.plugin.appbrand.y yVar, int i16, z zVar) {
        super(1);
        this.f75636d = yVar;
        this.f75637e = i16;
        this.f75638f = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String str;
        String str2;
        Object value = ((Result) obj).getValue();
        Result.m319toStringimpl(value);
        boolean zM318isSuccessimpl = Result.m318isSuccessimpl(value);
        z zVar = this.f75638f;
        int i16 = this.f75637e;
        com.tencent.mm.plugin.appbrand.y yVar = this.f75636d;
        if (zM318isSuccessimpl) {
            zVar.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, zVar.u(str2, jSONObject));
        } else {
            zVar.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            yVar.a(i16, zVar.u(str2, jSONObject2));
        }
        return oh5.f0.f319900a;
    }
}
