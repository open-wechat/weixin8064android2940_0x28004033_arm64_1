package h23;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final String a(List list, int i16) {
        int i17 = 0;
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int i18 = i17 + 1;
            gw0.c cVar = (gw0.c) it.next();
            String str = (i17 == 0 ? "" : "|") + cVar.f256472b + '-' + cVar.f256471a;
            if (i16 > 0) {
                byte[] bytes = (sb6.toString() + str).getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                if (bytes.length > i16) {
                    break;
                }
            }
            sb6.append(str);
            i17 = i18;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.d(string);
        return string;
    }
}
