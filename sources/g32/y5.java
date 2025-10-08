package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.rq0;
import wq4.wf2;
import wq4.xf2;

/* loaded from: classes2.dex */
public final class y5 extends qp2.w {

    /* renamed from: g */
    public final String f235813g;

    /* renamed from: h */
    public final int f235814h;

    /* renamed from: i */
    public final String f235815i;

    /* renamed from: m */
    public final com.tencent.mm.modelbase.o f235816m;

    /* renamed from: n */
    public com.tencent.mm.modelbase.u0 f235817n;

    /* renamed from: o */
    public List f235818o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(String username, long j16, String refObjectNonceId, com.tencent.mm.protobuf.g gVar, int i16, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(refObjectNonceId, "refObjectNonceId");
        this.f235813g = username;
        this.f235814h = i16;
        this.f235815i = "Finder.NetSceneFinderOriginalUserFeeds";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3581;
        wf2 wf2Var = new wf2();
        wf2Var.set(1, username);
        wf2Var.set(2, Long.valueOf(j16));
        wf2Var.set(5, refObjectNonceId);
        wf2Var.set(3, np2.c.f(al2Var));
        wf2Var.set(4, gVar);
        wf2Var.set(6, i4.f235504a.a(3581));
        lVar.f66574a = wf2Var;
        lVar.f66577d = 3581;
        lVar.f66575b = new xf2();
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderoriginaluserfeeds";
        this.f235816m = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderOriginalUserFeeds", "NetSceneFinderOriginalUserFeeds " + j16, null);
    }

    @Override // qp2.w
    public List O(com.tencent.mm.network.v0 v0Var) {
        com.tencent.mm.protobuf.f fVar = this.f235816m.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderOriginalUserFeedsResponse");
        LinkedList<FinderObject> list = ((xf2) fVar).getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.w
    public long P() {
        com.tencent.mm.protobuf.f fVar = this.f235816m.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderOriginalUserFeedsRequest");
        rq0 rq0Var = (rq0) ((wf2) fVar).getCustom(6);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235817n = u0Var;
        return dispatch(sVar, this.f235816m, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3581;
    }

    @Override // qp2.u, com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        String str2 = this.f235815i;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f235816m.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderOriginalUserFeedsResponse");
            LinkedList list = ((xf2) fVar).getList(1);
            kotlin.jvm.internal.o.d(list);
            com.tencent.mm.sdk.platformtools.m2.j(str2, "onGYNetEnd list:" + list.size(), null);
            boolean z16 = this.f235814h != 2;
            dl2.s sVar = dl2.t.f214868a;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (j42.i0.x((FinderObject) obj)) {
                    arrayList.add(obj);
                }
            }
            List listJ = sVar.j(arrayList, 2, null);
            this.f235818o = listJ;
            if (z16) {
                dl2.s sVar2 = dl2.t.f214868a;
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(listJ, 10));
                Iterator it = listJ.iterator();
                while (it.hasNext()) {
                    arrayList2.add(dl2.t.f214868a.p((FinderItem) it.next()));
                }
                sVar2.m(arrayList2, 2, this.f235813g, z16);
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235817n;
        if (u0Var != null) {
            kotlin.jvm.internal.o.d(u0Var);
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
