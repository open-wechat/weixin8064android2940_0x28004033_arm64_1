package com.tencent.mm.xcompat.viewpager2.widget;

import java.util.Comparator;

/* loaded from: classes12.dex */
public class a implements Comparator {
    public a(b bVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((int[]) obj)[0] - ((int[]) obj2)[0];
    }
}
