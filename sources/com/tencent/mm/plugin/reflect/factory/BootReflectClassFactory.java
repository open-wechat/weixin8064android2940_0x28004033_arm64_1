package com.tencent.mm.plugin.reflect.factory;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import lk3.a;
import mk3.b;
import mk3.c;
import mk3.d;
import mk3.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/reflect/factory/BootReflectClassFactory;", "Llk3/a;", "<init>", "()V", "boot_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class BootReflectClassFactory extends a {
    @Override // lk3.a
    public Set b() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(b.class);
        linkedHashSet.add(e.class);
        linkedHashSet.add(d.class);
        linkedHashSet.add(mk3.a.class);
        linkedHashSet.add(c.class);
        return linkedHashSet;
    }
}
