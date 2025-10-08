package cz;

import rg0.j1;

/* loaded from: classes7.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ ki5.v[] f206944e = {kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(i.class, "lastFetchDataTimeMillis", "getLastFetchDataTimeMillis()J", 0)), kotlin.jvm.internal.i0.d(new kotlin.jvm.internal.u(i.class, "fetchDataTimeIntervalMillis", "getFetchDataTimeIntervalMillis()J", 0))};

    /* renamed from: a, reason: collision with root package name */
    public final di5.a f206945a;

    /* renamed from: b, reason: collision with root package name */
    public final bz.c f206946b;

    /* renamed from: c, reason: collision with root package name */
    public final bz.c f206947c;

    /* renamed from: d, reason: collision with root package name */
    public final h f206948d;

    public i(di5.a task) {
        kotlin.jvm.internal.o.g(task, "task");
        this.f206945a = task;
        this.f206946b = new bz.c(0L, j1.b().h() + ".ecs.WeShop.FetchDataTrigger.LastFetchDataTime");
        this.f206947c = new bz.c(10800000L, j1.b().h() + ".ecs.WeShop.FetchDataTrigger.FetchDataTimeInterval");
        this.f206948d = new h(this);
    }
}
