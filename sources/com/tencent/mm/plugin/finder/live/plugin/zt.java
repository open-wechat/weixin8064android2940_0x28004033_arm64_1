package com.tencent.mm.plugin.finder.live.plugin;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class zt implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((ns) ((Map.Entry) obj).getKey()).f107642d), Integer.valueOf(((ns) ((Map.Entry) obj2).getKey()).f107642d));
    }
}
