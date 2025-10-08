package g32;

import wq4.al2;
import wq4.hp0;
import wq4.ip0;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class r4 extends qp2.u {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235669g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235670h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f235671i;

    /* renamed from: m, reason: collision with root package name */
    public final int f235672m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(String req_username, long j16, String encryptedFeedId, long j17, com.tencent.mm.protobuf.g gVar, int i16, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(req_username, "req_username");
        kotlin.jvm.internal.o.g(encryptedFeedId, "encryptedFeedId");
        this.f235671i = true;
        b32.s1 s1VarB = b32.h.f11556a.b(req_username);
        String str = s1VarB != null ? s1VarB.field_firstPageMD5 : null;
        str = str == null ? "" : str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderaduserpage";
        lVar.f66577d = 6692;
        hp0 hp0Var = new hp0();
        hp0Var.set(1, req_username);
        hp0Var.set(2, Long.valueOf(j17));
        hp0Var.set(3, str);
        i4 i4Var = i4.f235504a;
        hp0Var.set(9, i4Var.m());
        hp0Var.set(4, np2.c.f(al2Var));
        hp0Var.set(6, i4Var.b(6692, al2Var));
        rq0 rq0Var = (rq0) hp0Var.getCustom(6);
        if (rq0Var != null) {
            rq0Var.set(1, Integer.valueOf(al2Var != null ? al2Var.getInteger(7) : 0));
        }
        if (wk5.i0.o(hp0Var.getString(1), hp0Var.getString(4), false, 2, null)) {
            hp0Var.set(5, 1);
        }
        rq0 rq0Var2 = (rq0) hp0Var.getCustom(6);
        rq0 rq0Var3 = (rq0) hp0Var.getCustom(6);
        i4Var.h(rq0Var2, ph5.b0.c(new oh5.l(Integer.valueOf(rq0Var3 != null ? rq0Var3.getInteger(1) : 0), Long.valueOf(j16))), null);
        hp0Var.set(10, Long.valueOf(j16));
        hp0Var.set(11, encryptedFeedId);
        hp0Var.set(7, gVar);
        ip0 ip0Var = new ip0();
        lVar.f66574a = hp0Var;
        lVar.f66575b = ip0Var;
        this.f235669g = lVar.a();
        this.f235672m = i16;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneAdFeedListval", "NetSceneFinderUserPage init maxId " + j17 + " username " + req_username + " pullType " + i16 + " fpMD5 " + str, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneAdFeedListval", "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f235669g.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderAdUserPageResponse");
            this.f235671i = ((ip0) fVar).getInteger(6) == 1;
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235670h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235670h = u0Var;
        return dispatch(sVar, this.f235669g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6692;
    }
}
