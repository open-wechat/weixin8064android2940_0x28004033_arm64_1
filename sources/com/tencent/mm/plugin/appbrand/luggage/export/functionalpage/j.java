package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage;

import android.content.Intent;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.report.model.r0;
import com.tencent.mm.plugin.appbrand.report.model.s0;

/* loaded from: classes8.dex */
public class j implements com.tencent.mm.plugin.appbrand.report.model.s {

    /* renamed from: b */
    public final com.tencent.mm.plugin.appbrand.report.model.y f80694b;

    public j(k kVar) {
        this.f80694b = new com.tencent.mm.plugin.appbrand.report.model.i(com.tencent.mm.plugin.appbrand.report.model.j.e(kVar.getRuntime().a0().D), kVar.getRuntime().X());
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public void a(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        j(bVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.t
    public void b(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        ((com.tencent.mm.plugin.appbrand.report.model.i) this.f80694b).b(bVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public void d(Intent intent) {
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.t
    public void e(com.tencent.luggage.sdk.jsapi.component.b bVar, com.tencent.luggage.sdk.jsapi.component.b bVar2, qd qdVar) {
        ((com.tencent.mm.plugin.appbrand.report.model.i) this.f80694b).e(bVar, bVar2, qdVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public void f() {
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public void g(long j16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public com.tencent.mm.plugin.appbrand.report.model.y h() {
        return this.f80694b;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public void i() {
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.t
    public void j(com.tencent.luggage.sdk.jsapi.component.b bVar) {
        ((com.tencent.mm.plugin.appbrand.report.model.i) this.f80694b).j(bVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public s0 k() {
        return s0.f83003l;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public Intent l() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public void m(long j16, qd qdVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.report.model.s
    public r0 n() {
        return r0.A;
    }
}
