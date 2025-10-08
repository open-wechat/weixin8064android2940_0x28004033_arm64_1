package com.tencent.mm.plugin.appbrand.jsapi.channels.mbjsapi;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.appbrand.ipc.u;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e implements u {

    /* renamed from: a */
    public final /* synthetic */ l f75726a;

    /* renamed from: b */
    public final /* synthetic */ int f75727b;

    /* renamed from: c */
    public final /* synthetic */ f f75728c;

    public e(l lVar, int i16, f fVar) {
        this.f75726a = lVar;
        this.f75727b = i16;
        this.f75728c = fVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) throws JSONException {
        JsApiOpenChannelsActivityMB$EnterChannelActivityResult jsApiOpenChannelsActivityMB$EnterChannelActivityResult = (JsApiOpenChannelsActivityMB$EnterChannelActivityResult) appBrandProxyUIProcessTask$ProcessResult;
        if (jsApiOpenChannelsActivityMB$EnterChannelActivityResult == null) {
            m2.s("JsApiOpenChannelsActivityMB", "onReceiveResult#IProcessResultReceiver, result is null", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("onReceiveResult#IProcessResultReceiver, errCode: ");
        int i16 = jsApiOpenChannelsActivityMB$EnterChannelActivityResult.f75724d;
        sb6.append(i16);
        m2.j("JsApiOpenChannelsActivityMB", sb6.toString(), null);
        f fVar = this.f75728c;
        int i17 = this.f75727b;
        l lVar = this.f75726a;
        if (i16 != 0) {
            lVar.a(i17, fVar.o("fail:errCode from finder:" + i16));
            return;
        }
        fVar.getClass();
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
        lVar.a(i17, fVar.u(str, jSONObject));
    }
}
