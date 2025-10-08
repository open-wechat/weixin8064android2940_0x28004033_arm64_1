package com.tencent.mm.plugin.appbrand.jsapi;

import wq4.fr3;
import wq4.ls3;

/* loaded from: classes8.dex */
public class ob implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d */
    public final /* synthetic */ JsApiRefreshSession$RefreshSessionTask f77592d;

    public ob(JsApiRefreshSession$RefreshSessionTask jsApiRefreshSession$RefreshSessionTask) {
        this.f77592d = jsApiRefreshSession$RefreshSessionTask;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        fr3 fr3Var;
        JsApiRefreshSession$RefreshSessionTask jsApiRefreshSession$RefreshSessionTask = this.f77592d;
        if (i16 != 0 || i17 != 0) {
            jsApiRefreshSession$RefreshSessionTask.f74181o = 0;
            jsApiRefreshSession$RefreshSessionTask.f74184r = "cgi fail";
            jsApiRefreshSession$RefreshSessionTask.c();
            return 0;
        }
        ls3 ls3Var = (ls3) oVar.f66621b.f66604a;
        if (ls3Var == null || (fr3Var = ls3Var.f404367d) == null) {
            jsApiRefreshSession$RefreshSessionTask.f74181o = 0;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRefreshSession", "JSRefreshSessionRequest failed, response is null!", null);
            jsApiRefreshSession$RefreshSessionTask.c();
        } else {
            int i18 = fr3Var.f399330d;
            jsApiRefreshSession$RefreshSessionTask.f74180n = i18;
            jsApiRefreshSession$RefreshSessionTask.f74184r = fr3Var.f399331e;
            if (i18 == 0) {
                jsApiRefreshSession$RefreshSessionTask.f74179m = ls3Var.f404368e;
                jsApiRefreshSession$RefreshSessionTask.f74180n = i18;
                jsApiRefreshSession$RefreshSessionTask.f74181o = 1;
                jsApiRefreshSession$RefreshSessionTask.c();
            } else {
                jsApiRefreshSession$RefreshSessionTask.f74180n = i18;
                jsApiRefreshSession$RefreshSessionTask.f74181o = 2;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiRefreshSession", "JSRefreshSessionRequest ERROR %s", str);
                jsApiRefreshSession$RefreshSessionTask.c();
            }
        }
        return 0;
    }
}
