package com.tencent.mm.plugin.appbrand.performance;

import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.w0;

/* loaded from: classes8.dex */
public class e extends v0 {

    /* renamed from: d */
    public final /* synthetic */ f f82243d;

    public e(f fVar) {
        this.f82243d = fVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        this.f82243d.h();
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(w0 w0Var) {
        super.e(w0Var);
        f fVar = this.f82243d;
        fVar.f82249i = true;
        t tVar = fVar.f82252o;
        if (tVar != null) {
            tVar.b();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        super.g();
        f fVar = this.f82243d;
        fVar.f82249i = false;
        t tVar = fVar.f82252o;
        if (tVar != null) {
            tVar.a();
        }
    }
}
