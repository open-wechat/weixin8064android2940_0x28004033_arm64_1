package com.tencent.mm.modelbase;

import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class d implements e65.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f66507a;

    public d(i iVar) {
        this.f66507a = iVar;
    }

    @Override // e65.c
    public Object call() {
        o oVar;
        i iVar = this.f66507a;
        boolean z16 = iVar.f66558g.get();
        g gVar = iVar.f66555d;
        if (z16) {
            Object[] objArr = new Object[1];
            objArr[0] = (gVar == null || (oVar = gVar.f66543g) == null) ? "" : Integer.valueOf(oVar.f66623d);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Cgi", "[call] has cancel. cgi=%s", objArr);
        } else {
            e65.b bVarC = e65.u.c();
            gVar.getClass();
            gVar.f66544h = new WeakReference(bVarC);
            if (!((rg0.n) c3.f66498b).f345564a.f345592b.h(gVar, 0)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Cgi", "RunCgi doScene failed!", null);
                if (bVarC == null) {
                    d65.b.c("Vending.QuickAccess", "dummy mario", new Object[0]);
                } else {
                    bVarC.a(null);
                }
            }
        }
        return null;
    }
}
