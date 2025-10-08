package com.tencent.mm.feature.performance.scheduler;

import com.tencent.mm.plugin.clean.model.SubCoreClean$BgCalcTask;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final j f63754d = new j();

    public j() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i0 job = (i0) obj;
        kotlin.jvm.internal.o.g(job, "$this$job");
        job.b(i.f63746d);
        job.f63750d = SubCoreClean$BgCalcTask.class;
        job.f63751e = TimeUnit.MINUTES.toMillis(20L);
        return oh5.f0.f319900a;
    }
}
