package k74;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import wq4.b64;
import wq4.s54;
import wq4.t54;

/* loaded from: classes2.dex */
public final class f extends i {
    public f(b64 b64Var) {
        s54 s54Var = new s54();
        if (b64Var != null) {
            b64 b64Var2 = new b64();
            b64Var2.f395338d = b64Var.f395338d;
            b64Var2.f395341g = b64Var.f395341g;
            s54Var.f409616d = b64Var2;
        }
        l lVar = new l();
        lVar.f66577d = 7183;
        lVar.f66576c = "/cgi-bin/mmlistenappsvr/listenreplaceuserconfig";
        lVar.f66574a = s54Var;
        lVar.f66575b = new t54();
        k(lVar.a());
    }
}
