package com.tencent.mm.plugin.aa.ui;

import java.util.Comparator;

/* loaded from: classes7.dex */
public class j5 implements Comparator {
    public j5(n5 n5Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        hx2.b bVar = (hx2.b) ((hx2.a) obj).N.get(1);
        hx2.b bVar2 = (hx2.b) ((hx2.a) obj2).N.get(1);
        if (bVar == null || bVar2 == null) {
            return 0;
        }
        return Long.compare(bVar2.f265587d, bVar.f265587d);
    }
}
