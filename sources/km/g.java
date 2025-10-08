package km;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.v80;
import wq4.w80;

/* loaded from: classes4.dex */
public class g extends com.tencent.mm.modelbase.i {
    public g(String str, LinkedList linkedList) {
        x8.c1(linkedList, ";");
        v80 v80Var = new v80();
        v80Var.f412332d = str;
        v80Var.f412333e = linkedList;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = v80Var;
        lVar.f66575b = new w80();
        lVar.f66576c = "/cgi-bin/micromsg-bin/delopenimchatroomadmin";
        lVar.f66577d = 3677;
        k(lVar.a());
    }
}
