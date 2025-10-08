package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import java.util.Comparator;

/* loaded from: classes8.dex */
public final class j0 implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f79421d = new j0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        vb1.y yVar = (vb1.y) obj;
        vb1.y yVar2 = (vb1.y) obj2;
        if (kotlin.jvm.internal.o.b(yVar, yVar2)) {
            return 0;
        }
        return yVar.hashCode() - yVar2.hashCode();
    }
}
