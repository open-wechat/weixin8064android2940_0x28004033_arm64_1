package ws;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String strK;
        dn4.c cVar;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar2 = new qn4.c();
        cVar2.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        StringBuilder sb6 = new StringBuilder();
        sb6.append(a3.j(R.string.f46561za));
        bn4.b bVarM = cVar2.m();
        if (bVarM == null || (cVar = (dn4.c) bVarM.getCustom(bVarM.f17155e + 53)) == null || (strK = cVar.k()) == null) {
            strK = "";
        }
        sb6.append(strK);
        String string = sb6.toString();
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 1, string);
        recordDataItem.set(i16 + 2, 40);
        bn4.b bVarM2 = cVar2.m();
        recordDataItem.A0(bVarM2 != null ? (xn4.a) bVarM2.getCustom(bVarM2.f17155e + 65) : null);
        return true;
    }
}
