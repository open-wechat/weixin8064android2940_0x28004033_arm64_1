package com.tencent.mm.plugin.performance.watchdogs;

import com.tencent.mm.sdk.platformtools.a3;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public abstract class t0 {
    public static final String a() {
        Collection collectionI0;
        String str = com.tencent.mm.app.z.f51272c;
        if (a3.q()) {
            return "_MM_";
        }
        kotlin.jvm.internal.o.d(str);
        List listE = new wk5.t(":").e(str, 0);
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
        if (strArr.length < 2) {
            return "_others_";
        }
        return "_" + strArr[1] + '_';
    }
}
