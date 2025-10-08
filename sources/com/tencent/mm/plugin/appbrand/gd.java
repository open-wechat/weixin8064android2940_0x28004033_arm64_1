package com.tencent.mm.plugin.appbrand;

import java.util.Comparator;

/* loaded from: classes6.dex */
public class gd implements Comparator {
    public gd(hd hdVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        ic icVar = (ic) obj;
        ic icVar2 = (ic) obj2;
        if (icVar == icVar2) {
            return 0;
        }
        return icVar.hashCode() - icVar2.hashCode();
    }
}
