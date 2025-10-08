package rz0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.tg;
import wq4.ug;

/* loaded from: classes2.dex */
public class c1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f350888d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f350889e;

    public c1(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 870;
        tg tgVar = new tg();
        tgVar.f410737d = str;
        lVar.f66574a = tgVar;
        lVar.f66576c = "/cgi-bin/micromsg-bin/bindoldwx";
        lVar.f66575b = new ug();
        this.f350888d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f350889e = u0Var;
        return dispatch(sVar, this.f350888d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 870;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneBindOldWx", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f350889e.onSceneEnd(i17, i18, str, this);
    }
}
