package ku1;

import com.tencent.mm.pluginsdk.model.d3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.j4;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import nt0.w1;

/* loaded from: classes10.dex */
public final class g implements s70.e {

    /* renamed from: d */
    public final /* synthetic */ i f294075d;

    public g(i iVar) {
        this.f294075d = iVar;
    }

    @Override // s70.e
    public void e3(ArrayList arrayList) {
        com.tencent.mm.plugin.emoji.model.q qVar = this.f294075d.f294084e;
        if (w1.z() && arrayList != null && arrayList.size() > 0 && qVar != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                d3 d3Var = (d3) it.next();
                if (d3Var != null) {
                    m2.j("MicroMsg.EmojiStoreV3GoogleMarketTool", "endSeachV3GoogleMarket: %s", d3Var);
                    j4 j4VarB = qVar.b(d3Var.f178990b);
                    int i16 = d3Var.f178994f;
                    if (i16 == 10232) {
                        j4VarB.f183527e = d3Var.f178991c;
                        new BigDecimal(d3Var.f178993e).divide(new BigDecimal(1000000)).toString();
                        j4VarB.f183525c = 12;
                        int i17 = j4VarB.f183524b;
                        if (!(i17 == 7)) {
                            if (!(i17 == 6)) {
                                j4VarB.a(4);
                            }
                        }
                    } else {
                        j4VarB.f183525c = 10;
                        j4VarB.f183526d = i16;
                        int i18 = j4VarB.f183524b;
                        if (!(i18 == 7)) {
                            if (!(i18 == 6)) {
                                if (!(i18 == 3)) {
                                    j4VarB.a(10);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
