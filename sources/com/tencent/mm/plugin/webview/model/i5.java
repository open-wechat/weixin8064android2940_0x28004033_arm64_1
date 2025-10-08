package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public abstract class i5 {
    public static String a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewJSSDKConstants", "genLocalIdByFilePath, file path is \uff1a%s", str);
        if (x8.K0(str)) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("weixin://resourceid/");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b(str.getBytes()));
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewJSSDKConstants", "gen local id by filepath, filepath : %s, localid : %s", str, string);
        return string;
    }
}
