package com.tencent.liteav.videoproducer.capture;

import java.util.Comparator;

/* loaded from: classes13.dex */
final /* synthetic */ class d implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    private static final d f28606a = new d();

    private d() {
    }

    public static Comparator a() {
        return f28606a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        com.tencent.liteav.videoproducer.a.a aVar = (com.tencent.liteav.videoproducer.a.a) obj;
        com.tencent.liteav.videoproducer.a.a aVar2 = (com.tencent.liteav.videoproducer.a.a) obj2;
        int i16 = aVar.f28520a;
        int i17 = aVar2.f28520a;
        if (i16 < i17) {
            return -1;
        }
        if (i16 == i17) {
            return aVar.f28521b - aVar2.f28521b;
        }
        return 1;
    }
}
