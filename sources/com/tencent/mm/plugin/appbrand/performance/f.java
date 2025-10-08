package com.tencent.mm.plugin.appbrand.performance;

import android.os.Process;
import com.tencent.luggage.sdk.config.AppBrandSysConfigLU;
import com.tencent.mm.plugin.appbrand.jsapi.storage.GetStorageSizeTask;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import zc1.k0;

/* loaded from: classes8.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final ge.n f82244d;

    /* renamed from: e, reason: collision with root package name */
    public final String f82245e;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f82250m;

    /* renamed from: o, reason: collision with root package name */
    public t f82252o;

    /* renamed from: f, reason: collision with root package name */
    public volatile double f82246f = 0.0d;

    /* renamed from: g, reason: collision with root package name */
    public volatile int f82247g = 4;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f82248h = true;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f82249i = false;

    /* renamed from: p, reason: collision with root package name */
    public final v0 f82253p = new e(this);

    /* renamed from: n, reason: collision with root package name */
    public final o f82251n = new o(Process.myPid());

    public f(ge.n nVar) {
        this.f82250m = false;
        this.f82244d = nVar;
        this.f82245e = nVar.f70470m;
        this.f82250m = false;
    }

    public void a() {
    }

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }

    public void f() {
        int iA0 = x8.a0(a3.f181960a);
        h.e(this.f82244d, 102, iA0 + "m");
        m.a(this.f82245e, "Hardware", "MEMORY", (double) iA0);
    }

    public void g() {
        if (!this.f82250m) {
            c cVar = new c(this);
            t tVar = new t();
            this.f82252o = tVar;
            tVar.f82285g = 100L;
            tVar.f82287i = cVar;
        }
        this.f82248h = true;
        k0.a().postToWorker(this);
        x0.a(this.f82245e, this.f82253p);
        t tVar2 = this.f82252o;
        if (tVar2 != null) {
            tVar2.a();
        }
    }

    public void h() {
        this.f82248h = false;
        x0.e(this.f82245e, this.f82253p);
        t tVar = this.f82252o;
        if (tVar != null) {
            tVar.b();
        }
        o oVar = this.f82251n;
        if (oVar != null) {
            oVar.close();
        }
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        if (this.f82244d.q0()) {
            return;
        }
        if (this.f82248h && !this.f82249i) {
            double dB = this.f82251n.b();
            h.e(this.f82244d, 101, ((int) dB) + "%");
            m.a(this.f82245e, "Hardware", "CPU", dB);
            f();
            e();
            b();
            a();
            d();
            c();
            this.f82247g++;
            if (this.f82247g >= 4) {
                this.f82247g = 0;
                ge.n nVar = this.f82244d;
                AppBrandSysConfigLU appBrandSysConfigLUI0 = nVar.i0();
                if (appBrandSysConfigLUI0 != null) {
                    int i16 = appBrandSysConfigLUI0.f258278s;
                    String str = this.f82245e;
                    if (i16 == 1) {
                        GetStorageSizeTask getStorageSizeTask = new GetStorageSizeTask();
                        getStorageSizeTask.f78441f = str;
                        getStorageSizeTask.f78443h = new d(this, getStorageSizeTask);
                        getStorageSizeTask.d();
                    } else {
                        h.e(nVar, 401, x8.e0(((com.tencent.mm.plugin.appbrand.luggage.customize.b) ((vd.a) uc.f.a(vd.a.class))).b(str, appBrandSysConfigLUI0.f258278s, appBrandSysConfigLUI0.f258280u).A(str)));
                    }
                }
            }
        }
        if (this.f82248h) {
            k0.a().b(this, 1000L);
        }
    }
}
