package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;

/* loaded from: classes8.dex */
public final class g8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n8 f79754d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(n8 n8Var) {
        super(1);
        this.f79754d = n8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WxaPkgLoadProgress progress = (WxaPkgLoadProgress) obj;
        kotlin.jvm.internal.o.g(progress, "progress");
        n8 n8Var = this.f79754d;
        if (!n8Var.f79945r) {
            ((ib) n8Var).f79806t.k();
            n8Var.f79945r = true;
        }
        ib ibVar = (ib) n8Var;
        hb hbVar = ibVar.f79806t;
        if (!hbVar.f79787q || !ibVar.f79805s.getAndSet(true)) {
            hbVar.j(progress.f71033d);
        }
        return oh5.f0.f319900a;
    }
}
