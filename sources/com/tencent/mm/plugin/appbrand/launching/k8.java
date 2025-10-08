package com.tencent.mm.plugin.appbrand.launching;

import java.util.List;

/* loaded from: classes8.dex */
public final class k8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n8 f79852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f79853e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(n8 n8Var, List list) {
        super(1);
        this.f79852d = n8Var;
        this.f79853e = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        kotlin.jvm.internal.o.g((List) obj, "<anonymous parameter 0>");
        StringBuilder sb6 = new StringBuilder("emitParallelPkgDownloadTasks appId:");
        n8 n8Var = this.f79852d;
        sb6.append(n8Var.f79934d);
        sb6.append(", versionType:");
        sb6.append(n8Var.f79935e);
        sb6.append(", moduleNames:");
        sb6.append(this.f79853e);
        sb6.append(", succeed");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchCheckPkgHandlerSeparatedPluginsCompatible", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
