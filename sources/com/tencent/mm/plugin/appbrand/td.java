package com.tencent.mm.plugin.appbrand;

import java.util.Comparator;

/* loaded from: classes8.dex */
public class td implements Comparator {
    public td(yd ydVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        zd zdVar = (zd) obj;
        zd zdVar2 = (zd) obj2;
        if (zdVar == zdVar2) {
            return 0;
        }
        return zdVar.hashCode() - zdVar2.hashCode();
    }
}
