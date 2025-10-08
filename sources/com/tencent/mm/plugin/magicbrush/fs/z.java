package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;
import wk5.i0;

/* loaded from: classes6.dex */
public final class z implements t6 {

    /* renamed from: a, reason: collision with root package name */
    public static final z f139272a = new z();

    @Override // com.tencent.mm.vfs.t6
    public final boolean accept(r6 pathname) {
        kotlin.jvm.internal.o.g(pathname, "pathname");
        String name = pathname.getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        if (i0.l(name, ".data", false)) {
            return false;
        }
        String name2 = pathname.getName();
        kotlin.jvm.internal.o.f(name2, "getName(...)");
        if (i0.w(name2, "store_", false)) {
            return false;
        }
        String name3 = pathname.getName();
        kotlin.jvm.internal.o.f(name3, "getName(...)");
        return !i0.l(name3, ".nomedia", false);
    }
}
