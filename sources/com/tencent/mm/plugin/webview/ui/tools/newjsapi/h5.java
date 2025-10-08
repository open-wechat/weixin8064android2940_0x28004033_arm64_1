package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class h5 implements xj.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f176090a;

    public h5(com.tencent.mm.ipcinvoker.r rVar) {
        this.f176090a = rVar;
    }

    @Override // xj.j
    public void a(boolean z16, String err_msg, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(err_msg, "err_msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenBizPublishImage", "publishCallback, success: " + z16 + ", err_msg: " + err_msg + ", extraInfo: " + jSONObject, null);
        if (z16) {
            return;
        }
        this.f176090a.a(new JsApiOpenBizPublishImage$IPCBizPublishImageRet(z16, err_msg, new IPCString(jSONObject != null ? jSONObject.toString() : null)));
    }
}
