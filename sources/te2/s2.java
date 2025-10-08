package te2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.jo1;
import wq4.q00;
import wq4.y24;

/* loaded from: classes.dex */
public final class s2 {
    public s2(kotlin.jvm.internal.i iVar) {
    }

    public final List a(List chooseProductList, List productList) {
        Object next;
        kotlin.jvm.internal.o.g(chooseProductList, "chooseProductList");
        kotlin.jvm.internal.o.g(productList, "productList");
        ArrayList arrayList = new ArrayList();
        Iterator it = chooseProductList.iterator();
        while (it.hasNext()) {
            q00 q00Var = (q00) it.next();
            Iterator it5 = productList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                jo1 jo1Var = (jo1) ((y24) next).getCustom(1);
                if (kotlin.jvm.internal.o.b(jo1Var != null ? jo1Var.getString(0) : null, q00Var.getString(0))) {
                    break;
                }
            }
            y24 y24Var = (y24) next;
            jo1 jo1Var2 = y24Var != null ? (jo1) y24Var.getCustom(1) : null;
            if (jo1Var2 != null) {
                arrayList.add(new t2(false, 0, q00Var, jo1Var2));
            }
        }
        return arrayList;
    }
}
