package qe2;

import java.util.Iterator;
import java.util.LinkedList;
import wq4.im1;
import wq4.ur1;

/* loaded from: classes.dex */
public final class k2 extends kotlin.jvm.internal.q implements di5.p {
    public k2(o82.d dVar) {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        im1 im1Var = (im1) obj;
        im1 im1Var2 = (im1) obj2;
        boolean z16 = false;
        if (im1Var != null && im1Var2 != null) {
            LinkedList list = im1Var.getList(1);
            LinkedList list2 = im1Var2.getList(1);
            if (im1Var.getInteger(2) == im1Var2.getInteger(2) && list.size() == list2.size()) {
                Iterator it = list.iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        z16 = true;
                        break;
                    }
                    Object next = it.next();
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    ur1 ur1Var = (ur1) next;
                    Object obj3 = list2.get(i16);
                    if (obj3 != null) {
                        if (!(((ur1) obj3).getInteger(0) == ur1Var.getInteger(0))) {
                            break;
                        }
                        i16 = i17;
                    } else {
                        break;
                    }
                }
            }
        }
        return Boolean.valueOf(z16);
    }
}
