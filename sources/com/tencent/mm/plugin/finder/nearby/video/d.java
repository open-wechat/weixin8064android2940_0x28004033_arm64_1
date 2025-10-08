package com.tencent.mm.plugin.finder.nearby.video;

import g32.l3;
import g32.r2;
import g32.t2;
import wq4.mo3;

/* loaded from: classes2.dex */
public final class d implements t2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f115236a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l3 f115237b;

    public d(f fVar, l3 l3Var) {
        this.f115236a = fVar;
        this.f115237b = l3Var;
    }

    @Override // g32.t2
    public boolean a(int i16, int i17, mo3 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        l3 l3Var = this.f115237b;
        if (l3Var != null) {
            return l3Var.a(i16, i17, null, resp);
        }
        return false;
    }

    @Override // g32.t2
    public void b(r2 request) {
        kotlin.jvm.internal.o.g(request, "request");
    }

    @Override // g32.t2
    public boolean c() {
        return this.f115236a.f115254m;
    }

    @Override // g32.t2
    public void d() {
    }
}
