package k74;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import kotlin.jvm.internal.o;
import wq4.pg4;
import wq4.qg4;
import wq4.rg4;

/* loaded from: classes8.dex */
public final class a extends i {
    public a(String appId, String mid) {
        o.g(appId, "appId");
        o.g(mid, "mid");
        pg4 pg4Var = new pg4();
        qg4 qg4Var = new qg4();
        qg4Var.f408254d = appId;
        qg4Var.f408255e = mid;
        pg4Var.f407357d = qg4Var;
        l lVar = new l();
        lVar.f66577d = 6448;
        lVar.f66576c = "/cgi-bin/micromsg-bin/musiclivegetjoinmembershipinfo";
        lVar.f66574a = pg4Var;
        lVar.f66575b = new rg4();
        k(lVar.a());
    }
}
