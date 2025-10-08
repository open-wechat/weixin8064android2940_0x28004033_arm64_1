package km;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.List;
import wq4.y9;
import wq4.z9;

/* loaded from: classes7.dex */
public class d extends com.tencent.mm.modelbase.i {
    public d(long j16, String str, String str2, String str3, List list) {
        x8.G1(str3);
        y9 y9Var = new y9();
        y9Var.f415005f = str;
        y9Var.f415003d = str2;
        y9Var.f415004e = str3;
        y9Var.f415006g = new LinkedList(list);
        y9Var.f415007h = j16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = y9Var;
        lVar.f66575b = new z9();
        lVar.f66576c = "/cgi-bin/micromsg-bin/approveaddchatroommember";
        lVar.f66577d = 774;
        k(lVar.a());
    }
}
