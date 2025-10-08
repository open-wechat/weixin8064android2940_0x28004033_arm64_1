package h62;

import java.util.ArrayList;
import java.util.LinkedList;
import ph5.d0;
import wq4.yj1;
import wq4.zj1;

/* loaded from: classes3.dex */
public abstract class u {
    public static final String a(yj1 yj1Var) {
        kotlin.jvm.internal.o.g(yj1Var, "<this>");
        return "{product_id:" + yj1Var.f415274e + ", giftId:" + yj1Var.f415273d + '}';
    }

    public static final String b(zj1 zj1Var) {
        kotlin.jvm.internal.o.g(zj1Var, "<this>");
        LinkedList<yj1> gift = zj1Var.f416060e;
        kotlin.jvm.internal.o.f(gift, "gift");
        ArrayList arrayList = new ArrayList(d0.q(gift, 10));
        for (yj1 yj1Var : gift) {
            kotlin.jvm.internal.o.d(yj1Var);
            arrayList.add(a(yj1Var));
        }
        return arrayList.toString();
    }
}
