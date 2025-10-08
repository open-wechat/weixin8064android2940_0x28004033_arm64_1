package fl0;

import com.tencent.mm.matrix.battery.NetSceneProfiler$AccCgiStats;

/* loaded from: classes11.dex */
public final class k3 implements rg.e2 {

    /* renamed from: a, reason: collision with root package name */
    public static final k3 f231097a = new k3();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f231098b = oh5.h.b(oh5.i.f319903d, g3.f231062d);

    /* renamed from: c, reason: collision with root package name */
    public static final NetSceneProfiler$AccCgiStats f231099c = new NetSceneProfiler$AccCgiStats();

    public final boolean a() {
        return ((Boolean) f231098b.getValue()).booleanValue();
    }

    @Override // rg.e2
    public void d() {
        a();
    }

    @Override // rg.e2
    public void f() {
        if (a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneTrackerDelegate", "#clearStats", null);
            f231099c.lock(f3.f231056d);
        }
    }
}
