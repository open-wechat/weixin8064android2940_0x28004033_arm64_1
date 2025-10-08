package ol4;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.pl0;
import wq4.yl0;
import wq4.zl0;

/* loaded from: classes8.dex */
public class e extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f320544d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f320545e = null;

    /* renamed from: f, reason: collision with root package name */
    public final int f320546f;

    /* renamed from: g, reason: collision with root package name */
    public final String f320547g;

    /* renamed from: h, reason: collision with root package name */
    public final pl0 f320548h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f320549i;

    /* renamed from: m, reason: collision with root package name */
    public final int f320550m;

    public e(int i16, int i17, String str, LinkedList linkedList, pl0 pl0Var) {
        this.f320546f = 1;
        this.f320547g = "";
        this.f320548h = null;
        this.f320549i = new LinkedList();
        this.f320550m = 0;
        this.f320549i = linkedList;
        this.f320548h = pl0Var;
        this.f320547g = str;
        this.f320546f = i17;
        this.f320550m = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new yl0();
        lVar.f66575b = new zl0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/favsecurity ";
        lVar.f66577d = 921;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f320544d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        com.tencent.mm.modelbase.o oVar = this.f320544d;
        yl0 yl0Var = (yl0) oVar.f66620a.f66594a;
        yl0Var.f415309d = this.f320546f;
        yl0Var.f415312g = this.f320548h;
        yl0Var.f415311f = this.f320549i;
        yl0Var.f415310e = this.f320547g;
        this.f320545e = u0Var;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 921;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneCheckNoteSecurity", "netId %d errType %d errCode %d errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        zl0 zl0Var = (zl0) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 != 0) {
            m2.j("MicroMsg.NetSceneCheckNoteSecurity", "NetSceneCheckNoteSecurity,errType:%d,fail", Integer.valueOf(i17));
            this.f320545e.onSceneEnd(i17, -1, str, this);
            return;
        }
        if (zl0Var == null || zl0Var.getBaseResponse() == null) {
            m2.j("MicroMsg.NetSceneCheckNoteSecurity", "NetSceneCheckNoteSecurity,response == null,ok", null);
            this.f320545e.onSceneEnd(i17, 0, str, this);
        } else if (zl0Var.getBaseResponse().f403044d != 0) {
            m2.j("MicroMsg.NetSceneCheckNoteSecurity", "NetSceneCheckNoteSecurity,baseresponse.ret != 0,ok", null);
            this.f320545e.onSceneEnd(i17, 0, str, this);
        } else if (zl0Var.f416163d > 0) {
            m2.j("MicroMsg.NetSceneCheckNoteSecurity", "NetSceneCheckNoteSecurity,SecurityResult > 0,fail", null);
            this.f320545e.onSceneEnd(i17, -1, str, this);
        } else {
            m2.j("MicroMsg.NetSceneCheckNoteSecurity", "NetSceneCheckNoteSecurity,SecurityResult = 0,fail", null);
            this.f320545e.onSceneEnd(i17, 0, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }
}
