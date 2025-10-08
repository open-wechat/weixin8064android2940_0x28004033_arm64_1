package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;
import wk5.i0;

/* loaded from: classes8.dex */
public final class y implements t6 {

    /* renamed from: a, reason: collision with root package name */
    public static final y f139271a = new y();

    @Override // com.tencent.mm.vfs.t6
    public final boolean accept(r6 pathname) {
        kotlin.jvm.internal.o.g(pathname, "pathname");
        d0 d0Var = e0.f139232a;
        if (!pathname.m() || pathname.w() || x8.K0(pathname.getName())) {
            return false;
        }
        String name = pathname.getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        return i0.w(name, "store_", false);
    }
}
