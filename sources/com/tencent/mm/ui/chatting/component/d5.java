package com.tencent.mm.ui.chatting.component;

import java.util.Comparator;

/* loaded from: classes6.dex */
public class d5 implements Comparator {
    public d5(e5 e5Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((com.tencent.mm.storage.i8) obj).getCreateTime(), ((com.tencent.mm.storage.i8) obj2).getCreateTime());
    }
}
