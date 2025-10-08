package g32;

import java.util.LinkedList;
import wq4.d31;
import wq4.e31;

/* loaded from: classes2.dex */
public final class o5 extends qp2.u {

    /* renamed from: g */
    public final String f235616g;

    /* renamed from: h */
    public final com.tencent.mm.modelbase.o f235617h;

    /* renamed from: i */
    public com.tencent.mm.modelbase.u0 f235618i;

    /* renamed from: m */
    public final String f235619m;

    /* renamed from: n */
    public int f235620n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5(String username, com.tencent.mm.protobuf.g gVar, int i16) {
        super(null, 1, null);
        kotlin.jvm.internal.o.g(username, "username");
        this.f235616g = username;
        this.f235619m = "Finder.NetSceneFinderGetMentionedFeed";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3810;
        d31 d31Var = new d31();
        d31Var.set(2, username);
        d31Var.set(3, gVar);
        d31Var.set(5, Integer.valueOf(i16));
        d31Var.set(4, i4.f235504a.a(3810));
        lVar.f66574a = d31Var;
        lVar.f66577d = 3810;
        lVar.f66575b = new e31();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetmentionedlist";
        this.f235617h = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetMentionedFeed", "NetSceneFinderGetMentionedFeed init: " + username + " lastBuffer:" + gVar, null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        String str2 = this.f235619m;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            StringBuilder sb6 = new StringBuilder("friendUsername ");
            sb6.append(this.f235616g);
            sb6.append(' ');
            com.tencent.mm.protobuf.f fVar = this.f235617h.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetMentionedListResponse");
            LinkedList list = ((e31) fVar).getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            sb6.append(j42.i0.j(list));
            com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235618i;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235618i = u0Var;
        return dispatch(sVar, this.f235617h, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3810;
    }

    public /* synthetic */ o5(String str, com.tencent.mm.protobuf.g gVar, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(str, gVar, (i17 & 4) != 0 ? 1 : i16);
    }
}
