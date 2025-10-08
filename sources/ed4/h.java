package ed4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.voip.model.j0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ep6;

/* loaded from: classes11.dex */
public class h implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f220551d;

    public h(i iVar) {
        this.f220551d = iVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        nd4.d0.a("MicroMsg.NetSceneVoipCancelInvite", "onSceneEnd type:" + n1Var.getType() + " errType:" + i16 + " errCode:" + i17);
        if (i16 != 0 || i17 != 0) {
            m2.s("MicroMsg.NetSceneVoipCancelInvite", "onSceneEnd: error %d %d %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            return;
        }
        i iVar = this.f220551d;
        ep6 ep6Var = (ep6) iVar.f220545d.f66620a.f66594a;
        int i18 = iVar.f220552h;
        if (ep6Var != null && i18 != 2) {
            j0.n(ep6Var.f398370e, ep6Var.f398371f, ep6Var.f398376n);
            return;
        }
        m2.s("MicroMsg.NetSceneVoipCancelInvite", "onSceneEnd: cancel type " + i18, null);
    }
}
