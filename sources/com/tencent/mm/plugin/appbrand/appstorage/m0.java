package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;

/* loaded from: classes6.dex */
public final class m0 implements t6 {

    /* renamed from: a, reason: collision with root package name */
    public static final m0 f71863a = new m0();

    @Override // com.tencent.mm.vfs.t6
    public final boolean accept(r6 pathname) {
        kotlin.jvm.internal.o.g(pathname, "pathname");
        String name = pathname.getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        if (wk5.i0.l(name, ".data", false)) {
            return false;
        }
        String name2 = pathname.getName();
        kotlin.jvm.internal.o.f(name2, "getName(...)");
        if (wk5.i0.w(name2, "store_", false)) {
            return false;
        }
        String name3 = pathname.getName();
        kotlin.jvm.internal.o.f(name3, "getName(...)");
        return !wk5.i0.l(name3, ".nomedia", false);
    }
}
