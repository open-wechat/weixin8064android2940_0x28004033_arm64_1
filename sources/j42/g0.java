package j42;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.r04;
import wq4.rb2;
import wq4.s04;
import wq4.sb2;
import wq4.xe2;
import wq4.zh4;

/* loaded from: classes2.dex */
public abstract class g0 {
    public static final s04 a(LinkedList linkedList, int i16) {
        LinkedList<rb2> list;
        kotlin.jvm.internal.o.g(linkedList, "<this>");
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sb2 sb2Var = (sb2) it.next();
            zh4 zh4Var = (zh4) sb2Var.getCustom(0);
            if (zh4Var != null && i16 <= zh4Var.getInteger(1) && (list = sb2Var.getList(1)) != null) {
                for (rb2 rb2Var : list) {
                    xe2 xe2Var = (xe2) rb2Var.getCustom(1);
                    int integer = xe2Var != null ? xe2Var.getInteger(2) : -1;
                    xe2 xe2Var2 = (xe2) rb2Var.getCustom(1);
                    boolean z16 = xe2Var2 != null && xe2Var2.getInteger(1) == 0;
                    xe2 xe2Var3 = (xe2) rb2Var.getCustom(1);
                    boolean z17 = xe2Var3 != null && xe2Var3.getInteger(3) == 0;
                    if (integer >= i16 && z16 && z17) {
                        r04 r04Var = new r04();
                        r04Var.set(1, Integer.valueOf(integer));
                        r04Var.set(0, Long.valueOf(rb2Var.getLong(0)));
                        linkedList2.add(r04Var);
                    }
                }
            }
        }
        s04 s04Var = new s04();
        s04Var.set(0, linkedList2);
        return s04Var;
    }
}
