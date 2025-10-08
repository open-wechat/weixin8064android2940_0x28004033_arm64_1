package dh;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public abstract class f {
    public static void a(String tag, String splitTag, String text, int i16, int i17, Object obj) {
        if ((i17 & 8) != 0) {
            i16 = 15000;
        }
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(splitTag, "splitTag");
        kotlin.jvm.internal.o.g(text, "text");
        if (text.length() <= i16) {
            vi.j.c(tag, text, new Object[0]);
            return;
        }
        ArrayList arrayList = (ArrayList) wk5.p0.t0(text, i16);
        int size = arrayList.size();
        Iterator it = arrayList.iterator();
        int i18 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i19 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            vi.j.c(tag, "\nLOG_SPLIT of " + splitTag + '(' + i19 + '/' + size + ") <<BGN\n" + ((String) next) + "\nLOG_SPLIT of " + splitTag + '(' + i18 + '/' + size + ") END>>\n", new Object[0]);
            i18 = i19;
        }
    }
}
