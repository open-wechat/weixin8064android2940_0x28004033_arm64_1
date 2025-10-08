package d43;

import android.os.Build;
import bv4.n0;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a0;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.model.d1;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.jd;
import pb0.a3;
import rg0.j1;
import tq4.lf;
import wq4.qt6;
import wq4.qu4;
import wq4.ru4;
import wq4.ut6;
import wq4.vt6;

/* loaded from: classes8.dex */
public class l extends d1 {

    /* renamed from: d */
    public u0 f208119d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f208120e;

    /* renamed from: f */
    public qt6 f208121f;

    /* renamed from: g */
    public ru4 f208122g;

    /* JADX WARN: Multi-variable type inference failed */
    public l() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new qu4();
        lVar.f66575b = new ru4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/payibggetoverseawallet";
        lVar.f66577d = 1577;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f208120e = oVarA;
        qu4 qu4Var = (qu4) oVarA.f66620a.f66594a;
        j1.i();
        Object objM = j1.u().d().m(y2.USERINFO_HAD_SHOW_WALLET_MULTI_WALLET_GUIDE_BOOLEAN, Boolean.FALSE);
        qu4Var.f408501d = objM != null ? ((Boolean) objM).booleanValue() : 0;
        qu4Var.f408502e = k2.d();
        qu4Var.f408504g = Build.VERSION.RELEASE;
        qu4Var.f408503f = a0.a(null, lf.f366626g);
        qu4Var.f408505h = Build.MANUFACTURER;
        m2.j("MicroMsg.NetScenePayIBGGetOverseaWallet", "req IsShowTips %s language %s os_ver %s wxg_ver %s phone_type %s", Integer.valueOf(qu4Var.f408501d), qu4Var.f408502e, qu4Var.f408504g, qu4Var.f408503f, qu4Var.f408505h);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f208119d = u0Var;
        return dispatch(sVar, this.f208120e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1577;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        ru4 ru4Var;
        ut6 ut6Var;
        LinkedList linkedList;
        m2.j("MicroMsg.NetScenePayIBGGetOverseaWallet", "errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            ru4 ru4Var2 = (ru4) fVar;
            this.f208122g = (ru4) fVar;
            mq4.p pVar = (mq4.p) n0.c(mq4.p.class);
            if (pVar != null && (ru4Var = this.f208122g) != null && (ut6Var = ru4Var.f409304s) != null && (linkedList = ut6Var.f411953d) != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    vt6 vt6Var = (vt6) it.next();
                    pVar.setOverseaUrlTokens(vt6Var.f412842d, vt6Var.f412843e);
                }
            }
            if (ru4Var2.f409296h == null || ru4Var2.f409297i == null) {
                m2.j("MicroMsg.NetScenePayIBGGetOverseaWallet", "onGYNetEnd other is null " + ru4Var2.f409298m, null);
            } else {
                m2.j("MicroMsg.NetScenePayIBGGetOverseaWallet", "onGYNetEnd wallet_region : %s wallet_gray_area: %s wallet_threepoint_area size: %s", Integer.valueOf(ru4Var2.f409298m), Integer.valueOf(ru4Var2.f409296h.f405160d.size()), Integer.valueOf(ru4Var2.f409297i.f413721d.size()));
                qt6 qt6Var = ru4Var2.f409302q;
                if (qt6Var != null) {
                    this.f208121f = qt6Var;
                    m2.j("MicroMsg.NetScenePayIBGGetOverseaWallet", "wallet_key_info flag %s wallet_key_info.url %s", Integer.valueOf(qt6Var.f408487d), ru4Var2.f409302q.f408488e);
                }
            }
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, Integer.valueOf(ru4Var2.f409298m));
            jd.m(ru4Var2.f409298m);
            ((l90.e) ((m90.h) n0.c(m90.h.class))).getClass();
            qi1.d.f();
            ((a3) n0.c(a3.class)).Ra().G0(ru4Var2.f409298m, ru4Var2);
        }
        this.f208119d.onSceneEnd(i17, i18, str, this);
    }
}
