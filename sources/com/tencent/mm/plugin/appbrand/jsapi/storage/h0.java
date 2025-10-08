package com.tencent.mm.plugin.appbrand.jsapi.storage;

import com.tencent.mm.plugin.appbrand.appstorage.x1;
import com.tencent.mm.plugin.appbrand.appstorage.z1;
import h21.o0;

/* loaded from: classes8.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i0 f78496d;

    /* renamed from: e */
    public final /* synthetic */ JsApiSetStorageTask f78497e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f78498f;

    /* renamed from: g */
    public final /* synthetic */ int f78499g;

    /* renamed from: h */
    public final /* synthetic */ String f78500h;

    /* renamed from: i */
    public final /* synthetic */ String f78501i;

    /* renamed from: m */
    public final /* synthetic */ long f78502m;

    /* renamed from: n */
    public final /* synthetic */ o0 f78503n;

    /* renamed from: o */
    public final /* synthetic */ j0 f78504o;

    public h0(j0 j0Var, i0 i0Var, JsApiSetStorageTask jsApiSetStorageTask, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str, String str2, long j16, o0 o0Var) {
        this.f78504o = j0Var;
        this.f78496d = i0Var;
        this.f78497e = jsApiSetStorageTask;
        this.f78498f = lVar;
        this.f78499g = i16;
        this.f78500h = str;
        this.f78501i = str2;
        this.f78502m = j16;
        this.f78503n = o0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        JsApiSetStorageTask jsApiSetStorageTask = this.f78497e;
        i0 i0Var = this.f78496d;
        if (i0Var != null) {
            this.f78498f.a(this.f78499g, ((f0) i0Var).f78483a.o(jsApiSetStorageTask.f78477t));
        }
        int iB = z1.b(this.f78500h, this.f78501i);
        o0 o0Var = this.f78503n;
        this.f78504o.getClass();
        x1.a(1, 1, iB, 1, System.currentTimeMillis() - this.f78502m, o0Var);
        jsApiSetStorageTask.r();
    }
}
