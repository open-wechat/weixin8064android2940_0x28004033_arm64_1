package va4;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import kotlin.jvm.internal.o;
import yq4.d1;
import yq4.i0;
import yq4.j0;

/* loaded from: classes4.dex */
public final class a extends i {
    public a(d1 ringBackInfo) {
        o.g(ringBackInfo, "ringBackInfo");
        i0 i0Var = new i0();
        i0Var.f438762e = 1;
        i0Var.f438761d = ringBackInfo;
        l lVar = new l();
        lVar.f66574a = i0Var;
        lVar.f66575b = new j0();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66576c = "/cgi-bin/micromsg-bin/processringback";
        lVar.f66577d = 6918;
        k(lVar.a());
    }
}
