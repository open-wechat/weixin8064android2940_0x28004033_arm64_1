package rg0;

import com.tencent.mm.app.f6;
import com.tencent.mm.app.g6;

/* loaded from: classes11.dex */
public class u1 implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f345583a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vg0.b f345584b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z1 f345585c;

    public u1(z1 z1Var, long j16, vg0.b bVar) {
        this.f345585c = z1Var;
        this.f345583a = j16;
        this.f345584b = bVar;
    }

    @Override // e65.f
    public void a(Object obj) {
        c2.b("executeBootExtension");
        synchronized (this.f345585c.f345602c) {
            this.f345585c.f345603d = true;
        }
        tg0.a.a("summerboot mmskeleton boot startup finished in [%s]!", (System.currentTimeMillis() - this.f345583a) + "ms");
        this.f345585c.f345607h.b();
        this.f345585c.f345606g.b();
        ((rd5.t0) rd5.t0.f344539d).g(new t1(this));
        c2.b("onStartupDone");
        g6.INSTANCE.h(f6.UNTIL_KERNEL_STARTUP_END);
        this.f345585c.f345604e = System.currentTimeMillis();
        this.f345584b.f381492e.f381487f = this.f345585c.f345604e;
    }
}
