package fe3;

import android.util.Pair;
import bv4.n0;
import ce3.l;
import com.tencent.mm.autogen.mmdata.rpt.SendPatActionReportStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import de3.j;
import nt0.w1;
import wq4.wm5;
import wq4.xm5;

/* loaded from: classes7.dex */
public class b extends n1 implements l0 {

    /* renamed from: d */
    public final o f228407d;

    /* renamed from: e */
    public u0 f228408e;

    /* renamed from: f */
    public final Pair f228409f;

    /* renamed from: g */
    public SendPatActionReportStruct f228410g;

    public b(Pair pair, String str, String str2, int i16) {
        wm5 wm5Var = new wm5();
        wm5Var.f413541d = w1.s();
        wm5Var.f413542e = str;
        wm5Var.f413543f = str2;
        wm5Var.f413544g = ((l) ((j) n0.c(j.class))).Fa(pair);
        wm5Var.f413545h = i16;
        this.f228409f = pair;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = wm5Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendpat";
        lVar.f66577d = 849;
        lVar.f66575b = new xm5();
        this.f228407d = lVar.a();
        m2.j("MicroMsg.NetSceneSendPat", "NetSceneSendPat ChatUsername:%s PattedUsername:%s msgPointer:%s", str, str2, pair);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f228408e = u0Var;
        return dispatch(sVar, this.f228407d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 849;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneSendPat", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f228408e.onSceneEnd(i17, i18, str, this);
    }
}
