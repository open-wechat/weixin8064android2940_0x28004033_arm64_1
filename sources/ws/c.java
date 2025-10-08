package ws;

import kotlin.jvm.internal.o;
import xn4.l;

/* loaded from: classes7.dex */
public final class c extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String title;
        l lVar;
        String strK;
        l lVar2;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar = new qn4.c();
        cVar.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        bn4.b bVarM = cVar.m();
        String str = "";
        if (bVarM == null || (lVar2 = (l) bVarM.getCustom(bVarM.f17155e + 58)) == null || (title = lVar2.getTitle()) == null) {
            title = "";
        }
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 0, title);
        bn4.b bVarM2 = cVar.m();
        if (bVarM2 != null && (lVar = (l) bVarM2.getCustom(bVarM2.f17155e + 58)) != null && (strK = lVar.k()) != null) {
            str = strK;
        }
        recordDataItem.set(i16 + 1, str);
        recordDataItem.set(i16 + 2, 28);
        bn4.b bVarM3 = cVar.m();
        recordDataItem.w0(bVarM3 != null ? (l) bVarM3.getCustom(bVarM3.f17155e + 58) : null);
        return true;
    }
}
