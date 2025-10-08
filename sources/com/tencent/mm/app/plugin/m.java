package com.tencent.mm.app.plugin;

import java.util.Comparator;
import xp4.l3;

/* loaded from: classes9.dex */
public class m implements Comparator {
    public m(n nVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i16 = ((l3) obj).f426036a;
        int i17 = ((l3) obj2).f426036a;
        if (i16 < i17) {
            return -1;
        }
        return i16 > i17 ? 1 : 0;
    }
}
