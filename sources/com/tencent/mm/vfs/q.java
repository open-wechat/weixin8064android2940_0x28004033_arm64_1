package com.tencent.mm.vfs;

import java.util.Arrays;

/* loaded from: classes5.dex */
public final class q implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f199815a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f199816b;

    /* renamed from: c, reason: collision with root package name */
    public final p6 f199817c;

    public q(int i16, di5.l stgSetup, p6 vb6) {
        kotlin.jvm.internal.o.g(stgSetup, "stgSetup");
        kotlin.jvm.internal.o.g(vb6, "vb");
        this.f199815a = i16;
        this.f199816b = stgSetup;
        this.f199817c = vb6;
    }

    public final void b(String name, int[] flagList, di5.l setup) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(flagList, "flagList");
        kotlin.jvm.internal.o.g(setup, "setup");
        f6 f6Var = new f6(name);
        this.f199816b.invoke(f6Var);
        f6Var.f199623m = this.f199815a;
        f6Var.d(Arrays.copyOf(flagList, flagList.length));
        setup.invoke(f6Var);
        this.f199817c.b(name, f6Var.b());
    }
}
