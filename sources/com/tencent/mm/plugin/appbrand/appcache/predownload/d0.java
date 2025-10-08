package com.tencent.mm.plugin.appbrand.appcache.predownload;

import com.tencent.mm.plugin.appbrand.service.l5;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final d0 f71356a = new d0();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f71357b = new ConcurrentHashMap();

    public final void a(String str, l5 result) {
        kotlin.jvm.internal.o.g(result, "result");
        if (str == null || str.length() == 0) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = f71357b;
        c0 c0Var = (c0) concurrentHashMap.get(str);
        if (c0Var != null) {
            c0Var.f71352b.a(result);
            concurrentHashMap.remove(c0Var.f71351a, c0Var);
        }
    }

    public final void b(q11.c cmd) {
        kotlin.jvm.internal.o.g(cmd, "cmd");
        String str = cmd.field_localRequestKey;
        if (str == null || str.length() == 0) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = f71357b;
        c0 c0Var = (c0) concurrentHashMap.get(cmd.field_localRequestKey);
        if (c0Var != null) {
            c0Var.f71352b.a(l5.Fail_PkgDownloadFail);
            concurrentHashMap.remove(c0Var.f71351a, c0Var);
        }
    }

    public final void c(q11.c cmd) {
        c0 c0Var;
        kotlin.jvm.internal.o.g(cmd, "cmd");
        String str = cmd.field_localRequestKey;
        if ((str == null || str.length() == 0) || (c0Var = (c0) f71357b.get(cmd.field_localRequestKey)) == null) {
            return;
        }
        je.c cVar = c0Var.f71353c;
        if (cVar != null) {
            cVar.a();
        } else {
            kotlin.jvm.internal.o.o("latch");
            throw null;
        }
    }
}
