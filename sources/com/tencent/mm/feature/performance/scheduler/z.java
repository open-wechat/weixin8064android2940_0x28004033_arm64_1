package com.tencent.mm.feature.performance.scheduler;

import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final String f63781a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f63782b;

    /* renamed from: c, reason: collision with root package name */
    public volatile u f63783c;

    public z(String jobTag) {
        kotlin.jvm.internal.o.g(jobTag, "jobTag");
        this.f63781a = jobTag;
        this.f63782b = new LinkedList();
    }

    public final void a(long j16) {
        if (!(j16 >= 24)) {
            throw new IllegalArgumentException("schedule interval should be greater than 24 hours".toString());
        }
        this.f63783c = new u(j16, this.f63781a);
    }
}
