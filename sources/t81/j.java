package t81;

import java.util.Collection;
import java.util.Formatter;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class j {
    public j(kotlin.jvm.internal.i iVar) {
    }

    public final String a(int i16) {
        StringBuilder sb6 = new StringBuilder();
        int i17 = i16 / 1000;
        int i18 = (i17 / 60) % 60;
        sb6.setLength(0);
        String string = new Formatter(sb6, Locale.getDefault()).format("%02d:%02d:%02d", Integer.valueOf(i17 / 3600), Integer.valueOf(i18), Integer.valueOf(i17 % 60)).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final long b(String str) {
        Collection collectionI0;
        String strValueOf = String.valueOf(str);
        if (wk5.n0.M(strValueOf, ".", 0, false, 6, null) != -1) {
            strValueOf = strValueOf.substring(0, wk5.n0.M(strValueOf, ".", 0, false, 6, null));
            kotlin.jvm.internal.o.f(strValueOf, "substring(...)");
        }
        List listE = new wk5.t(":").e(strValueOf, 0);
        if (listE.isEmpty()) {
            collectionI0 = ph5.p0.f327427d;
        } else {
            ListIterator listIterator = listE.listIterator(listE.size());
            while (listIterator.hasPrevious()) {
                if (!(((String) listIterator.previous()).length() == 0)) {
                    collectionI0 = ph5.n0.I0(listE, listIterator.nextIndex() + 1);
                    break;
                }
            }
            collectionI0 = ph5.p0.f327427d;
        }
        String[] strArr = (String[]) collectionI0.toArray(new String[0]);
        if (strArr.length == 3) {
            return ((Long.parseLong(strArr[0]) * 3600) + (Long.parseLong(strArr[1]) * 60) + Long.parseLong(strArr[2])) * 1000;
        }
        throw new IllegalArgumentException("Can't parse time string: ".concat(strValueOf).toString());
    }
}
