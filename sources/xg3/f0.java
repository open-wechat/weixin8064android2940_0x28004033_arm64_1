package xg3;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes2.dex */
public class f0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f423433d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.o f423434e;

    /* renamed from: f */
    public final boolean f423435f;

    /* renamed from: g */
    public final String f423436g;

    public f0(boolean z16, String str) {
        this.f423436g = "";
        this.f423435f = z16;
        boolean z17 = x8.f182599a;
        this.f423436g = str == null ? "" : str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new r0();
        lVar.f66575b = new s0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/switchpushmail";
        lVar.f66577d = 129;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f423434e = oVarA;
        r0 r0Var = (r0) oVarA.f66620a.f66594a;
        r0Var.f423512d = this.f423435f ? 1 : 2;
        r0Var.f423513e = this.f423436g;
        this.f423433d = u0Var;
        return dispatch(sVar, oVarA, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 129;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            rg0.j1.u().d().w(17, Integer.valueOf(((s0) this.f423434e.f66621b.f66604a).f423516d));
        }
        updateDispatchId(i16);
        this.f423433d.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean uniqueInNetsceneQueue() {
        return true;
    }
}
