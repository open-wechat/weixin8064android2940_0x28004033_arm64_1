package g32;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.al2;
import wq4.b61;
import wq4.c61;
import wq4.d61;
import wq4.e61;
import wq4.kd;
import wq4.oh5;
import wq4.rq0;
import wq4.tt2;
import wq4.tz1;

/* loaded from: classes2.dex */
public final class n1 extends qp2.o {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(String username, int i16, long j16, long j17, String sessionBuffer, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(sessionBuffer, "sessionBuffer");
        b61 b61Var = new b61();
        b61Var.f395323d = username;
        b61Var.f395325f = i16;
        b61Var.f395327h = j16;
        b61Var.f395328i = j17;
        i4 i4Var = i4.f235504a;
        rq0 rq0VarA = i4Var.a(11847);
        b61Var.f395324e = rq0VarA;
        i4Var.i(rq0VarA, j16, sessionBuffer);
        a20 a20Var = a20.f118939a;
        a20Var.k0().j();
        if (((Boolean) a20Var.k0().p()).booleanValue()) {
            b61Var.f395330n = 4L;
        }
        c61 c61Var = new c61();
        c61Var.setBaseResponse(new kd());
        kd baseResponse = c61Var.getBaseResponse();
        if (baseResponse != null) {
            baseResponse.f403045e = new oh5();
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = b61Var;
        lVar.f66575b = c61Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderhomepage";
        lVar.f66577d = 11847;
        k(lVar.a());
    }

    @Override // qp2.o
    public List A(com.tencent.mm.protobuf.f fVar) {
        LinkedList<d61> linkedList;
        tz1 tz1Var;
        LinkedList<FinderObject> linkedList2;
        LinkedList<FinderObject> linkedList3;
        c61 resp = (c61) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        ArrayList arrayList = new ArrayList();
        e61 e61Var = resp.f396191d;
        if (e61Var != null && (linkedList = e61Var.f397961d) != null) {
            for (d61 d61Var : linkedList) {
                int i16 = d61Var.f397148d;
                if (i16 == 2) {
                    tt2 tt2Var = d61Var.f397151g;
                    if (tt2Var != null && (linkedList3 = tt2Var.f411034d) != null) {
                        ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList3, 10));
                        for (FinderObject finderObject : linkedList3) {
                            o30 o30Var = FinderItem.Companion;
                            kotlin.jvm.internal.o.d(finderObject);
                            arrayList2.add(o30Var.a(finderObject, 0));
                        }
                        arrayList.addAll(arrayList2);
                    }
                } else if (i16 == 6 && (tz1Var = d61Var.f397158q) != null && (linkedList2 = tz1Var.f411167d) != null) {
                    ArrayList arrayList3 = new ArrayList(ph5.d0.q(linkedList2, 10));
                    for (FinderObject finderObject2 : linkedList2) {
                        o30 o30Var2 = FinderItem.Companion;
                        kotlin.jvm.internal.o.d(finderObject2);
                        arrayList3.add(o30Var2.a(finderObject2, 0));
                    }
                    arrayList.addAll(arrayList3);
                }
            }
        }
        return arrayList;
    }

    @Override // qp2.o
    public long B() {
        com.tencent.mm.protobuf.f fVar = this.f66557f.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderHomePageRequest");
        rq0 rq0Var = ((b61) fVar).f395324e;
        if (rq0Var != null) {
            return rq0Var.getLong(5);
        }
        return 0L;
    }
}
