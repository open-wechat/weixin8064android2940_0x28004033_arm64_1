package lp3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.sb3;
import wq4.tb3;
import wq4.uw4;
import wq4.vw4;

/* loaded from: classes4.dex */
public class z extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f299191d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f299192e = null;

    /* renamed from: f, reason: collision with root package name */
    public boolean f299193f = false;

    public z() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new sb3();
        lVar.f66575b = new tb3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getpluginswitch";
        lVar.f66577d = 4158;
        this.f299191d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f299192e = u0Var;
        return dispatch(sVar, this.f299191d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4158;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        tb3 tb3Var;
        vw4 vw4Var;
        LinkedList linkedList;
        if (i17 == 0 && i18 == 0 && (tb3Var = (tb3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a) != null && (vw4Var = tb3Var.f410656d) != null && (linkedList = vw4Var.f412928d) != null) {
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                uw4 uw4Var = (uw4) it.next();
                if (uw4Var != null) {
                    m2.j("MicroMsg.NetSceneGetMiniShopHelperPluginShowStatus", "updateNeedShow, switchId: %d, switchValue: %b", Integer.valueOf(uw4Var.f412042d), Boolean.valueOf(uw4Var.f412043e));
                    if (5200001 == uw4Var.f412042d) {
                        this.f299193f = uw4Var.f412043e;
                        break;
                    }
                }
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f299192e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
