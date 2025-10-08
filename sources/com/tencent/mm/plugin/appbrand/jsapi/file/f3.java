package com.tencent.mm.plugin.appbrand.jsapi.file;

/* loaded from: classes8.dex */
public final class f3 implements com.tencent.mm.plugin.appbrand.appstorage.j1 {
    @Override // com.tencent.mm.plugin.appbrand.appstorage.j1
    public boolean accept(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.j1
    public String key() {
        return "normal_none_flatten";
    }
}
