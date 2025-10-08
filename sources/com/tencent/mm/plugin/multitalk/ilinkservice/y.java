package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.Comparator;

/* loaded from: classes13.dex */
public class y implements Comparator {
    public y(z zVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i16 = ((w) obj).f141039a;
        int i17 = ((w) obj2).f141039a;
        if (i16 > i17) {
            return 1;
        }
        return i16 < i17 ? -1 : 0;
    }
}
