package com.tencent.mm.vfs;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public final class p6 implements e0 {

    /* renamed from: a */
    public final Map f199812a = new LinkedHashMap();

    public final void b(String name, c6 storage) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(storage, "storage");
        if (this.f199812a.put(name, storage) != null) {
            throw new AssertionError("Duplicated filesystem: ".concat(name));
        }
    }

    public final void c(int i16, di5.l setup) {
        kotlin.jvm.internal.o.g(setup, "setup");
        setup.invoke(new q(i16, o6.f199802d, this));
    }

    public final void d(int i16, di5.l storageSetup, di5.l setup) {
        kotlin.jvm.internal.o.g(storageSetup, "storageSetup");
        kotlin.jvm.internal.o.g(setup, "setup");
        setup.invoke(new q(i16, storageSetup, this));
    }

    public final void e(String name, int[] flagList, di5.l setup) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(flagList, "flagList");
        kotlin.jvm.internal.o.g(setup, "setup");
        f6 f6Var = new f6(name);
        f6Var.d(Arrays.copyOf(flagList, flagList.length));
        setup.invoke(f6Var);
        b(name, f6Var.b());
    }
}
