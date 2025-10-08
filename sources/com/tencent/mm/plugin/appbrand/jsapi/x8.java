package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class x8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ y8 f78991d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f78992e;

    /* renamed from: f */
    public final /* synthetic */ c0 f78993f;

    /* renamed from: g */
    public final /* synthetic */ int f78994g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(y8 y8Var, JSONObject jSONObject, c0 c0Var, int i16) {
        super(1);
        this.f78991d = y8Var;
        this.f78992e = jSONObject;
        this.f78993f = c0Var;
        this.f78994g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        Object objM311constructorimpl;
        String paramsKey = (String) obj;
        kotlin.jvm.internal.o.g(paramsKey, "paramsKey");
        JSONObject jSONObject = this.f78992e;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(jSONObject.getString(paramsKey));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        String str = (String) objM311constructorimpl;
        if (str != null) {
            return str;
        }
        y8 y8Var = this.f78991d;
        y8Var.getClass();
        String str2 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 101);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        this.f78993f.a(this.f78994g, y8Var.u(str2, jSONObject2));
        return null;
    }
}
