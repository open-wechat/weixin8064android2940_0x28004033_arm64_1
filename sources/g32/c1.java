package g32;

import java.util.ArrayList;
import java.util.LinkedList;
import wq4.al2;
import wq4.q71;
import wq4.r31;
import wq4.r71;
import wq4.s31;

/* loaded from: classes7.dex */
public final class c1 extends qp2.j {

    /* renamed from: t */
    public static final b1 f235388t = new b1(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(String username, q71 q71Var, q71 q71Var2, al2 al2Var) {
        super(al2Var, null, 2, null);
        kotlin.jvm.internal.o.g(username, "username");
        r31 r31Var = new r31();
        r31Var.set(1, i4.f235504a.b(7566, al2Var));
        r31Var.set(3, username);
        if (q71Var != null) {
            r31Var.getList(2).add(q71Var);
        }
        if (q71Var2 != null) {
            r31Var.getList(2).add(q71Var2);
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = r31Var;
        lVar.f66575b = new s31();
        lVar.f66577d = 7566;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findergetnewlbslist";
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderGetNewLbsList", "init GetLbsList", null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, com.tencent.mm.modelbase.n1 n1Var) {
        ArrayList arrayList;
        s31 resp = (s31) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("errType ");
        sb6.append(i16);
        sb6.append(", errCode ");
        sb6.append(i17);
        sb6.append(", errMsg ");
        sb6.append(str);
        sb6.append(' ');
        LinkedList<r71> list = resp.getList(1);
        if (list != null) {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (r71 r71Var : list) {
                arrayList.add("lbs_type:" + r71Var.getInteger(0) + " city:" + r71Var.getString(3) + ' ' + r71Var.getList(4) + '\n');
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("CgiFinderGetNewLbsList", sb6.toString(), null);
    }
}
