package g94;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.ui6;
import wq4.vi6;

/* loaded from: classes4.dex */
public class j extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f236880d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f236881e;

    public j(int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ui6();
        lVar.f66575b = new vi6();
        lVar.f66576c = "/cgi-bin/mmsearch-bin/usercloserecommend";
        lVar.f66577d = 4393;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f236881e = oVarA;
        ((ui6) oVarA.f66620a.f66594a).f411651d = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f236880d = u0Var;
        return dispatch(sVar, this.f236881e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4071;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.NetSceneExtFunctionSwitch", "return is 0.now we parse the json and resetList..", null);
        }
        this.f236880d.onSceneEnd(i17, i18, str, this);
    }
}
