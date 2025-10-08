package com.tencent.mm.plugin.newtips.model;

import java.util.Comparator;

/* loaded from: classes9.dex */
public class m implements Comparator {
    public m(p pVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        k kVar = (k) obj;
        k kVar2 = (k) obj2;
        int i16 = kVar.field_priority;
        int i17 = kVar2.field_priority;
        return i16 != i17 ? i16 - i17 : Long.compare(kVar.field_beginShowTime, kVar2.field_beginShowTime);
    }
}
