package vx0;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.do4;

/* loaded from: classes2.dex */
public abstract class d {
    public static LinkedList a(List list) {
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            do4 do4Var = new do4();
            do4Var.f397473d = str;
            linkedList.add(do4Var);
        }
        return linkedList;
    }
}
