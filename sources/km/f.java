package km;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.e4;
import wq4.f4;

/* loaded from: classes4.dex */
public class f extends com.tencent.mm.modelbase.i {
    public f(String str, LinkedList linkedList) {
        x8.c1(linkedList, ";");
        e4 e4Var = new e4();
        e4Var.f397892d = str;
        e4Var.f397893e = linkedList;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = e4Var;
        lVar.f66575b = new f4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/addopenimchatroomadmin";
        lVar.f66577d = 776;
        k(lVar.a());
    }
}
