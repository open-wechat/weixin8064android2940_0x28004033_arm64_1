package com.tencent.mm.plugin.appbrand.jsapi;

import java.util.HashMap;

/* loaded from: classes.dex */
public class v2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask f78583d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.t8 f78584e;

    /* renamed from: f */
    public final /* synthetic */ int f78585f;

    /* renamed from: g */
    public final /* synthetic */ x2 f78586g;

    public v2(x2 x2Var, JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask, com.tencent.mm.plugin.appbrand.t8 t8Var, int i16) {
        this.f78586g = x2Var;
        this.f78583d = jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask;
        this.f78584e = t8Var;
        this.f78585f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        JsApiAddNativeDownloadTask$AddNativeDownloadTaskTask jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask = this.f78583d;
        jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.r();
        HashMap map = new HashMap();
        int i16 = jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.f74078f;
        x2 x2Var = this.f78586g;
        int i17 = this.f78585f;
        com.tencent.mm.plugin.appbrand.t8 t8Var = this.f78584e;
        if (i16 == 0) {
            t8Var.a(i17, x2Var.o("fail:cancel"));
            return;
        }
        if (i16 == 1) {
            t8Var.a(i17, x2Var.o("fail:download fail"));
        } else {
            if (i16 != 2) {
                return;
            }
            map.put("download_id", Long.valueOf(jsApiAddNativeDownloadTask$AddNativeDownloadTaskTask.f74079g));
            t8Var.a(i17, x2Var.r("ok", map));
        }
    }
}
