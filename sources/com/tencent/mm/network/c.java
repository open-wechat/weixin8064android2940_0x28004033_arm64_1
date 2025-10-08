package com.tencent.mm.network;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes8.dex */
public class c implements Comparator {
    public c(AccInfo accInfo) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((Integer) ((Map.Entry) obj).getKey()).intValue() > ((Integer) ((Map.Entry) obj2).getKey()).intValue() ? 1 : -1;
    }
}
