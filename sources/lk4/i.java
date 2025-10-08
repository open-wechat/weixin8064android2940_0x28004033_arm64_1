package lk4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import tw4.g4;
import wq4.y94;

/* loaded from: classes6.dex */
public abstract class i {
    public static g4 a(Context context, List list) {
        if (x8.L0(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            y94 y94Var = (y94) it.next();
            if (y94Var != null) {
                if (h.f298586f.containsValue(Integer.valueOf(y94Var.f415014g))) {
                    arrayList.add(y94Var);
                }
            }
        }
        if (x8.L0(arrayList)) {
            return null;
        }
        Collections.sort(arrayList, new g());
        int i16 = ((y94) arrayList.get(arrayList.size() - 1)).f415016i;
        ArrayList arrayList2 = new ArrayList();
        for (int i17 = 0; i17 < i16; i17++) {
            arrayList2.add(null);
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            y94 y94Var2 = (y94) it5.next();
            int i18 = y94Var2.f415016i;
            if (i18 > 0 && i18 <= arrayList2.size()) {
                arrayList2.set(y94Var2.f415016i - 1, y94Var2);
            }
        }
        g4 g4Var = new g4(context);
        Iterator it6 = arrayList2.iterator();
        while (it6.hasNext()) {
            y94 y94Var3 = (y94) it6.next();
            if (y94Var3 == null) {
                g4Var.f(-1, "");
            } else {
                g4Var.f(y94Var3.f415011d, y94Var3.f415012e + "__" + y94Var3.f415013f);
            }
        }
        return g4Var;
    }
}
