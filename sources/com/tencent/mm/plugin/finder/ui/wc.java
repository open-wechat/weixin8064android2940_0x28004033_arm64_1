package com.tencent.mm.plugin.finder.ui;

import java.util.Comparator;

/* loaded from: classes13.dex */
public final class wc implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final wc f122217d = new wc();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        gf0.p o16 = (gf0.p) obj;
        gf0.p o26 = (gf0.p) obj2;
        kotlin.jvm.internal.o.g(o16, "o1");
        kotlin.jvm.internal.o.g(o26, "o2");
        int iCompare = Float.compare(o16.f237920m.y, o26.f237920m.y);
        return iCompare == 0 ? Float.compare(o16.f237920m.x, o26.f237920m.x) : iCompare;
    }
}
