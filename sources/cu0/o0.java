package cu0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.g65;
import wq4.h65;

/* loaded from: classes4.dex */
public class o0 extends n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f206075d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f206076e;

    public o0(String str, String str2, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new g65();
        lVar.f66575b = new h65();
        lVar.f66576c = "/cgi-bin/mmocbiz-bin/qymsgstatenotify";
        lVar.f66577d = 1361;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f206076e = oVarA;
        g65 g65Var = (g65) oVarA.f66620a.f66594a;
        g65Var.f399659d = str;
        g65Var.f399660e = str2;
        g65Var.f399661f = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f206075d = u0Var;
        m2.j("MicroMsg.NetSceneQyMsgStateNotify", "do scene", null);
        return dispatch(sVar, this.f206076e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1361;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        u0 u0Var = this.f206075d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
