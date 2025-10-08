package com.tencent.mm.feature.performance.scheduler;

import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class h extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final h f63744d = new h();

    public h() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i0 job = (i0) obj;
        kotlin.jvm.internal.o.g(job, "$this$job");
        job.b(g.f63741d);
        job.f63750d = f70.a.class;
        job.f63751e = TimeUnit.MINUTES.toMillis(20L);
        return oh5.f0.f319900a;
    }
}
