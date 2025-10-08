package com.tencent.mm.ui.chatting.gallery;

import java.util.Comparator;

/* loaded from: classes3.dex */
public final class a0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return rh5.a.b(Integer.valueOf(((f0) obj).getPriority()), Integer.valueOf(((f0) obj2).getPriority()));
    }
}
