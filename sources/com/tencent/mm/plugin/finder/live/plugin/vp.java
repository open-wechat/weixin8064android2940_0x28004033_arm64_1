package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class vp implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ nr f108764d;

    /* renamed from: e */
    public final /* synthetic */ String f108765e;

    public vp(nr nrVar, String str) {
        this.f108764d = nrVar;
        this.f108765e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fe2.l5 startUIC;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarR0 = this.f108764d.R0();
        td2.c cVar = k0VarR0 instanceof td2.c ? (td2.c) k0VarR0 : null;
        if (cVar == null || (startUIC = cVar.getStartUIC()) == null) {
            return;
        }
        startUIC.X(this.f108765e);
    }
}
