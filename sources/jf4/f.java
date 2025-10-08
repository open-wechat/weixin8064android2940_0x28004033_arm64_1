package jf4;

import com.tencent.mm.autogen.events.SaveBankLogoEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.LinkedList;
import rg0.j1;
import wq4.r13;
import wq4.s13;

/* loaded from: classes4.dex */
public class f extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f279684d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f279685e;

    public f(LinkedList linkedList) {
        m2.j("MicroMsg.NetSceneGetBankcardLogo", "NetSceneGetBankcardLogo call", null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new r13();
        lVar.f66575b = new s13();
        lVar.f66576c = "/cgi-bin/mmpay-bin/bankresource";
        lVar.f66577d = 1650;
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f279685e = oVarA;
        oVarA.setIsUserCmd(true);
        r13 r13Var = (r13) oVarA.f66620a.f66594a;
        r13Var.f408641d = linkedList;
        r13Var.f408642e = rf4.g0.b();
        if (!mq4.x.c()) {
            r13Var.f408643f = mq4.x.f306284a;
        }
        r1.s0(42, 1);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f279684d = u0Var;
        return dispatch(sVar, this.f279685e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1650;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetBankcardLogo", "NetSceneGetBankcardLogo onGYNetEnd,errType=" + i17 + "errCode=" + i18, null);
        if (i17 == 0 && i18 == 0) {
            s13 s13Var = (s13) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            m2.j("MicroMsg.NetSceneGetBankcardLogo", "respone %s", s13Var.f409506g);
            LinkedList linkedList = s13Var.f409503d;
            if (linkedList != null && linkedList.size() != 0) {
                SaveBankLogoEvent saveBankLogoEvent = new SaveBankLogoEvent();
                saveBankLogoEvent.f52069g.f213610a = linkedList;
                saveBankLogoEvent.e();
            }
            j1.i();
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_WALLET_BANKCARD_DETAIL_URL_STRING_SYNC;
            String str2 = s13Var.f409506g;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            r2VarD.x(y2Var, str2);
            j1.i();
            j1.u().d().x(y2.USERINFO_WALLET_BANKCARD_DETAIL_URL_TIMESTAMP_LONG_SYNC, Long.valueOf(System.currentTimeMillis() / 1000));
        } else {
            r1.s0(43, 1);
        }
        this.f279684d.onSceneEnd(i17, i18, str, this);
    }
}
