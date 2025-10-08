package g32;

import java.util.ArrayList;
import java.util.LinkedList;
import wq4.al2;
import wq4.n11;
import wq4.o11;
import wq4.o71;
import wq4.u71;
import wq4.v71;

/* loaded from: classes2.dex */
public final class r0 extends qp2.j {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(int i16, com.tencent.mm.protobuf.g gVar, u71 location, String keyword, int i17, int i18, String finderUsername, u71 u71Var, al2 al2Var, boolean z16) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(location, "location");
        kotlin.jvm.internal.o.g(keyword, "keyword");
        kotlin.jvm.internal.o.g(finderUsername, "finderUsername");
        n11 n11Var = new n11();
        n11Var.set(1, i4.f235504a.b(23298, al2Var));
        n11Var.set(2, Integer.valueOf(i16));
        n11Var.set(3, gVar);
        n11Var.set(4, location);
        n11Var.set(5, keyword);
        n11Var.set(6, Integer.valueOf(i17));
        n11Var.set(7, Integer.valueOf(i18));
        n11Var.set(8, finderUsername);
        n11Var.set(9, u71Var);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = n11Var;
        lVar.f66575b = new o11();
        lVar.f66577d = 23298;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetlbslist";
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("init GetLbsList reqScene:");
        sb6.append(i16);
        sb6.append(" keyword:");
        sb6.append(keyword);
        sb6.append(" location:[");
        sb6.append(location.getFloat(0));
        sb6.append(", ");
        sb6.append(location.getFloat(1));
        sb6.append("] materialLocation:[");
        sb6.append(u71Var != null ? Float.valueOf(u71Var.getFloat(0)) : null);
        sb6.append(", ");
        sb6.append(u71Var != null ? Float.valueOf(u71Var.getFloat(1)) : null);
        sb6.append(']');
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderGetLbsList", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ArrayList arrayList;
        o11 resp = (o11) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("errType ");
        sb6.append(i16);
        sb6.append(", errCode ");
        sb6.append(i17);
        sb6.append(", errMsg ");
        sb6.append(str);
        sb6.append(' ');
        LinkedList<v71> list = resp.getList(3);
        if (list != null) {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (v71 v71Var : list) {
                StringBuilder sb7 = new StringBuilder();
                String string = v71Var.getString(1);
                if (string == null) {
                    o71 o71Var = (o71) v71Var.getCustom(6);
                    string = o71Var != null ? o71Var.getString(0) : null;
                }
                sb7.append(string);
                sb7.append('\n');
                arrayList.add(sb7.toString());
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderGetLbsList", sb6.toString(), null);
    }
}
