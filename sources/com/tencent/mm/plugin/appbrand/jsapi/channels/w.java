package com.tencent.mm.plugin.appbrand.jsapi.channels;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class w extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 984;
    private static final String NAME = "openChannelsPostPage";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String string;
        if (lVar == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsPostPage", "invoke, env is null", null);
            return;
        }
        Context f139119d = lVar.getF139119d();
        if (f139119d == null) {
            m2.s("MicroMsg.AppBrand.JsApiOpenChannelsPostPage", "invoke, context is null", null);
            lVar.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        if (jSONObject == null || (string = jSONObject.toString()) == null) {
            string = "";
        }
        OpenChannelsPostPageRequest openChannelsPostPageRequest = new OpenChannelsPostPageRequest(string);
        v vVar = v.f75741a;
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, openChannelsPostPageRequest, vVar, null);
        lVar.a(i16, o("ok"));
    }
}
