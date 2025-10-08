package gm1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class x extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f254544d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f254545e;

    /* renamed from: f */
    public String f254546f;

    /* renamed from: g */
    public int f254547g;

    /* renamed from: h */
    public String f254548h;

    public x(LinkedList linkedList, int i16, String str, String str2, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wq4.u0();
        lVar.f66575b = new wq4.v0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/acceptcardlistfromapp";
        lVar.f66577d = 1049;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f254544d = oVarA;
        wq4.u0 u0Var = (wq4.u0) oVarA.f66620a.f66594a;
        u0Var.f411204d = linkedList;
        u0Var.f411205e = i16;
        u0Var.f411207g = str;
        u0Var.f411206f = str2;
        u0Var.f411208h = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f254545e = u0Var;
        return dispatch(sVar, this.f254544d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1049;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetCardListFromApp", "onGYNetEnd, errType = " + i17 + " errCode = " + i18, null);
        if (i17 == 0 && i18 == 0) {
            wq4.v0 v0Var2 = (wq4.v0) this.f254544d.f66621b.f66604a;
            this.f254546f = v0Var2.f412131d;
            this.f254547g = v0Var2.f412132e;
            this.f254548h = v0Var2.f412133f;
            m2.e("MicroMsg.NetSceneGetCardListFromApp", "onGYNetEnd, ret_code = " + this.f254547g + " ret_msg = " + this.f254548h, null);
        }
        this.f254545e.onSceneEnd(i17, i18, str, this);
    }
}
