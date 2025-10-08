package com.tencent.mm.plugin.appbrand.utils;

import java.util.Comparator;

/* loaded from: classes6.dex */
public final class m4 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final m4 f85262d = new m4();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return ((di5.l) obj).hashCode() - ((di5.l) obj2).hashCode();
    }
}
