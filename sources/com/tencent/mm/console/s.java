package com.tencent.mm.console;

/* loaded from: classes11.dex */
public class s implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f61757d;

    public s(t tVar) {
        this.f61757d = tVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommandProcessor", "summercert testdefaultrsa  NetSceneGetCert onSceneEnd [%d, %d, %s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 == 4 && i17 == -102) {
            com.tencent.mm.sdk.platformtools.x3.h(new r(this));
            return;
        }
        t tVar = this.f61757d;
        co.a.makeText(tVar.f61759e, "DefaultRSA check pass", 0).show();
        j0.a(tVar.f61759e, "");
    }
}
