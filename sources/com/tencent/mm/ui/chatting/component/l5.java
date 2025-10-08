package com.tencent.mm.ui.chatting.component;

import java.util.Comparator;
import wq4.i95;

/* loaded from: classes.dex */
public final class l5 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Long.valueOf(-((i95) obj).getLong(4)), Long.valueOf(-((i95) obj2).getLong(4)));
    }
}
