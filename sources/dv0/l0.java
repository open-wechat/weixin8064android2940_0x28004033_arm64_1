package dv0;

import wq4.c83;
import wq4.d83;

/* loaded from: classes2.dex */
public class l0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f216368d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f216369e;

    /* renamed from: f, reason: collision with root package name */
    public String f216370f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f216371g = "";

    /* renamed from: h, reason: collision with root package name */
    public final int f216372h;

    public l0(int i16) {
        this.f216372h = 0;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new c83();
        lVar.f66575b = new d83();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getinvitefriendsmsg";
        lVar.f66577d = 1803;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f216369e = oVarA;
        ((c83) oVarA.f66620a.f66594a).f396222d = i16;
        this.f216372h = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f216368d = u0Var;
        return dispatch(sVar, this.f216369e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1803;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            this.f216368d.onSceneEnd(i17, i18, str, this);
            return;
        }
        d83 d83Var = (d83) this.f216369e.f66621b.f66604a;
        this.f216370f = d83Var.f397216d;
        this.f216371g = d83Var.f397217e;
        this.f216368d.onSceneEnd(i17, i18, str, this);
    }
}
