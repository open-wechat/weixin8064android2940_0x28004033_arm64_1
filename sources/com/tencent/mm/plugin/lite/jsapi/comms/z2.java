package com.tencent.mm.plugin.lite.jsapi.comms;

import java.net.URI;
import java.net.URISyntaxException;

/* loaded from: classes6.dex */
public class z2 extends com.tencent.mm.plugin.lite.api.p {
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    @Override // qc.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(java.lang.String r20, org.json.JSONObject r21, boolean r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.jsapi.comms.z2.a(java.lang.String, org.json.JSONObject, boolean):void");
    }

    public String y(String str) {
        try {
            URI uri = new URI(str);
            String fragment = uri.getFragment();
            return new URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), uri.getPort(), uri.getPath(), uri.getQuery(), (fragment == null || fragment.isEmpty()) ? "wechat_pay" : fragment.concat("&wechat_pay")).toString();
        } catch (URISyntaxException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiLogin", "url parse error, URISyntaxException: ", e16);
            return str;
        }
    }

    public boolean z(String str) {
        try {
            String fragment = new URI(str).getFragment();
            if (fragment != null) {
                for (String str2 : fragment.split("&")) {
                    if (str2.equals("wechat_pay")) {
                        com.tencent.mm.sdk.platformtools.m2.s("LiteAppJsApiLogin", "url has pay fragment", null);
                        return true;
                    }
                }
            }
            return false;
        } catch (URISyntaxException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiLogin", "url parse error, URISyntaxException: ", e16);
            return false;
        }
    }
}
