package com.tencent.mm.plugin.appbrand.jsapi.biz;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h0 implements xj.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f75481a;

    public h0(com.tencent.mm.ipcinvoker.r rVar) {
        this.f75481a = rVar;
    }

    @Override // xj.j
    public void a(boolean z16, String err_msg, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(err_msg, "err_msg");
        m2.j("MicroMsg.JsApiOpenBizPublishImageForAppBrand", "publishCallback, success: " + z16 + ", err_msg: " + err_msg + ", extraInfo: " + jSONObject, null);
        if (z16) {
            return;
        }
        this.f75481a.a(new JsApiOpenBizPublishImageForAppBrand$IPCBizPublishImageAppBrandRet(z16, err_msg, new IPCString(jSONObject != null ? jSONObject.toString() : null)));
    }
}
