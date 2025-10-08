package com.tencent.mm.plugin.vlog.model;

import java.util.Comparator;

/* loaded from: classes6.dex */
public final class c implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public static final c f165500d = new c();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        a aVar = (a) obj;
        a aVar2 = (a) obj2;
        kotlin.jvm.internal.o.e(aVar, "null cannot be cast to non-null type com.tencent.mm.plugin.vlog.model.ABAResult");
        kotlin.jvm.internal.o.e(aVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.vlog.model.ABAResult");
        int i16 = aVar.f165469d;
        int i17 = aVar2.f165469d;
        if (i17 < i16) {
            return -1;
        }
        return i16 < i17 ? 1 : 0;
    }
}
