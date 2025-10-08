package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.d11;
import wq4.e11;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class p0 extends qp2.o {
    /* JADX WARN: Illegal instructions before constructor call */
    public p0(com.tencent.mm.protobuf.g gVar, al2 al2Var, int i16, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        al2Var = (i17 & 2) != 0 ? null : al2Var;
        i16 = (i17 & 4) != 0 ? 0 : i16;
        z16 = (i17 & 8) != 0 ? false : z16;
        super(al2Var, null, 2, null);
        d11 d11Var = new d11();
        d11Var.set(1, !z16 ? i4.f235504a.a(11452) : i4.f235504a.b(11452, al2Var));
        d11Var.set(2, np2.c.f(al2Var));
        d11Var.set(3, gVar);
        d11Var.set(4, Integer.valueOf(i16));
        e11 e11Var = new e11();
        e11Var.set(0, new kd());
        kd kdVar = (kd) e11Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = d11Var;
        lVar.f66575b = e11Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetglobalfavlist";
        lVar.f66577d = 11452;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetCollectionList", "init, lastBuffer:" + gVar, null);
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        e11 resp = (e11) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        LinkedList<FinderObject> list = resp.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        for (FinderObject finderObject : list) {
            o30 o30Var = FinderItem.Companion;
            kotlin.jvm.internal.o.d(finderObject);
            arrayList.add(o30Var.a(finderObject, 0));
        }
        return arrayList;
    }

    @Override // qp2.o
    public long B() {
        com.tencent.mm.protobuf.f fVar = this.f66557f.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetGlobalFavListRequest");
        rq0 rq0Var = (rq0) ((d11) fVar).getCustom(1);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // qp2.o, qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        e11 resp = (e11) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        super.z(i16, i17, str, resp, n1Var);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetCollectionList", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread() + ' ', null);
    }
}
