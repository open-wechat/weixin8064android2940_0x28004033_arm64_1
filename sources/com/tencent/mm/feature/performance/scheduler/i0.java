package com.tencent.mm.feature.performance.scheduler;

import bv4.n0;
import com.tencent.mm.feature.performance.r4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import gl0.p1;
import java.util.ArrayList;
import ti1.q0;

/* loaded from: classes6.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f63747a;

    /* renamed from: b, reason: collision with root package name */
    public z f63748b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f63749c;

    /* renamed from: d, reason: collision with root package name */
    public Class f63750d;

    /* renamed from: e, reason: collision with root package name */
    public long f63751e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f63752f;

    /* renamed from: g, reason: collision with root package name */
    public volatile de5.c f63753g;

    public i0(String jobTag) {
        kotlin.jvm.internal.o.g(jobTag, "jobTag");
        this.f63747a = jobTag;
        this.f63749c = true;
        new ArrayList();
    }

    public static final boolean a(i0 i0Var) {
        if (i0Var.f63752f) {
            m2.j("MicroMsg.BgScheduler", "skip, already scheduling", null);
            return false;
        }
        i0Var.f63752f = true;
        m2.j("MicroMsg.BgScheduler", "schedule task run " + i0Var.f63747a, null);
        q0 q0Var = (q0) ((co4.q) n0.c(co4.q.class));
        if (!q0Var.sa(z9.f182649a)) {
            q0Var.Ia("schedule_bg_task");
        } else if (a3.f181967h) {
            ((r4) ((lf3.h) n0.c(lf3.h.class))).getClass();
            p1.f254161d.a().k(false);
        }
        Class cls = i0Var.f63750d;
        boolean zA = cls != null ? f0.f63739a.a(cls, false) : true;
        if (zA) {
            m2.j("MicroMsg.BgScheduler", "schedule task finish " + i0Var.f63747a, null);
        }
        i0Var.f63752f = false;
        return zA;
    }

    public final void b(di5.l collect) {
        kotlin.jvm.internal.o.g(collect, "collect");
        z zVar = new z(this.f63747a);
        collect.invoke(zVar);
        this.f63748b = zVar;
    }
}
