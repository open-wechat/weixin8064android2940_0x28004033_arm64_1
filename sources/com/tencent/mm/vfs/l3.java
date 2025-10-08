package com.tencent.mm.vfs;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final l3 f199751d = new l3();

    public l3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WeakReference it = (WeakReference) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.get() == null);
    }
}
