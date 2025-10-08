package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class f extends h {
    private static final int CTRL_INDEX = 1203;
    private static final String NAME = "openWeComUserProfile";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.profile.h
    public AppBrandProxyUIProcessTask$ProcessRequest C(com.tencent.mm.plugin.appbrand.jsapi.l env, JSONObject data, int i16) throws JSONException {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(data.getString("dataUrl"));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        String str = (String) objM311constructorimpl;
        if (str != null) {
            int i17 = this.f77915g;
            String str2 = this.f77916h;
            return new UrlJumpToProfileRequest(str, i17, str2 != null ? str2 : "");
        }
        m2.e("MicroMsg.AppBrand.OpenWeComUserProfile", "invoke, dataUrl is null", null);
        String str3 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        String str4 = str3 != null ? str3 : "";
        String str5 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 101);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        env.a(i16, u(str4, jSONObject));
        return null;
    }
}
