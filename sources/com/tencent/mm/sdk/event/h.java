package com.tencent.mm.sdk.event;

import java.util.Comparator;

/* loaded from: classes9.dex */
public class h implements Comparator {
    public h(i iVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((IListener) ((z55.b) obj2).f442009e).getPriority() - ((IListener) ((z55.b) obj).f442009e).getPriority();
    }
}
