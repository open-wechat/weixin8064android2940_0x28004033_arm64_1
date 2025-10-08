package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.utils.w3;
import com.tencent.mm.protocal.protobuf.GetProfileInfoResponse;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class k implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77917a;

    /* renamed from: b */
    public final /* synthetic */ int f77918b;

    /* renamed from: c */
    public final /* synthetic */ l f77919c;

    public k(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, l lVar2) {
        this.f77917a = lVar;
        this.f77918b = i16;
        this.f77919c = lVar2;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) throws IllegalAccessException, JSONException, SecurityException, IllegalArgumentException {
        com.tencent.mm.protobuf.f fVar;
        l lVar = this.f77919c;
        int i18 = this.f77918b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = this.f77917a;
        if (i16 == 0 && i17 == 0 && oVar != null && (fVar = oVar.f66621b.f66604a) != null && (fVar instanceof GetProfileInfoResponse)) {
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.GetProfileInfoResponse");
            Map mapA = w3.a(1, (GetProfileInfoResponse) fVar);
            HashMap map = new HashMap();
            map.put("response", mapA);
            lVar.getClass();
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            lVar2.a(i18, lVar.t("ok", map));
            return;
        }
        m2.e("MicroMsg.operateWxappCGI", "handleGetProfileInfo error, errMsg: %s", str);
        lVar.getClass();
        String str3 = TextUtils.isEmpty(null) ? "fail:cgi failed for response null" : null;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 109);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar2.a(i18, lVar.u(str3, jSONObject));
    }
}
