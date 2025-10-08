package ng1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;
import qg1.f0;

/* loaded from: classes14.dex */
public class n implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f311114d;

    public n(u uVar) {
        this.f311114d = uVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        hg1.i iVar = (hg1.i) n1Var;
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.BakPcProcessMgr", "onSceneEnd:%d  err  [%d,%d]", Integer.valueOf(n1Var.getType()), Integer.valueOf(i16), Integer.valueOf(i17));
            return;
        }
        if (n1Var.getType() == 3) {
            f0 f0Var = (f0) iVar.S();
            if (f0Var.f336754d == 2) {
                qg1.u uVar = f0Var.f336758h;
                l lVar = new l(this, uVar);
                m mVar = new m(this);
                String str2 = uVar.f336854d;
                u uVar2 = this.f311114d;
                uVar2.getClass();
                m2.j("MicroMsg.BakPcProcessMgr", "doGetBakchatKey id: %s", str2);
                n8.e().a(596, new o(uVar2, lVar, mVar));
                og1.e eVar = uVar2.f311124m;
                if (eVar != null) {
                    eVar.cancel();
                }
                uVar2.f311124m = new og1.e(str2);
                n8.e().g(uVar2.f311124m);
            }
        }
        hg1.i.V(3, this);
    }
}
