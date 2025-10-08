package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.l01;
import wq4.m01;
import wq4.ni2;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class t6 extends qp2.w {

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235732g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235733h;

    /* renamed from: i, reason: collision with root package name */
    public final String f235734i;

    /* renamed from: m, reason: collision with root package name */
    public int f235735m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(String finderUserName, com.tencent.mm.protobuf.g gVar, al2 al2Var, long j16, int i16, int i17, kotlin.jvm.internal.i iVar) {
        super(al2Var);
        j16 = (i17 & 8) != 0 ? 0L : j16;
        i16 = (i17 & 16) != 0 ? 0 : i16;
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        this.f235734i = "Finder.NetSceneFinerGetFavFeed";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3966;
        l01 l01Var = new l01();
        l01Var.set(3, gVar);
        i4 i4Var = i4.f235504a;
        l01Var.set(1, i4Var.b(3966, al2Var));
        l01Var.set(2, finderUserName);
        l01Var.set(4, Integer.valueOf(i16));
        l01Var.set(6, Long.valueOf(j16));
        l01Var.set(5, i4Var.m());
        lVar.f66574a = l01Var;
        lVar.f66577d = 3966;
        lVar.f66575b = new m01();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetfavlist";
        this.f235732g = lVar.a();
    }

    @Override // qp2.w, qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        super.N(i16, i17, i18, str, v0Var, bArr);
        String str2 = this.f235734i;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        StringBuilder sb6 = new StringBuilder("server increatment size:");
        com.tencent.mm.modelbase.o oVar = this.f235732g;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFavListResponse");
        sb6.append(((m01) fVar).getList(1).size());
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFavListResponse");
            m01 m01Var = (m01) fVar2;
            zi2.a aVar = zi2.a.f445003a;
            ni2 ni2Var = (ni2) m01Var.getCustom(7);
            LinkedList list = m01Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            aVar.b(ni2Var, list, 3966);
            Iterator it = Q().iterator();
            while (it.hasNext()) {
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Kg((FinderObject) it.next(), this.f338769d);
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235733h;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // qp2.w
    public List O(com.tencent.mm.network.v0 v0Var) {
        LinkedList linkedListQ = Q();
        ArrayList arrayList = new ArrayList(ph5.d0.q(linkedListQ, 10));
        Iterator it = linkedListQ.iterator();
        while (it.hasNext()) {
            arrayList.add(o30.b(FinderItem.Companion, (FinderObject) it.next(), 0, 2, null));
        }
        return arrayList;
    }

    @Override // qp2.w
    public long P() {
        com.tencent.mm.protobuf.f fVar = this.f235732g.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFavListRequest");
        rq0 rq0Var = (rq0) ((l01) fVar).getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    public final LinkedList Q() {
        com.tencent.mm.protobuf.f fVar = this.f235732g.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFavListResponse");
        LinkedList list = ((m01) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        return list;
    }

    public final int R() {
        StringBuilder sb6 = new StringBuilder("favCount = ");
        com.tencent.mm.modelbase.o oVar = this.f235732g;
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFavListResponse");
        sb6.append(((m01) fVar).getInteger(4));
        com.tencent.mm.sdk.platformtools.m2.j(this.f235734i, sb6.toString(), null);
        com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFavListResponse");
        return ((m01) fVar2).getInteger(4);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235733h = u0Var;
        return dispatch(sVar, this.f235732g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3966;
    }
}
