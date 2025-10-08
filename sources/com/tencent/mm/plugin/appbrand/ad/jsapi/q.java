package com.tencent.mm.plugin.appbrand.ad.jsapi;

import android.text.TextUtils;
import com.tencent.mm.advertise.util.MagicAdPushMsg;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.m f70602d;

    /* renamed from: e */
    public final /* synthetic */ int f70603e;

    /* renamed from: f */
    public final /* synthetic */ r f70604f;

    public q(com.tencent.mm.plugin.appbrand.jsapi.m mVar, int i16, r rVar) {
        this.f70602d = mVar;
        this.f70603e = i16;
        this.f70604f = rVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) throws JSONException {
        JsApiGetAdPushMsg$AdPushMsgListWrapper jsApiGetAdPushMsg$AdPushMsgListWrapper = (JsApiGetAdPushMsg$AdPushMsgListWrapper) obj;
        JSONArray jSONArray = new JSONArray();
        boolean z16 = jsApiGetAdPushMsg$AdPushMsgListWrapper.f70579e;
        r rVar = this.f70604f;
        int i16 = this.f70603e;
        com.tencent.mm.plugin.appbrand.jsapi.m mVar = this.f70602d;
        if (!z16) {
            if (mVar != null) {
                rVar.getClass();
                String str = TextUtils.isEmpty("get msg error") ? "fail:internal error" : "get msg error";
                String str2 = z.f182616a;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("errno", 4);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
                }
                mVar.a(i16, rVar.u(str, jSONObject));
                return;
            }
            return;
        }
        for (MagicAdPushMsg magicAdPushMsg : jsApiGetAdPushMsg$AdPushMsgListWrapper.f70578d) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("opcode", magicAdPushMsg.f50535d);
            jSONObject2.put("aid", magicAdPushMsg.f50536e);
            jSONObject2.put("slotid", magicAdPushMsg.f50537f);
            jSONObject2.put("op_time", magicAdPushMsg.f50538g);
            jSONObject2.put("traceid", magicAdPushMsg.f50539h);
            jSONArray.put(jSONObject2);
        }
        if (mVar != null) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("msgData", jSONArray);
            rVar.getClass();
            String str3 = TextUtils.isEmpty(null) ? "ok" : null;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = z.f182616a;
            try {
                jSONObject3.put("errno", 0);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            mVar.a(i16, rVar.u(str3, jSONObject3));
        }
    }
}
