package rb2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import md2.k4;
import qb2.nc;
import wq4.ku1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class i0 {
    public i0(kotlin.jvm.internal.i iVar) {
    }

    public final ku1 a(String content, int i16, int i17, String productId) {
        String strM;
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(productId, "productId");
        ku1 ku1Var = new ku1();
        ku1Var.set(2, content);
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar == null || (strM = k4.f304092a.o0(eVar).getNickname()) == null) {
            strM = nt0.w1.m();
        }
        ku1Var.set(0, strM);
        ku1Var.set(3, Integer.valueOf(i16));
        ku1Var.set(13, Integer.valueOf(i17));
        ku1Var.set(12, Integer.valueOf(i17 > 0 ? 1 : 0));
        th1 th1Var = new th1();
        tb2.e eVar2 = nc.E;
        th1Var.set(0, eVar2 != null ? k4.f304092a.o0(eVar2) : null);
        tb2.e eVar3 = nc.E;
        th1Var.set(11, eVar3 != null ? ((zd2.v0) eVar3.a(zd2.v0.class)).S3() : null);
        th1Var.set(7, Integer.valueOf(k4.f304092a.h0()));
        FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
        th1Var.set(6, finderContact != null ? finderContact.getNickname() : null);
        ku1Var.set(8, th1Var);
        if (i17 == 4) {
            ku1Var.set(14, productId);
        }
        return ku1Var;
    }
}
