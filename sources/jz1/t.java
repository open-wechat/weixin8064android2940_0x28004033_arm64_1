package jz1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class t implements u0 {

    /* renamed from: d */
    public final /* synthetic */ u f284876d;

    public t(u uVar) {
        this.f284876d = uVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        n1Var.getType();
        u uVar = this.f284876d;
        if (i16 == 0 && i17 == 0) {
            v vVar = uVar.f284878e;
            vVar.K(vVar.dispatcher(), uVar.f284878e.f284880e);
            return;
        }
        m2.e("MicroMsg.NetSceneFaceRsaBase", "hy: do scene err in rsa when get cert. clear ticket", null);
        v.f284879f = null;
        v vVar2 = uVar.f284878e;
        vVar2.getClass();
        vVar2.N(v.f284879f);
        v vVar3 = uVar.f284878e;
        vVar3.f284880e.onSceneEnd(i16, i17, "", vVar3);
    }
}
