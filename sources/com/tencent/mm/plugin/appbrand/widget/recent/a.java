package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ d f86664d;

    public a(d dVar) {
        this.f86664d = dVar;
    }

    @Override // ht4.o0
    public final void onNotifyChange(String str, ht4.u0 u0Var) {
        m2.j("MicroMsg.AbsAppBrandStorageWithCache", "storage change eventId=" + u0Var.f264843b, null);
        d dVar = this.f86664d;
        dVar.getClass();
        if (u0Var.f264843b == -1) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).p(new c(dVar, str, u0Var));
    }
}
