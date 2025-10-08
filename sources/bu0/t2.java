package bu0;

import java.util.LinkedList;
import wq4.rt3;
import wq4.st3;

/* loaded from: classes2.dex */
public class t2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f17945d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f17946e;

    /* renamed from: f, reason: collision with root package name */
    public final String f17947f;

    /* renamed from: g, reason: collision with root package name */
    public String f17948g;

    public t2(String str, LinkedList linkedList, LinkedList linkedList2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new rt3();
        lVar.f66575b = new st3();
        lVar.f66576c = "/cgi-bin/mmkf-bin/kfgetinfolist";
        lVar.f66577d = 675;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f17946e = oVarA;
        rt3 rt3Var = (rt3) oVarA.f66620a.f66594a;
        rt3Var.f409273d = str;
        rt3Var.f409274e = linkedList;
        rt3Var.f409275f = linkedList2;
        this.f17947f = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f17945d = u0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneKFGetInfoList", "do scene", null);
        return dispatch(sVar, this.f17946e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 675;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneKFGetInfoList", "onGYNetEnd code(%d, %d)", Integer.valueOf(i17), Integer.valueOf(i18));
        com.tencent.mm.modelbase.u0 u0Var = this.f17945d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
