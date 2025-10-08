package rg;

import java.util.List;

/* loaded from: classes10.dex */
public final class p2 {

    /* renamed from: a, reason: collision with root package name */
    public static final p2 f345366a = new p2();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f345367b;

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f345368c;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f345367b = oh5.h.b(iVar, n2.f345353d);
        f345368c = oh5.h.b(iVar, o2.f345360d);
    }

    public final void a(e2 taskStats) {
        kotlin.jvm.internal.o.g(taskStats, "taskStats");
        oh5.g gVar = f345368c;
        ((List) gVar.getValue()).contains(taskStats);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskTrackerGlobal", "init TaskStats: " + taskStats.getClass().getName() + '@' + taskStats.hashCode(), null);
        ((List) gVar.getValue()).add(taskStats);
    }
}
