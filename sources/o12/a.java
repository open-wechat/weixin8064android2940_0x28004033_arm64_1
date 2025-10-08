package o12;

import java.util.Iterator;
import java.util.LinkedList;
import q12.b;
import wq4.rf2;
import wq4.vf2;

/* loaded from: classes2.dex */
public abstract class a {
    public static final vf2 a(b bVar) {
        rf2 rf2Var;
        LinkedList list;
        Object obj = null;
        if (bVar == null || (rf2Var = (rf2) bVar.D0().getCustom(28)) == null || (list = rf2Var.getList(0)) == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            boolean z16 = true;
            if (((vf2) next).getInteger(0) != 1) {
                z16 = false;
            }
            if (z16) {
                obj = next;
                break;
            }
        }
        return (vf2) obj;
    }
}
