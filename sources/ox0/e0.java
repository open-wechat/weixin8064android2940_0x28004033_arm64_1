package ox0;

import com.tencent.mm.sdk.platformtools.m2;
import wq4.mo4;
import wq4.nk5;
import wq4.ok5;
import wq4.pk5;
import wq4.qk5;
import wq4.rj5;
import wq4.s2;
import wq4.tk3;
import wq4.yb4;

/* loaded from: classes8.dex */
public class e0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, o60.v {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f322859d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f322860e;

    /* renamed from: f */
    public final String f322861f;

    /* renamed from: g */
    public ok5 f322862g;

    /* renamed from: h */
    public String f322863h;

    /* renamed from: i */
    public qk5 f322864i;

    public e0(String str, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pk5();
        lVar.f66575b = new qk5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/searchopenimcontact";
        lVar.f66577d = r41.e.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322860e = oVarA;
        m2.j("MicroMsg.NetSceneSearchOpenIMContact", "search tpQrcode [%s]", this.f322861f);
        pk5 pk5Var = (pk5) oVarA.f66620a.f66594a;
        pk5Var.f407416d = "";
        pk5Var.f407417e = str;
        pk5Var.f407418f = i16;
    }

    public final void K(pk5 pk5Var, nk5 nk5Var) {
        tk3 tk3Var;
        s2 s2Var;
        yb4 yb4Var;
        String str;
        pk5Var.f407424o = new rj5();
        if (nk5Var != null) {
            m2.j("MicroMsg.NetSceneSearchOpenIMContact", "searchOpenIMContact subScene: %s", Integer.valueOf(nk5Var.f405722e));
            pk5Var.f407424o.f409101e = nk5Var.f405722e;
        }
        if (nk5Var != null && (str = nk5Var.f405723f) != null) {
            m2.j("MicroMsg.NetSceneSearchOpenIMContact", "searchOpenIMContact search_context: %s", str);
            pk5Var.f407424o.f409102f = nk5Var.f405723f;
        }
        if (nk5Var != null && (yb4Var = nk5Var.f405724g) != null) {
            m2.j("MicroMsg.NetSceneSearchOpenIMContact", "searchOpenIMContact miniprogramContext: %s, %s", yb4Var.f415084d, Integer.valueOf(yb4Var.f415085e));
            pk5Var.f407424o.f409103g = nk5Var.f405724g;
        }
        if (nk5Var != null && (s2Var = nk5Var.f405725h) != null) {
            m2.j("MicroMsg.NetSceneSearchOpenIMContact", "searchOpenIMContact adContext: %s, %s", Integer.valueOf(s2Var.f409519d), Long.valueOf(nk5Var.f405725h.f409520e));
            pk5Var.f407424o.f409104h = nk5Var.f405725h;
        }
        if (nk5Var == null || (tk3Var = nk5Var.f405726i) == null) {
            return;
        }
        m2.j("MicroMsg.NetSceneSearchOpenIMContact", "searchOpenIMContact h5Context: %s", tk3Var.f410823d);
        pk5Var.f407424o.f409105i = nk5Var.f405726i;
    }

    public ok5 L() {
        return this.f322862g;
    }

