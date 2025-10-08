package us;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class b extends a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String string;
        String string2;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar = new qn4.c();
        cVar.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        bn4.b bVarM = cVar.m();
        int integer = bVarM != null ? bVarM.getInteger(bVarM.f437858d + 6) : 0;
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 2, Integer.valueOf(integer + 10000));
        bn4.b bVarM2 = cVar.m();
        String str = "";
        if (bVarM2 == null || (string = bVarM2.getString(bVarM2.f437858d + 2)) == null) {
            string = "";
        }
        recordDataItem.set(i16 + 0, string);
        bn4.b bVarM3 = cVar.m();
        if (bVarM3 != null && (string2 = bVarM3.getString(bVarM3.f437858d + 3)) != null) {
            str = string2;
        }
        recordDataItem.set(i16 + 1, str);
        recordDataItem.W0(cVar.toXml());
        return true;
    }
}
