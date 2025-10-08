package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.h11;
import wq4.i11;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;

/* loaded from: classes2.dex */
public final class q0 extends qp2.o {

    /* renamed from: t */
    public final int f235647t;

    /* renamed from: u */
    public final int f235648u;

    /* renamed from: v */
    public final di5.s f235649v;

    /* renamed from: w */
    public final l3 f235650w;

    /* renamed from: x */
    public final boolean f235651x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(int i16, int i17, di5.s callback, l3 l3Var, com.tencent.mm.protobuf.g gVar, boolean z16, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f235647t = i16;
        this.f235648u = i17;
        this.f235649v = callback;
        this.f235650w = l3Var;
        this.f235651x = z16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        h11 h11Var = new h11();
        h11Var.set(1, np2.c.f(al2Var));
        h11Var.set(4, Integer.valueOf(i17));
        if (z16) {
            Object objM = rg0.j1.u().d().m(j42.y.c(i17), "");
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
            h11Var.set(2, com.tencent.mm.protobuf.g.b(x8.h((String) objM)));
        } else {
            h11Var.set(2, gVar);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetHistory", "[request] tabType=" + i17 + " pullType=" + i16 + " useGlobalLastBuffer=" + z16, null);
        i4 i4Var = i4.f235504a;
        h11Var.set(3, i4Var.b(3814, al2Var));
        h11Var.set(5, i4Var.m());
        lVar.f66574a = h11Var;
        i11 i11Var = new i11();
        i11Var.set(0, new kd());
        kd kdVar = (kd) i11Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = i11Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergethistory";
        lVar.f66577d = 3814;
        k(lVar.a());
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        i11 resp = (i11) fVar;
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
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetHistoryRequest");
        rq0 rq0Var = (rq0) ((h11) fVar).getCustom(3);
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }

    @Override // qp2.o, qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        String strL;
        i11 resp = (i11) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        super.z(i16, i17, str, resp, n1Var);
        l3 l3Var = this.f235650w;
        if (l3Var != null && l3Var.a(i16, i17, str, resp)) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.CgiFinderGetHistory", "has consume.", null);
            return;
        }
        LinkedList list = resp.getList(1);
        kotlin.jvm.internal.o.d(list);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetHistory", "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " pullType=" + this.f235647t + " list=" + list.size() + " last_buffer=" + resp.getByteString(2), null);
        if (i16 == 0 && i17 == 0 && this.f235651x) {
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2VarC = j42.y.c(this.f235648u);
            if (resp.getByteString(2) == null) {
                strL = null;
            } else {
                com.tencent.mm.protobuf.g byteString = resp.getByteString(2);
                strL = x8.l(byteString != null ? byteString.g() : null);
            }
            r2VarD.x(y2VarC, strL);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.CgiFinderGetHistory", j42.i0.j(list), null);
        this.f235649v.v(Integer.valueOf(i16), Integer.valueOf(i17), str, resp, n1Var);
    }
}
