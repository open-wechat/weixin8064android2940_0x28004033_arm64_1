package com.tencent.mm.plugin.appbrand.profile;

import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.jsruntime.l0;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public final class y extends o {

    /* renamed from: o, reason: collision with root package name */
    public b f82619o;

    @Override // com.tencent.mm.plugin.appbrand.profile.o
    public void a(t8 t8Var) {
        if (t8Var == null) {
            return;
        }
        this.f82600e = t8Var;
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e = t8Var.getF139120e();
        if (f139120e == null) {
            return;
        }
        f139120e.addJavascriptInterface(new w(this), "ProfileGlobal");
        ((f0) f139120e.r0(f0.class)).v0(new x(this, (l0) f139120e.r0(l0.class)));
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.o
    public void b(String data) {
        kotlin.jvm.internal.o.g(data, "data");
        b bVar = this.f82619o;
        if (bVar != null) {
            bVar.s(data);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.o, com.tencent.mm.plugin.appbrand.profile.b
    public void m(String data) {
        kotlin.jvm.internal.o.g(data, "data");
        b bVar = this.f82619o;
        if (bVar != null) {
            bVar.m(data);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.profile.b
    public void s(String data) {
        kotlin.jvm.internal.o.g(data, "data");
        b bVar = this.f82619o;
        if (bVar != null) {
            bVar.s(data);
        }
    }
}
