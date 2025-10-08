package hq3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import eq3.h0;
import wq4.vq5;
import wq4.wq5;

/* loaded from: classes9.dex */
public class b extends n1 implements l0 {

    /* renamed from: d */
    public u0 f264346d;

    /* renamed from: e */
    public final o f264347e;

    /* renamed from: f */
    public d f264348f;

    public b(float f16, float f17, int i16, String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vq5();
        lVar.f66575b = new wq5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/card/shakecard";
        lVar.f66577d = 1250;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f264347e = oVarA;
        vq5 vq5Var = (vq5) oVarA.f66620a.f66594a;
        vq5Var.f412739e = f17;
        vq5Var.f412738d = f16;
        vq5Var.f412740f = i16;
        vq5Var.f412741g = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f264346d = u0Var;
        return dispatch(sVar, this.f264347e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1250;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneShakeCard", "onGYNetEnd, getType = 1250 errType = " + i17 + " errCode = " + i18, null);
        if (i17 == 0 && i18 == 0) {
            wq5 wq5Var = (wq5) this.f264347e.f66621b.f66604a;
            if (wq5Var != null) {
                d dVar = new d();
                this.f264348f = dVar;
                dVar.f264355a = wq5Var.f413635d;
                dVar.f264356b = wq5Var.f413636e;
                dVar.f264357c = wq5Var.f413637f;
                dVar.f264358d = wq5Var.f413638g;
                dVar.f264359e = wq5Var.f413641m;
                dVar.f264360f = wq5Var.f413642n;
                dVar.f264361g = wq5Var.f413643o;
                dVar.f264362h = wq5Var.f413644p;
                dVar.f264363i = wq5Var.f413645q;
                dVar.f264364j = wq5Var.f413646r;
                dVar.f264365k = wq5Var.f413647s;
                dVar.f264366l = wq5Var.f413648t;
                dVar.f264367m = wq5Var.f413649u;
                dVar.f264368n = wq5Var.f413650v;
                dVar.f264369o = wq5Var.f413651w;
                dVar.f264370p = wq5Var.f413652x;
                h0.fa().f264354f = this.f264348f.f264367m;
            } else {
                d dVar2 = new d();
                this.f264348f = dVar2;
                dVar2.f264355a = 3;
                dVar2.f264367m = h0.fa().f264354f;
            }
        } else {
            d dVar3 = new d();
            this.f264348f = dVar3;
            dVar3.f264355a = 3;
            dVar3.f264367m = h0.fa().f264354f;
        }
        this.f264346d.onSceneEnd(i17, i18, str, this);
    }
}
