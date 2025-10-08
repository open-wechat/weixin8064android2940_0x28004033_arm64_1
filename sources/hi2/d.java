package hi2;

import java.util.Iterator;
import java.util.List;
import sf2.j5;

/* loaded from: classes2.dex */
public class d {
    public void a(List dataList, List increment) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        kotlin.jvm.internal.o.g(increment, "increment");
        if (increment.isEmpty()) {
            return;
        }
        Iterator it = increment.iterator();
        while (it.hasNext()) {
            j5 incrementItem = (j5) it.next();
            Iterator it5 = dataList.iterator();
            int i16 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i16 = -1;
                    break;
                } else {
                    if (((j5) it5.next()).d(incrementItem) == 0) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            if (i16 != -1) {
                kotlin.jvm.internal.o.g(incrementItem, "incrementItem");
                dataList.set(i16, incrementItem);
            } else {
                dataList.add(incrementItem);
            }
        }
    }
}
