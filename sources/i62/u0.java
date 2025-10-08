package i62;

import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import g32.i4;
import rg0.j1;
import wq4.b62;
import wq4.c62;

/* loaded from: classes.dex */
public final class u0 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final String f267358g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f267359h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f267360i;

    public u0() {
        super(null, 1, null);
        this.f267358g = "FLive.NetSceneFinderLiveVerify";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        b62 b62Var = new b62();
        b62Var.set(1, i4.f235504a.a(5231));
        lVar.f66574a = b62Var;
        lVar.f66575b = new c62();
        lVar.f66577d = 5231;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveverify";
        this.f267359h = lVar.a();
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        Object[] objArr = {Integer.valueOf(i17), Integer.valueOf(i18)};
        String str2 = this.f267358g;
        m2.j(str2, "onGYNetEnd, errType: %s, errCode: %s", objArr);
        if (i17 == 0 && i18 == 0) {
            m2.j(str2, "NetSceneFinderLiveVerify " + ah0.b0.g(O()), null);
        }
        j1.u().d().x(y2.USERINFO_FINDER_LIVE_VERIFY_BOOLEAN_SYNC, Boolean.valueOf(O().getBoolean(1)));
        com.tencent.mm.modelbase.u0 u0Var = this.f267360i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public final c62 O() {
        com.tencent.mm.modelbase.o oVar = this.f267359h;
        kotlin.jvm.internal.o.d(oVar);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveVerifyResp");
        return (c62) fVar;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f267360i = u0Var;
        return dispatch(sVar, this.f267359h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5231;
    }
}
