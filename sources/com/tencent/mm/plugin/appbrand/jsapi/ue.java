package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;

/* loaded from: classes8.dex */
public abstract class ue {
    public static void a(com.tencent.mm.plugin.appbrand.jsruntime.t tVar, String str, String str2, int i16) {
        if (TextUtils.isEmpty(str2)) {
            str2 = "{}";
        }
        str2.length();
        tVar.evaluateJavascript(String.format("typeof WeixinJSBridge !== 'undefined' && WeixinJSBridge.subscribeHandler('%s', %s)", str, str2), new te());
    }
}
