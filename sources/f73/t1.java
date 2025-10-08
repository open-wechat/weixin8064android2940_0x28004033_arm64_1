package f73;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;

/* loaded from: classes11.dex */
public class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f226559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f226560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f226561f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g2 f226562g;

    public t1(g2 g2Var, long j16, y2 y2Var, long j17) {
        this.f226562g = g2Var;
        this.f226559d = j16;
        this.f226560e = y2Var;
        this.f226561f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (rg0.j1.a()) {
            long j16 = this.f226559d;
            vs4.c.f385910f = j16;
            rg0.j1.i();
            rg0.j1.u().d().x(y2.USERINFO_HEAVY_USER_FLAG_LONG, Long.valueOf(j16));
            long j17 = this.f226561f;
            y2 y2Var = this.f226560e;
            if (y2Var != null) {
                rg0.j1.i();
                rg0.j1.u().d().x(y2Var, Long.valueOf(j17));
            }
            m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv resetHeavyUser heavyUser[%d, %d], fkey[%s], value[%d]", Long.valueOf(j16), Long.valueOf(this.f226562g.f226420x), y2Var, Long.valueOf(j17));
        }
    }
}
