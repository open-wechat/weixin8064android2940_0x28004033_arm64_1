package pw1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final /* synthetic */ class d$$e implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ww1.b f331227a;

    public /* synthetic */ d$$e(ww1.b bVar) {
        this.f331227a = bVar;
    }

    @Override // zq.o
    public final boolean a(zq.n nVar) {
        ((pz.a) ((z) nVar)).getClass();
        kw1.f fVarFa = kw1.f.fa();
        fVarFa.getClass();
        ww1.b bVar = this.f331227a;
        if (bVar == null) {
            return false;
        }
        m2.j("EdgeComputingMgr", "[EdgeComputingMgr] onScriptConfigOffline offlineConfig : " + bVar.f417760a, null);
        fVarFa.f294356o.post(new kw1.d(fVarFa, bVar));
        return false;
    }
}
