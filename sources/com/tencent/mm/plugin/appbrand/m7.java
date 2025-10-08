package com.tencent.mm.plugin.appbrand;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class m7 extends de5.n {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f80798d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k6 f80799e;

    public m7(k6 k6Var, String str) {
        this.f80799e = k6Var;
        this.f80798d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String wxaLaunchInstanceId = this.f80798d;
        if (wxaLaunchInstanceId == null || wxaLaunchInstanceId.length() == 0) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = com.tencent.mm.plugin.appbrand.launching.c.f79648a;
        kotlin.jvm.internal.o.g(wxaLaunchInstanceId, "wxaLaunchInstanceId");
    }
}
