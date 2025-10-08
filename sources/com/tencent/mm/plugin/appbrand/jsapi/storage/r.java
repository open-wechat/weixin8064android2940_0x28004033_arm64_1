package com.tencent.mm.plugin.appbrand.jsapi.storage;

import com.tencent.mm.plugin.appbrand.appstorage.x1;
import h21.o0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiGetStorageInfoTask f78530d;

    /* renamed from: e */
    public final /* synthetic */ WeakReference f78531e;

    /* renamed from: f */
    public final /* synthetic */ int f78532f;

    /* renamed from: g */
    public final /* synthetic */ long f78533g;

    /* renamed from: h */
    public final /* synthetic */ o0 f78534h;

    /* renamed from: i */
    public final /* synthetic */ s f78535i;

    public r(s sVar, JsApiGetStorageInfoTask jsApiGetStorageInfoTask, WeakReference weakReference, int i16, long j16, o0 o0Var) {
        this.f78535i = sVar;
        this.f78530d = jsApiGetStorageInfoTask;
        this.f78531e = weakReference;
        this.f78532f = i16;
        this.f78533g = j16;
        this.f78534h = o0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        JsApiGetStorageInfoTask jsApiGetStorageInfoTask = this.f78530d;
        jsApiGetStorageInfoTask.r();
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) this.f78531e.get();
        if (lVar == null) {
            return;
        }
        s.C(this.f78535i, jsApiGetStorageInfoTask.f78448h, jsApiGetStorageInfoTask.f78449i, jsApiGetStorageInfoTask.f78450m, lVar, this.f78532f);
        ArrayList arrayList = jsApiGetStorageInfoTask.f78448h;
        int i16 = jsApiGetStorageInfoTask.f78449i * 1000;
        o0 o0Var = this.f78534h;
        this.f78535i.getClass();
        x1.a(1, 3, i16, arrayList == null ? 0 : arrayList.size(), System.currentTimeMillis() - this.f78533g, o0Var);
        jsApiGetStorageInfoTask.r();
    }
}
