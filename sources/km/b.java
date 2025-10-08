package km;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.p3;
import wq4.q3;

/* loaded from: classes2.dex */
public class b extends com.tencent.mm.modelbase.i {
    public b(String str, LinkedList linkedList) {
        x8.c1(linkedList, ";");
        p3 p3Var = new p3();
        p3Var.f407020d = str;
        p3Var.f407021e = linkedList;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = p3Var;
        lVar.f66575b = new q3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/addchatroomadmin";
        lVar.f66577d = q51.i.CTRL_INDEX;
        k(lVar.a());
    }
}
