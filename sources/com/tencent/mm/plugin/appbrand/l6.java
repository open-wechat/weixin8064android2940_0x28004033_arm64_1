package com.tencent.mm.plugin.appbrand;

import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes8.dex */
public class l6 extends e3 {

    /* renamed from: b, reason: collision with root package name */
    public final ts4.a f79354b = new ts4.a(2, new m6(this));

    /* renamed from: c, reason: collision with root package name */
    public volatile com.tencent.mm.plugin.appbrand.launching.t1 f79355c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f79356d;

    public l6(k6 k6Var) {
        this.f79356d = k6Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void a() {
        if (this.f79355c != null) {
            ((com.tencent.mm.plugin.appbrand.launching.w1) this.f79355c).a();
        }
        this.f79354b.a();
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public String b() {
        return "installFileSystem";
    }

    @Override // com.tencent.mm.plugin.appbrand.e3
    public void c() {
        this.f79355c = com.tencent.mm.plugin.appbrand.launching.d2.a(this.f79356d, new di5.l() { // from class: com.tencent.mm.plugin.appbrand.l6$$a
            @Override // di5.l
            public final Object invoke(Object obj) {
                this.f79357d.f79354b.b();
                return oh5.f0.f319900a;
            }
        });
        this.f79356d.f1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.l6$$b
            @Override // java.lang.Runnable
            public final void run() {
                l6 l6Var = this.f79358d;
                k6 k6Var = l6Var.f79356d;
                ConcurrentLinkedDeque concurrentLinkedDeque = k6Var.D;
                boolean z16 = k6.W2;
                ((m2) concurrentLinkedDeque).add(k6Var.V1(com.tencent.mm.plugin.appbrand.jsapi.file.f.class));
                l6Var.f79354b.b();
            }
        });
    }
}
