package com.tencent.mm.ui.chatting.component;

import java.util.Comparator;

/* loaded from: classes7.dex */
public class y9 implements Comparator {
    public y9(u9 u9Var) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((rm.c) obj2).field_updatetime, ((rm.c) obj).field_updatetime);
    }
}
