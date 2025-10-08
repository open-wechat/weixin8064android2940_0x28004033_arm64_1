package com.tencent.mm.feature.performance.scheduler;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f63755a = new LinkedHashMap();

    public final void a(String jobTag, di5.l configure) {
        kotlin.jvm.internal.o.g(jobTag, "jobTag");
        kotlin.jvm.internal.o.g(configure, "configure");
        if (this.f63755a.containsKey(jobTag)) {
            throw new IllegalArgumentException("config conflict with [" + jobTag + ']');
        }
        Map map = this.f63755a;
        i0 i0Var = new i0(jobTag);
        configure.invoke(i0Var);
        z zVar = i0Var.f63748b;
        kotlin.jvm.internal.o.d(zVar);
        if (!(zVar.f63783c != null)) {
            zVar.a(24L);
        }
        map.put(jobTag, i0Var);
    }
}
