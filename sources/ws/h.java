package ws;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;
import nx.l;
import ox.o1;

/* loaded from: classes7.dex */
public final class h extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String strK;
        dn4.c cVar;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar2 = new qn4.c();
        cVar2.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        ((l) ((o1) n0.c(o1.class))).getClass();
        bn4.b bVarM = cVar2.m();
        if (bVarM == null || (cVar = (dn4.c) bVarM.getCustom(bVarM.f17155e + 53)) == null || (strK = cVar.k()) == null) {
            strK = "";
        }
        String string = a3.f181960a.getString(R.string.o0v, strK);
        o.f(string, "getString(...)");
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 1, string);
        recordDataItem.set(i16 + 2, 1);
        return true;
    }
}
