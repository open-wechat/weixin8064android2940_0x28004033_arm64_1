package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class h implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f66553d;

    public h(g gVar) {
        this.f66553d = gVar;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        o oVar;
        g gVar = this.f66553d;
        if (gVar.f66545i.f66558g.get()) {
            Object[] objArr = new Object[1];
            g gVar2 = gVar.f66545i.f66555d;
            objArr[0] = (gVar2 == null || (oVar = gVar2.f66543g) == null) ? "" : Integer.valueOf(oVar.f66623d);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Cgi", "[onGYNetEnd] has cancel. cgi=%s", objArr);
            gVar.f66540d.onSceneEnd(i17, i18, str, gVar.f66541e);
            return;
        }
        gVar.K(i17, i18, str);
        gVar.f66540d.onSceneEnd(i17, i18, str, gVar.f66541e);
        Integer numValueOf = Integer.valueOf(gVar.f66541e.hashCode());
        Integer numValueOf2 = Integer.valueOf(gVar.f66543g.f66623d);
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cgi", "onGYNetEnd:%d func:%d time:%d [%d,%d,%s]", numValueOf, numValueOf2, Long.valueOf(System.currentTimeMillis() - gVar.f66542f), Integer.valueOf(i17), Integer.valueOf(i18), str);
    }
}
