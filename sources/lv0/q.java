package lv0;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import s53.i0;
import wq4.cu3;

/* loaded from: classes8.dex */
public class q extends i0 {
    public q(List list) {
        super(36);
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(((p) it.next()).f300841a);
        }
        cu3 cu3Var = new cu3();
        cu3Var.f396776d = list.size();
        cu3Var.f396777e = linkedList;
        this.f351967j = cu3Var;
    }
}
