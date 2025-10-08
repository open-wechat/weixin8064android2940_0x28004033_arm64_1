package g32;

import wq4.al2;
import wq4.q63;
import wq4.r63;

/* loaded from: classes2.dex */
public final class c6 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final int f235396g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235397h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235398i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6(String friendUsername, com.tencent.mm.protobuf.g gVar, int i16, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(friendUsername, "friendUsername");
        this.f235396g = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 6850;
        q63 q63Var = new q63();
        q63Var.set(1, i4.f235504a.b(6850, al2Var));
        q63Var.set(3, gVar);
        q63Var.set(4, friendUsername);
        q63Var.set(2, Integer.valueOf(i16));
        oh5.l lVarC3 = ((to2.c0) d05.u.f207372a.e(dz0.w6.class).a(to2.c0.class)).C3();
        q63Var.set(5, Float.valueOf(((Number) lVarC3.f319907d).floatValue()));
        q63Var.set(6, Float.valueOf(((Number) lVarC3.f319908e).floatValue()));
        lVar.f66574a = q63Var;
        lVar.f66575b = new r63();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getfinderpoilist";
        this.f235397h = lVar.a();
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderPoiListStream", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f235398i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235398i = u0Var;
        return dispatch(sVar, this.f235397h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6850;
    }
}
