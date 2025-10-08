package k74;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import wq4.a64;
import wq4.z54;

/* loaded from: classes2.dex */
public final class g extends i {
    public g(String str, com.tencent.mm.protobuf.g gVar) {
        z54 z54Var = new z54();
        z54Var.f415754d = str == null ? "" : str;
        if (gVar != null) {
            z54Var.f415755e = gVar;
        }
        l lVar = new l();
        lVar.f66577d = 10541;
        lVar.f66576c = "/cgi-bin/mmlistenappsvr/listensync";
        lVar.f66574a = z54Var;
        lVar.f66575b = new a64();
        k(lVar.a());
    }
}
