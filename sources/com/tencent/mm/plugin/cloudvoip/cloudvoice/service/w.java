package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import java.util.Comparator;

/* loaded from: classes13.dex */
public class w implements Comparator {
    public w(x xVar) {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i16 = ((no1.c) obj).f312986a;
        int i17 = ((no1.c) obj2).f312986a;
        if (i16 > i17) {
            return 1;
        }
        return i16 < i17 ? -1 : 0;
    }
}
