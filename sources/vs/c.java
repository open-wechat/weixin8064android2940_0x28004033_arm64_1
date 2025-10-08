package vs;

import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        String string;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar = new qn4.c();
        cVar.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13), true);
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 2, 1);
        bn4.b bVarM = cVar.m();
        if (bVarM == null || (string = bVarM.getString(bVarM.f437858d + 2)) == null) {
            string = "";
        }
        recordDataItem.set(i16 + 1, string);
        return true;
    }
}
