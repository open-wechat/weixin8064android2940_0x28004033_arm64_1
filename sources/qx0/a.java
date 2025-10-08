package qx0;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.aa;
import wq4.ba;
import wq4.do4;

/* loaded from: classes2.dex */
public class a extends i {
    public a(String str, String str2, String str3, List list) {
        x8.G1(str3);
        aa aaVar = new aa();
        aaVar.f394563g = str3;
        aaVar.f394560d = str2;
        do4 do4Var = new do4();
        do4Var.f397473d = str;
        aaVar.f394561e = do4Var;
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            do4 do4Var2 = new do4();
            do4Var2.f397473d = str4;
            linkedList.add(do4Var2);
        }
        aaVar.f394562f = linkedList;
        l lVar = new l();
        lVar.f66574a = aaVar;
        lVar.f66575b = new ba();
        lVar.f66576c = "/cgi-bin/micromsg-bin/approveaddopenimchatroommember";
        lVar.f66577d = 941;
        k(lVar.a());
    }
}
