package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.base.util.Size;
import java.util.Comparator;

/* loaded from: classes13.dex */
final /* synthetic */ class c implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    private static final c f28605a = new c();

    private c() {
    }

    public static Comparator a() {
        return f28605a;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((Size) obj2).getArea() - ((Size) obj).getArea();
    }
}
