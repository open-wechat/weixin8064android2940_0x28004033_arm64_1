package d3;

import android.os.LocaleList;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public final class c {
    public c(i iVar) {
    }

    public final d a() {
        LocaleList localeList = LocaleList.getDefault();
        o.f(localeList, "getDefault()");
        ArrayList arrayList = new ArrayList();
        int size = localeList.size();
        for (int i16 = 0; i16 < size; i16++) {
            Locale locale = localeList.get(i16);
            o.f(locale, "localeList[i]");
            arrayList.add(new a(locale));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i17 = 0; i17 < size2; i17++) {
            arrayList2.add(new b((e) arrayList.get(i17)));
        }
        return new d(arrayList2);
    }
}
