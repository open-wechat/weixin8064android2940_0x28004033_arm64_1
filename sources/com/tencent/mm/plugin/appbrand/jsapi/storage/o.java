package com.tencent.mm.plugin.appbrand.jsapi.storage;

import com.tencent.mm.plugin.appbrand.appstorage.x1;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import com.tencent.mm.sdk.platformtools.m2;
import h21.o0;

/* loaded from: classes8.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiGetStorageTask f78514d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78515e;

    /* renamed from: f */
    public final /* synthetic */ int f78516f;

    /* renamed from: g */
    public final /* synthetic */ String f78517g;

    /* renamed from: h */
    public final /* synthetic */ long f78518h;

    /* renamed from: i */
    public final /* synthetic */ o0 f78519i;

    /* renamed from: m */
    public final /* synthetic */ long f78520m;

    /* renamed from: n */
    public final /* synthetic */ p f78521n;

    public o(p pVar, JsApiGetStorageTask jsApiGetStorageTask, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str, long j16, o0 o0Var, long j17) {
        this.f78521n = pVar;
        this.f78514d = jsApiGetStorageTask;
        this.f78515e = lVar;
        this.f78516f = i16;
        this.f78517g = str;
        this.f78518h = j16;
        this.f78519i = o0Var;
        this.f78520m = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        JsApiGetStorageTask jsApiGetStorageTask = this.f78514d;
        String str = jsApiGetStorageTask.f78460q;
        p.C(this.f78521n, str == null ? "fail:data not found" : "ok", str, jsApiGetStorageTask.f78461r, this.f78515e, this.f78516f);
        int iB = z1.b(this.f78517g, jsApiGetStorageTask.f78460q);
        o0 o0Var = this.f78519i;
        this.f78521n.getClass();
        x1.a(1, 2, iB, 1, System.currentTimeMillis() - this.f78518h, o0Var);
        jsApiGetStorageTask.r();
        m2.j("MicroMsg.JsApiGetStorage", "getStorage: %s, time: %d", jsApiGetStorageTask.f78459p, Long.valueOf(System.currentTimeMillis() - this.f78520m));
    }
}