    public String M() {
        return this.f322863h;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322859d = u0Var;
        return dispatch(sVar, this.f322860e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.network.v0 getReqResp() {
        return this.f322860e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return r41.e.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneSearchOpenIMContact", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.protobuf.f fVar = this.f322860e.f66621b.f66604a;
        if (fVar instanceof qk5) {
            this.f322864i = (qk5) fVar;
        }
        if (i17 != 0 || i18 != 0) {
            if (i17 == 4 && i18 == -2034) {
                this.f322863h = ((qk5) fVar).f408366e;
            }
            this.f322859d.onSceneEnd(i17, i18, str, this);
            return;
        }
        ok5 ok5Var = ((qk5) fVar).f408365d;
        this.f322862g = ok5Var;
        com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
        q0Var.f66410a = ok5Var.f406625d;
        q0Var.f66414e = ok5Var.f406630i;
        q0Var.f66413d = ok5Var.f406631m;
        q0Var.f66418i = -1;
        q0Var.f66411b = 3;
        q0Var.f66415f = 1;
        com.tencent.mm.modelavatar.b1.ma().x0(q0Var);
        this.f322859d.onSceneEnd(i17, i18, str, this);
    }

    public e0(String str, boolean z16, int i16, int i17, nk5 nk5Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pk5();
        lVar.f66575b = new qk5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/searchopenimcontact";
        lVar.f66577d = r41.e.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322860e = oVarA;
        m2.j("MicroMsg.NetSceneSearchOpenIMContact", "search tpQrcode [%s], scene: %d, getA8KeyScene: %d", str, Integer.valueOf(i16), Integer.valueOf(i17));
        pk5 pk5Var = (pk5) oVarA.f66620a.f66594a;
        if (z16) {
            pk5Var.f407419g = str;
            pk5Var.f407422m = i16;
        } else {
            this.f322861f = str;
            pk5Var.f407416d = str;
            pk5Var.f407422m = i16;
        }
        K(pk5Var, nk5Var);
        pk5Var.f407424o.f409100d = i17;
    }

    public e0(String str, boolean z16, mo4 mo4Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pk5();
        lVar.f66575b = new qk5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/searchopenimcontact";
        lVar.f66577d = r41.e.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322860e = oVarA;
        m2.j("MicroMsg.NetSceneSearchOpenIMContact", "search tpQrcode [%s] finderUserName=%s ,scene=%s", str, mo4Var.f405054e, Integer.valueOf(mo4Var.f405053d));
        pk5 pk5Var = (pk5) oVarA.f66620a.f66594a;
        pk5Var.f407420h = mo4Var;
        if (z16) {
            pk5Var.f407419g = str;
        } else {
            this.f322861f = str;
            pk5Var.f407416d = str;
        }
        m2.j("kenneth_PromoteReport", "[openWeComCgi] finderContext: %s", mo4Var.f405056g);
    }

    public e0(String str, int i16, byte[] bArr, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pk5();
        lVar.f66575b = new qk5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/searchopenimcontact";
        lVar.f66577d = r41.e.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322860e = oVarA;
        m2.j("MicroMsg.NetSceneSearchOpenIMContact", "new with: url = [" + str + "], scene = [" + i16 + "], spamContext = [" + bArr + "], bizInfo = [" + str2 + "]", null);
        pk5 pk5Var = (pk5) oVarA.f66620a.f66594a;
        pk5Var.f407421i = str;
        pk5Var.f407422m = i16;
        rj5 rj5Var = new rj5();
        pk5Var.f407424o = rj5Var;
        rj5Var.f409102f = str2 == null ? "" : str2;
        if (bArr != null) {
            pk5Var.f407423n = com.tencent.mm.protobuf.g.b(bArr);
        }
    }

    public e0(String str, int i16, nk5 nk5Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new pk5();
        lVar.f66575b = new qk5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/searchopenimcontact";
        lVar.f66577d = r41.e.CTRL_INDEX;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322860e = oVarA;
        m2.j("MicroMsg.NetSceneSearchOpenIMContact", "search url [%s], scene: %d", this.f322861f, Integer.valueOf(i16));
        pk5 pk5Var = (pk5) oVarA.f66620a.f66594a;
        pk5Var.f407421i = str;
        pk5Var.f407422m = i16;
        K(pk5Var, nk5Var);
    }

    public e0(pk5 pk5Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = pk5Var;
        lVar.f66575b = new qk5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/searchopenimcontact";
        lVar.f66577d = r41.e.CTRL_INDEX;
        this.f322860e = lVar.a();
        m2.j("kenneth_PromoteReport", "[openWeComCgi] finderContext: %s", pk5Var.f407420h.f405056g);
    }
}
