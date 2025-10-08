package com.tencent.mm.plugin.appbrand.appcache;

/* loaded from: classes8.dex */
public final class ta {

    /* renamed from: a */
    public final String f71571a;

    public ta(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        name = ModulePkgInfo.MAIN_MODULE_NAME.equals(name) ? name : com.tencent.mm.plugin.appbrand.appstorage.k1.b(name, false);
        kotlin.jvm.internal.o.d(name);
        this.f71571a = name;
    }

    public boolean equals(Object obj) {
        ta taVar = obj instanceof ta ? (ta) obj : null;
        return kotlin.jvm.internal.o.b(taVar != null ? taVar.f71571a : null, this.f71571a);
    }

    public int hashCode() {
        return this.f71571a.hashCode();
    }
}
