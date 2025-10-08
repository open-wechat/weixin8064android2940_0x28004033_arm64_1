package com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi;

import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.vfs.r6;
import ox.a2;

/* loaded from: classes.dex */
public final class l implements a2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f76069a;

    public l(c0 c0Var) {
        this.f76069a = c0Var;
    }

    public String a(String rawPath) {
        r6 absoluteFile;
        kotlin.jvm.internal.o.g(rawPath, "rawPath");
        t1 fileSystem = this.f76069a.getFileSystem();
        if (fileSystem == null || (absoluteFile = fileSystem.getAbsoluteFile(rawPath)) == null) {
            return null;
        }
        return absoluteFile.o();
    }
}
