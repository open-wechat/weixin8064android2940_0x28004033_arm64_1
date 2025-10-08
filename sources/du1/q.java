package du1;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.q53;
import wq4.r53;

/* loaded from: classes4.dex */
public class q extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f216129d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f216130e;

    /* renamed from: f, reason: collision with root package name */
    public final String f216131f;

    /* renamed from: g, reason: collision with root package name */
    public final int f216132g;

    /* renamed from: h, reason: collision with root package name */
    public final int f216133h;

    public q(String str, int i16, int i17) {
        this.f216131f = str;
        this.f216132g = i16;
        this.f216133h = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new q53();
        lVar.f66575b = new r53();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getemotiondetail";
        lVar.f66577d = 412;
        lVar.f66578e = 211;
        lVar.f66579f = 1000000211;
        this.f216129d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        int i16 = this.f216132g;
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = this.f216133h;
        Integer numValueOf2 = Integer.valueOf(i17);
        String str = this.f216131f;
        m2.j("MicroMsg.emoji.NetSceneGetEmotionDetail", "ProductID:%s, Scene:%d, Version:%d", str, numValueOf, numValueOf2);
        this.f216130e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216129d;
        q53 q53Var = (q53) oVar.f66620a.f66594a;
        q53Var.f408041d = str;
        q53Var.f408042e = i16;
        q53Var.f408043f = i17;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 412;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.emoji.NetSceneGetEmotionDetail", "ErrType:" + i17 + "   errCode:" + i18, null);
        if (i17 != 0 && i18 != 0 && i18 != 5) {
            this.f216130e.onSceneEnd(i17, i18, str, this);
            return;
        }
        if (i17 == 0 && i18 == 0) {
            ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().d().G0(this.f216131f, (r53) this.f216129d.f66621b.f66604a, k2.f(a3.f181960a));
        }
        this.f216130e.onSceneEnd(i17, i18, str, this);
    }
}
