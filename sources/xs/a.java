package xs;

import g73.f;
import kotlin.jvm.internal.o;
import xn4.h;

/* loaded from: classes7.dex */
public final class a extends us.a {
    @Override // qs.e
    public boolean a(f simpleMsgInfo, h recordDataItem) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar = new qn4.c();
        cVar.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        bn4.b bVarM = cVar.m();
        String str = "";
        if (bVarM == null || (string = bVarM.getString(bVarM.f437858d + 2)) == null) {
            string = "";
        }
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 0, string);
        bn4.b bVarM2 = cVar.m();
        if (bVarM2 == null || (string2 = bVarM2.getString(bVarM2.f437858d + 3)) == null) {
            string2 = "";
        }
        recordDataItem.set(i16 + 1, string2);
        recordDataItem.set(i16 + 2, 7);
        bn4.b bVarM3 = cVar.m();
        if (bVarM3 == null || (string3 = bVarM3.getString(bVarM3.f17155e + 2)) == null) {
            string3 = "";
        }
        recordDataItem.Z0(string3);
        bn4.b bVarM4 = cVar.m();
        if (bVarM4 == null || (string4 = bVarM4.getString(bVarM4.f17155e + 3)) == null) {
            string4 = "";
        }
        recordDataItem.a1(string4);
        bn4.b bVarM5 = cVar.m();
        if (bVarM5 == null || (string5 = bVarM5.getString(bVarM5.f437858d + 9)) == null) {
            string5 = "";
        }
        recordDataItem.c1(string5);
        bn4.b bVarM6 = cVar.m();
        if (bVarM6 == null || (string6 = bVarM6.getString(bVarM6.f17155e + 45)) == null) {
            string6 = "";
        }
        recordDataItem.P0(string6);
        bn4.b bVarM7 = cVar.m();
        if (bVarM7 != null && (string7 = bVarM7.getString(bVarM7.f17155e + 46)) != null) {
            str = string7;
        }
        recordDataItem.Q0(str);
        return true;
    }
}
