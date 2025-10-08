package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes8.dex */
public final class g3 implements com.tencent.mm.plugin.appbrand.appstorage.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.appstorage.m1 f76290a;

    public g3(com.tencent.mm.plugin.appbrand.appstorage.m1 m1Var) {
        this.f76290a = m1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.j1
    public boolean accept(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        com.tencent.mm.plugin.appbrand.appstorage.m1 m1Var = this.f76290a;
        m1Var.getClass();
        return m1Var.f71867g.h(new r6(z7.a(path)), false);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.j1
    public String key() {
        return "saved_temp";
    }
}
