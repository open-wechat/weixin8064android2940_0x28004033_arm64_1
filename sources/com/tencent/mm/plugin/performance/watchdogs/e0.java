package com.tencent.mm.plugin.performance.watchdogs;

import java.util.Comparator;
import java.util.Map;

/* loaded from: classes11.dex */
public class e0 implements Comparator {
    public e0(b0 b0Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((Long) ((Map.Entry) obj2).getValue()).longValue(), ((Long) ((Map.Entry) obj).getValue()).longValue());
    }
}
