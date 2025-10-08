package rg;

import com.tencent.matrix.battery.TaskProfiler$AccTaskJiffyStats;

/* loaded from: classes11.dex */
public final class d2 {

    /* renamed from: c, reason: collision with root package name */
    public static final v1 f345259c = new v1(null);

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f345260d = oh5.h.b(oh5.i.f319903d, u1.f345409d);

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f345261a = oh5.h.b(oh5.i.f319903d, x1.f345422d);

    /* renamed from: b, reason: collision with root package name */
    public di5.a f345262b;

    public final void a() {
        if (f345259c.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TaskProfiler", "#clearAllStats", null);
            b().lock(new y1(this));
        }
    }

    public final TaskProfiler$AccTaskJiffyStats b() {
        return (TaskProfiler$AccTaskJiffyStats) this.f345261a.getValue();
    }
}
