package g32;

import android.content.Context;
import wq4.al2;
import wq4.c12;
import wq4.d12;

/* loaded from: classes7.dex */
public final class c5 extends qp2.u {

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f235393g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235394h;

    /* renamed from: i */
    public d12 f235395i;

    /* JADX WARN: Illegal instructions before constructor call */
    public c5(String query, String offset, int i16, al2 al2Var, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 4) != 0 ? 0 : i16;
        al2Var = (i17 & 8) != 0 ? null : al2Var;
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(offset, "offset");
        super(al2Var);
        this.f235395i = new d12();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 4140;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivesearchmoregames";
        c12 c12Var = new c12();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        c12Var.set(1, np2.c.e(context));
        c12Var.set(2, query);
        c12Var.set(3, offset);
        c12Var.set(4, Integer.valueOf(i16));
        c12Var.set(5, com.tencent.mm.plugin.finder.assist.b3.f96532a.f());
        lVar.f66574a = c12Var;
        lVar.f66575b = new d12();
        this.f235393g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGameSearch", "NetSceneFinderGameSearch init: query = " + query + ", offset = " + offset + ", scene = " + i16, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGameSearch", "errType %d, errCode %d, errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.protobuf.f fVar = this.f235393g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveSearchMoreGamesResponse");
        this.f235395i = (d12) fVar;
        com.tencent.mm.modelbase.u0 u0Var = this.f235394h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235394h = u0Var;
        return dispatch(sVar, this.f235393g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4140;
    }
}
