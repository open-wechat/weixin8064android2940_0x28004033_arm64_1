package com.tencent.mm.plugin.appbrand;

import com.tencent.mm.plugin.appbrand.jsapi.storage.JsApiClearStorageTask;

/* loaded from: classes8.dex */
public class af implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f70634d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f70635e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f70636f;

    public af(String str, int i16, String str2) {
        this.f70634d = str;
        this.f70635e = i16;
        this.f70636f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SinglePageModeLogic", "cleanData", null);
        s11.e eVar = (s11.e) bv4.n0.c(s11.e.class);
        String str = this.f70634d;
        try {
            com.tencent.mm.plugin.appbrand.jsapi.file.f2.k(rj.v.a(eVar.t3(str)), str).cleanupDirectory();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SinglePageModeLogic", "clean SinglePageNotFlattern appId=%s e=%s", str, e16);
        }
        int i16 = this.f70635e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SinglePageModeLogic", "cleanStorage scheme:%d", Integer.valueOf(i16));
        boolean zA = h21.o0.a(i16);
        String str2 = this.f70636f;
        if (zA) {
            ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).b(str, i16, str2).b(2, str);
        } else if (i16 == 3) {
            ((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).b(str, i16, str2).b(2, str);
            JsApiClearStorageTask jsApiClearStorageTask = new JsApiClearStorageTask();
            jsApiClearStorageTask.f78444f = str;
            jsApiClearStorageTask.f78445g = 2;
            jsApiClearStorageTask.e();
        } else {
            JsApiClearStorageTask jsApiClearStorageTask2 = new JsApiClearStorageTask();
            jsApiClearStorageTask2.f78444f = str;
            jsApiClearStorageTask2.f78445g = 2;
            jsApiClearStorageTask2.e();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SinglePageModeLogic", "cleanData done", null);
    }
}
