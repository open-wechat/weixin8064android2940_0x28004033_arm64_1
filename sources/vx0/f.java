package vx0;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.fo4;
import wq4.fw;

/* loaded from: classes7.dex */
public abstract class f {
    public static LinkedList a(List list) {
        LinkedList linkedList = new LinkedList();
        if (list == null) {
            return linkedList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fo4 fo4Var = (fo4) it.next();
            fw fwVar = new fw();
            fwVar.f399434d = fo4Var.f399248d;
            fwVar.f399435e = fo4Var.f399249e;
            fwVar.f399436f = fo4Var.f399250f;
            fwVar.f399437g = fo4Var.f399251g;
            fwVar.f399438h = fo4Var.f399252h;
            fwVar.f399439i = fo4Var.f399253i;
            fwVar.f399440m = fo4Var.f399256o;
            linkedList.add(fwVar);
        }
        return linkedList;
    }
}
