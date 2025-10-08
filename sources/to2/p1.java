package to2;

import java.util.ArrayList;
import java.util.LinkedList;
import wq4.sa5;
import wq4.wa5;

/* loaded from: classes2.dex */
public abstract class p1 {
    public static final String a(sa5 sa5Var) {
        kotlin.jvm.internal.o.g(sa5Var, "<this>");
        StringBuilder sb6 = new StringBuilder("expose_interval=");
        sb6.append(sa5Var.getLong(0));
        sb6.append(" ctrl_type=");
        sb6.append(sa5Var.getInteger(1));
        sb6.append(" mention_count=");
        sb6.append(sa5Var.getLong(3));
        sb6.append(" bypass_info=");
        com.tencent.mm.protobuf.g byteString = sa5Var.getByteString(2);
        sb6.append(byteString != null ? byteString.f181696a.length : -1);
        return sb6.toString();
    }

    public static final String b(wa5 wa5Var) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(wa5Var, "<this>");
        StringBuilder sb6 = new StringBuilder("report_scene=");
        sb6.append(wa5Var.getInteger(0));
        sb6.append(" contextId=");
        sb6.append(wa5Var.getString(1));
        sb6.append(" leftList(");
        sb6.append(wa5Var.getList(6).size());
        sb6.append(")=");
        LinkedList<sa5> list = wa5Var.getList(6);
        ArrayList arrayList2 = null;
        if (list != null) {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (sa5 sa5Var : list) {
                kotlin.jvm.internal.o.d(sa5Var);
                arrayList.add(a(sa5Var));
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        sb6.append(" rightList(");
        sb6.append(wa5Var.getList(7).size());
        sb6.append(")=");
        LinkedList<sa5> list2 = wa5Var.getList(7);
        if (list2 != null) {
            arrayList2 = new ArrayList(ph5.d0.q(list2, 10));
            for (sa5 sa5Var2 : list2) {
                kotlin.jvm.internal.o.d(sa5Var2);
                arrayList2.add(a(sa5Var2));
            }
        }
        sb6.append(arrayList2);
        sb6.append(" session_interval=");
        sb6.append(wa5Var.getInteger(4));
        return sb6.toString();
    }
}
