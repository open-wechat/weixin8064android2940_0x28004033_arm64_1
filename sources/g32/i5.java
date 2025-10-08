package g32;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.x01;
import wq4.y01;

/* loaded from: classes2.dex */
public final class i5 extends qp2.u {

    /* renamed from: g */
    public final com.tencent.mm.modelbase.o f235511g;

    /* renamed from: h */
    public com.tencent.mm.modelbase.u0 f235512h;

    /* renamed from: i */
    public final String f235513i;

    public i5(com.tencent.mm.protobuf.g gVar) {
        super(null, 1, null);
        this.f235513i = "Finder.NetSceneFinderGetFollowList";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 713;
        x01 x01Var = new x01();
        x01Var.set(1, gVar);
        x01Var.set(3, i4.f235504a.a(713));
        lVar.f66574a = x01Var;
        lVar.f66575b = new y01();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetfollowlist";
        this.f235511g = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetFollowList", "NetSceneFinderGetFollowList init ", null);
    }

    @Override // qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        String str2 = this.f235513i;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            ql3.f.INSTANCE.idkeyStat(1279L, 7L, 1L, false);
        } else {
            ql3.f.INSTANCE.idkeyStat(1279L, 8L, 1L, false);
        }
        com.tencent.mm.modelbase.o oVar = this.f235511g;
        com.tencent.mm.protobuf.f fVar = oVar.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFollowListRequest");
        if (((x01) fVar).getByteString(1) == null) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_FOLLOW_COUNT_INT_SYNC;
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFollowListResponse");
            r2VarD.x(y2Var, Integer.valueOf(((y01) fVar2).getInteger(4)));
        }
        LinkedList linkedListO = O();
        StringBuilder sb6 = new StringBuilder("firstPage ");
        sb6.append(P() == null);
        sb6.append(", get ");
        sb6.append(linkedListO.size());
        sb6.append(" follow contact ");
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        Iterator it = linkedListO.iterator();
        while (it.hasNext()) {
            b32.h.f11556a.k((FinderContact) it.next());
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235512h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    public final LinkedList O() {
        com.tencent.mm.protobuf.f fVar = this.f235511g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFollowListResponse");
        LinkedList list = ((y01) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getContactList(...)");
        return list;
    }

    public final com.tencent.mm.protobuf.g P() {
        com.tencent.mm.protobuf.f fVar = this.f235511g.f66621b.f66604a;
        y01 y01Var = fVar instanceof y01 ? (y01) fVar : null;
        if (y01Var != null) {
            return y01Var.getByteString(2);
        }
        return null;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235512h = u0Var;
        return dispatch(sVar, this.f235511g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 713;
    }
}
