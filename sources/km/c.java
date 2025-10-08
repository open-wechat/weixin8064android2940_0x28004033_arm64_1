package km;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.iw;
import wq4.p6;
import wq4.q6;

/* loaded from: classes.dex */
public class c extends com.tencent.mm.modelbase.i {
    public c(String str, LinkedList linkedList) {
        boolean z16 = x8.f182599a;
        if (linkedList != null) {
            linkedList.size();
        }
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            iw iwVar = new iw();
            iwVar.f401917d = str2;
            linkedList2.add(iwVar);
        }
        p6 p6Var = new p6();
        p6Var.f407134d = str == null ? "" : str;
        p6Var.f407135e = linkedList2.size();
        p6Var.f407136f = linkedList2;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = p6Var;
        lVar.f66575b = new q6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/alterchatroomwatchmembers";
        lVar.f66577d = 447;
        k(lVar.a());
    }
}
