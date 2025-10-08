package sb3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.vv3;
import wq4.wv3;

/* loaded from: classes9.dex */
public class g extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f354628d;

    /* renamed from: e, reason: collision with root package name */
    public final o f354629e;

    /* renamed from: f, reason: collision with root package name */
    public String f354630f;

    /* renamed from: g, reason: collision with root package name */
    public String f354631g;

    public g(int i16, float f16, float f17, int i17, int i18, String str, String str2) {
        if (i16 != 1 && i16 != 2) {
            m2.e("MicroMsg.NetSceneLbsRoom", "OpCode Error :" + i16, null);
        }
        l lVar = new l();
        lVar.f66574a = new vv3();
        lVar.f66575b = new wv3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/joinlbsroom";
        lVar.f66577d = 376;
        lVar.f66578e = 183;
        lVar.f66579f = 1000000183;
        o oVarA = lVar.a();
        this.f354629e = oVarA;
        vv3 vv3Var = (vv3) oVarA.f66620a.f66594a;
        vv3Var.f412900d = i16;
        vv3Var.f412901e = f16;
        vv3Var.f412902f = f17;
        vv3Var.f412903g = i17;
        vv3Var.f412904h = str;
        vv3Var.f412905i = str2;
        vv3Var.f412906m = i18;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f354628d = u0Var;
        return dispatch(sVar, this.f354629e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 376;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        com.tencent.mm.protobuf.f fVar = this.f354629e.f66620a.f66594a;
        int i19 = ((vv3) fVar).f412900d;
        o oVar = (o) v0Var;
        wv3 wv3Var = (wv3) oVar.f66621b.f66604a;
        if (i17 != 0) {
            this.f354628d.onSceneEnd(i17, i18, str, this);
            return;
        }
        if (((vv3) fVar).f412900d == 1) {
            this.f354630f = wv3Var.f413767d;
            this.f354631g = wv3Var.f413768e;
            this.f354628d.onSceneEnd(i17, i18, str, this);
        } else if (((vv3) fVar).f412900d == 2) {
            e.b(((vv3) oVar.f66620a.f66594a).f412907n);
            this.f354628d.onSceneEnd(i17, i18, str, this);
        }
    }

    public g(int i16, String str, int i17, int i18) {
        if (i16 != 2) {
            m2.e("MicroMsg.NetSceneLbsRoom", "OpCode Error :" + i16, null);
        }
        l lVar = new l();
        lVar.f66574a = new vv3();
        lVar.f66575b = new wv3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/joinlbsroom";
        lVar.f66577d = 376;
        lVar.f66578e = 183;
        lVar.f66579f = 1000000183;
        o oVarA = lVar.a();
        this.f354629e = oVarA;
        vv3 vv3Var = (vv3) oVarA.f66620a.f66594a;
        vv3Var.f412901e = 0.0f;
        vv3Var.f412902f = 0.0f;
        vv3Var.f412903g = 0;
        vv3Var.f412906m = 0;
        vv3Var.f412904h = "";
        vv3Var.f412905i = "";
        vv3Var.f412900d = i16;
        vv3Var.f412907n = str;
        vv3Var.f412909p = i17;
        vv3Var.f412908o = i18;
    }
}
