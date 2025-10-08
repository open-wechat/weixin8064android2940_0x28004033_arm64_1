package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessResult;
import com.tencent.mm.plugin.appbrand.t8;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class e2 implements com.tencent.mm.plugin.appbrand.ipc.u {

    /* renamed from: a */
    public final /* synthetic */ t8 f74979a;

    /* renamed from: b */
    public final /* synthetic */ int f74980b;

    /* renamed from: c */
    public final /* synthetic */ f2 f74981c;

    public e2(t8 t8Var, int i16, f2 f2Var) {
        this.f74979a = t8Var;
        this.f74980b = i16;
        this.f74981c = f2Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.u
    public void onReceiveResult(AppBrandProxyUIProcessTask$ProcessResult appBrandProxyUIProcessTask$ProcessResult) {
        String string;
        JsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse jsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse = (JsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse) appBrandProxyUIProcessTask$ProcessResult;
        HashMap map = new HashMap(2);
        boolean z16 = jsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse != null && jsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse.f74890e == 0;
        f2 f2Var = this.f74981c;
        int i16 = this.f74980b;
        t8 t8Var = this.f74979a;
        if (z16) {
            map.put("mobileTicket", jsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse.f74889d);
            f2Var.getClass();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            t8Var.a(i16, f2Var.t("ok", map));
            return;
        }
        if (jsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse == null || (string = Integer.valueOf(jsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse.f74890e).toString()) == null) {
            string = "";
        }
        map.put("errCode", string);
        StringBuilder sb6 = new StringBuilder("fail errCode:  ");
        sb6.append(jsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse != null ? Integer.valueOf(jsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse.f74890e) : null);
        sb6.append(" errMsg: ");
        sb6.append(jsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse != null ? jsApiGetPhoneNumberForFakeNative$GetPhoneNumResponse.f74891f : null);
        String string2 = sb6.toString();
        f2Var.getClass();
        if (string2 == null) {
            string2 = "fail:jsapi invalid request data";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", 101);
        t8Var.a(i16, f2Var.t(string2, map));
    }
}
