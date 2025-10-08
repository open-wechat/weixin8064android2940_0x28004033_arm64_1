package ws;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String title;
        xn4.k kVar;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar = new qn4.c();
        cVar.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 2, 42);
        bn4.b bVarM = cVar.m();
        if (bVarM == null || (kVar = (xn4.k) bVarM.getCustom(bVarM.f17155e + 69)) == null || (title = kVar.getTitle()) == null) {
            title = "";
        }
        recordDataItem.set(i16 + 0, title);
        bn4.b bVarM2 = cVar.m();
        recordDataItem.v0(bVarM2 != null ? (xn4.k) bVarM2.getCustom(bVarM2.f17155e + 69) : null);
        return true;
    }
}
