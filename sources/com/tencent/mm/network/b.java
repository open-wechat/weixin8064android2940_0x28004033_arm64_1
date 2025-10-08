package com.tencent.mm.network;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes8.dex */
public class b implements Comparator {
    public b(AccInfo accInfo) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
    }
}
