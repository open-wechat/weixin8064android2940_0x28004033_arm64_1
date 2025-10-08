package om1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.lbs.r0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.gr5;
import wq4.hr5;
import wq4.o06;
import wq4.wr5;

/* loaded from: classes11.dex */
public class e extends n1 implements l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f320861d;

    /* renamed from: e */
    public u0 f320862e;

    /* renamed from: f */
    public String f320863f;

    /* renamed from: g */
    public int f320864g;

    /* renamed from: h */
    public String f320865h;

    public e(int i16, LinkedList linkedList, String str, String str2, wr5 wr5Var, int i17, o06 o06Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gr5();
        lVar.f66575b = new hr5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/sharecarditem";
        lVar.f66577d = r0.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f320861d = oVarA;
        gr5 gr5Var = (gr5) oVarA.f66620a.f66594a;
        gr5Var.f400231d = i16;
        gr5Var.f400232e = linkedList;
        gr5Var.f400233f = str;
        gr5Var.f400234g = str2;
        if (linkedList != null) {
            m2.j("MicroMsg.NetSceneShareCardItem", "list length is " + linkedList.size(), null);
        }
        gr5Var.f400235h = wr5Var;
        gr5Var.f400236i = i17;
        gr5Var.f400237m = o06Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f320862e = u0Var;
        return dispatch(sVar, this.f320861d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return r0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneShareCardItem", "onGYNetEnd, cmdType = %d, errType = %d, errCode = %d", Integer.valueOf(r0.CTRL_INDEX), Integer.valueOf(i17), Integer.valueOf(i18));
        com.tencent.mm.modelbase.o oVar = this.f320861d;
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.NetSceneShareCardItem", "do ShareCardItem netscene success!", null);
            hr5 hr5Var = (hr5) oVar.f66621b.f66604a;
            if (hr5Var != null) {
                this.f320863f = hr5Var.f400989f;
                this.f320864g = hr5Var.f400987d;
                this.f320865h = hr5Var.f400988e;
            }
        } else {
            hr5 hr5Var2 = (hr5) oVar.f66621b.f66604a;
            if (hr5Var2 != null) {
                this.f320863f = hr5Var2.f400989f;
                this.f320864g = hr5Var2.f400987d;
                this.f320865h = hr5Var2.f400988e;
            }
        }
        this.f320862e.onSceneEnd(i17, i18, str, this);
    }
}
