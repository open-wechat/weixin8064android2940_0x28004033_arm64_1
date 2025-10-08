package com.tencent.mm.sdk.event;

import java.util.Comparator;

/* loaded from: classes9.dex */
public class e implements Comparator {
    public e(d dVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((n) obj2).getPriority() - ((n) obj).getPriority();
    }
}
