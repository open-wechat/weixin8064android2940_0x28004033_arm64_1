package com.tencent.mm.plugin.fts;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.PriorityQueue;

/* loaded from: classes15.dex */
public final class b0 implements c0 {

    /* renamed from: d, reason: collision with root package name */
    public fs2.c f129177d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f129178e = oh5.h.a(a0.f129175d);

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f129179f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f129180g;

    public static final PriorityQueue f(b0 b0Var) {
        return (PriorityQueue) ((oh5.n) b0Var.f129178e).getValue();
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public boolean a() {
        return this.f129179f;
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public void b() {
        m2.j("MicroMsg.FTS.FTSThreadPoolQueue", "***** FTSTaskDaemon clear all task.", null);
        ah0.v.N(g(), new v(this));
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public void d(fs2.c baseSearchTask) {
        kotlin.jvm.internal.o.g(baseSearchTask, "baseSearchTask");
        baseSearchTask.n();
        if (this.f129177d == baseSearchTask) {
            baseSearchTask.f233039f = true;
        }
        ah0.v.N(g(), new u(this, baseSearchTask));
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public void e(fs2.c baseSearchTask) {
        kotlin.jvm.internal.o.g(baseSearchTask, "baseSearchTask");
        oh5.f0 f0Var = null;
        if (this.f129180g) {
            m2.e("MicroMsg.FTS.FTSThreadPoolQueue", "***** postTask was ignored since mQuitRequested flag was set.", null);
            ((d0) ((es2.z) n0.c(es2.z.class))).lb("PostTaskWhenQuit");
            return;
        }
        fs2.c cVar = this.f129177d;
        if (cVar != null) {
            int priority = cVar.getPriority();
            int priority2 = baseSearchTask.getPriority();
            ah0.v.N(g(), new w(baseSearchTask, priority2, cVar, priority, this));
            if (priority >= priority2) {
                cVar.f233039f = true;
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            ah0.v.N(g(), new x(baseSearchTask, this));
        }
    }

    public final String g() {
        return "FTSThreadPoolQueue-" + hashCode();
    }

    public final void h() {
        if (this.f129179f) {
            ah0.v.N(g(), new z(this));
        } else {
            m2.j("MicroMsg.FTS.FTSThreadPoolQueue", "not start fts queue", null);
        }
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public synchronized void quit() {
        m2.j("MicroMsg.FTS.FTSThreadPoolQueue", "***** FTSTaskDaemon thread was quitting.", null);
        ah0.v.N(g(), new y(this));
        fs2.c cVar = this.f129177d;
        if (cVar != null) {
            cVar.f233039f = true;
        }
        this.f129177d = null;
        this.f129180g = true;
        this.f129179f = false;
    }

    @Override // com.tencent.mm.plugin.fts.c0
    public void start() {
        this.f129179f = true;
        this.f129180g = false;
        h();
    }
}
