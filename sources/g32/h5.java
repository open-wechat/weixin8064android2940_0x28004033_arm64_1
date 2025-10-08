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
import wq4.v01;
import wq4.w01;

/* loaded from: classes2.dex */
public final class h5 extends qp2.w {

    /* renamed from: g, reason: collision with root package name */
    public final String f235481g;

    /* renamed from: h, reason: collision with root package name */
    public final long f235482h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f235483i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f235484m;

    /* renamed from: n, reason: collision with root package name */
    public final String f235485n;

    /* renamed from: o, reason: collision with root package name */
    public int f235486o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h5(String friendUsername, long j16, String nonceId, com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        super(al2Var);
        kotlin.jvm.internal.o.g(friendUsername, "friendUsername");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        this.f235481g = friendUsername;
        this.f235482h = j16;
        this.f235485n = "Finder.NetSceneFinderGetFoldedList";
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 3904;
        v01 v01Var = new v01();
        v01Var.set(3, friendUsername);
        v01Var.set(4, Long.valueOf(j16));
        v01Var.set(2, gVar);
        v01Var.set(5, nonceId);
        v01Var.set(1, i4.f235504a.b(3904, al2Var));
        lVar.f66574a = v01Var;
        lVar.f66575b = new w01();
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetfoldedlist";
        this.f235483i = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.NetSceneFinderGetFoldedList", "NetSceneFinderGetFoldedList friendUsername:" + friendUsername + " feedId:" + j16 + " nonceId:" + nonceId, null);
    }

    @Override // qp2.w, qp2.u
    public void N(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        super.N(i16, i17, i18, str, v0Var, bArr);
        String str2 = this.f235485n;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "errType " + i17 + ", errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            ql3.f.INSTANCE.idkeyStat(1279L, 9L, 1L, false);
            com.tencent.mm.sdk.platformtools.m2.j(str2, "friendUsername " + this.f235481g + "  feedId:" + this.f235482h + ' ' + j42.i0.j(Q()), null);
            Iterator it = Q().iterator();
            while (it.hasNext()) {
                ((fk2.f3) bv4.n0.c(fk2.f3.class)).Kg((FinderObject) it.next(), this.f338769d);
            }
        } else {
            ql3.f.INSTANCE.idkeyStat(1279L, 10L, 1L, false);
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f235484m;
        if (u0Var != null) {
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
        com.tencent.mm.protobuf.f fVar = this.f235483i.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFoldedListRequest");
        rq0 rq0Var = (rq0) ((v01) fVar).getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    public final LinkedList Q() {
        com.tencent.mm.protobuf.f fVar = this.f235483i.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFoldedListResponse");
        LinkedList list = ((w01) fVar).getList(1);
        return list == null ? new LinkedList() : list;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f235484m = u0Var;
        return dispatch(sVar, this.f235483i, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 3904;
    }
}
