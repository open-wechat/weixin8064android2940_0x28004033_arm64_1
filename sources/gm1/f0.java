package gm1;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;
import wq4.y23;
import wq4.z23;

/* loaded from: classes8.dex */
public class f0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f254412d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f254413e;

    public f0() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new y23();
        lVar.f66575b = new z23();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getcardcount";
        lVar.f66577d = 1088;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        this.f254412d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254413e = u0Var;
        return dispatch(sVar, this.f254412d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1088;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetCardCount", "onGYNetEnd, errType = " + i17 + " errCode = " + i18, null);
        if (i17 == 0 && i18 == 0) {
            z23 z23Var = (z23) this.f254412d.f66621b.f66604a;
            m2.j("MicroMsg.NetSceneGetCardCount", "has_card_item:" + z23Var.f415711e + " has_share_card:" + z23Var.f415712f, null);
            if (z23Var.f415711e > 0) {
                um1.a0.J();
                if (TextUtils.isEmpty((String) j1.u().d().m(y2.USERINFO_CARD_LAYOUT_BUF_DATA_STRING_SYNC, null))) {
                    t0.aa().a(1);
                }
            }
            if (z23Var.f415712f > 0) {
                um1.a0.K();
                Long l16 = (Long) j1.u().d().m(y2.USERINFO_CARD_REQUENCE_LONG_SYNC, 0L);
                if (l16 != null && l16.longValue() == 0) {
                    t0.Ra().a();
                }
            }
        }
        j1.u().d().w(282882, Integer.valueOf((int) (System.currentTimeMillis() / 1000)));
        this.f254413e.onSceneEnd(i17, i18, str, this);
    }
}
