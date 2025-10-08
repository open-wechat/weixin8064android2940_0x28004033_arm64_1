package km;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.f80;
import wq4.g80;

/* loaded from: classes2.dex */
public class e extends com.tencent.mm.modelbase.i {
    public e(String str, LinkedList linkedList) {
        x8.c1(linkedList, ";");
        f80 f80Var = new f80();
        f80Var.f398860d = str;
        f80Var.f398861e = linkedList;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = f80Var;
        lVar.f66575b = new g80();
        lVar.f66576c = "/cgi-bin/micromsg-bin/delchatroomadmin";
        lVar.f66577d = 259;
        k(lVar.a());
    }
}
