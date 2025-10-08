package wm4;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d2 implements y0 {

    /* renamed from: a, reason: collision with root package name */
    public final z0 f393726a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f393727b;

    /* renamed from: c, reason: collision with root package name */
    public lc0.y f393728c;

    /* renamed from: d, reason: collision with root package name */
    public long f393729d;

    /* renamed from: e, reason: collision with root package name */
    public xd5.a f393730e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f393731f;

    /* renamed from: g, reason: collision with root package name */
    public x0 f393732g;

    /* renamed from: h, reason: collision with root package name */
    public int f393733h;

    /* renamed from: i, reason: collision with root package name */
    public final c2 f393734i;

    public d2(z0 weVisionJsonCallbackBucket) {
        kotlin.jvm.internal.o.g(weVisionJsonCallbackBucket, "weVisionJsonCallbackBucket");
        this.f393726a = weVisionJsonCallbackBucket;
        this.f393731f = new ArrayList();
        this.f393733h = 1;
        this.f393734i = new c2(this);
    }

    public static final void c(d2 d2Var, s1 s1Var) {
        ArrayList arrayList = d2Var.f393731f;
        arrayList.add(s1Var);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#addToWorkingSet size=" + arrayList.size() + ' ' + s1Var, null);
    }

    @Override // wm4.e2
    public void a(lc0.y yVar) {
        if (this.f393727b && yVar != null && ((k4) yVar).f393821f != this.f393729d) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "Cannot attach twice!", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("attach WeVision=");
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        sb6.append(qa5.i.f334114a);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", sb6.toString(), null);
        lc0.y yVar2 = this.f393728c;
        if (yVar2 != null) {
            ((k4) yVar2).v(this);
        }
        this.f393728c = yVar;
        if (yVar != null) {
            ((k4) yVar).f(this);
        }
        c2 c16 = this.f393734i;
        z0 z0Var = this.f393726a;
        if (yVar != null) {
            long j16 = ((k4) yVar).f393821f;
            this.f393729d = j16;
            if (j16 == 0) {
                return;
            }
            z0Var.getClass();
            kotlin.jvm.internal.o.g(c16, "c");
            z0Var.f393978a.add(c16);
            this.f393727b = true;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#destroy", null);
        z0Var.getClass();
        kotlin.jvm.internal.o.g(c16, "c");
        z0Var.f393978a.remove(c16);
        this.f393730e = null;
        this.f393732g = null;
        this.f393729d = 0L;
        this.f393727b = false;
    }

    @Override // wm4.e2
    public int b() {
        return 0;
    }

    public void d(w0 res, xd5.a threadHandler, x0 x0Var) {
        kotlin.jvm.internal.o.g(res, "res");
        kotlin.jvm.internal.o.g(threadHandler, "threadHandler");
        this.f393730e = threadHandler;
        if (x0Var != null) {
            ((l72.g) x0Var).f296367a = new t1(this);
        } else {
            x0Var = null;
        }
        this.f393732g = x0Var;
        if (res.f393960e.length == 4 && res.f393959d.length == 2) {
            if (!(res.f393957b.length() == 0)) {
                if (!(res.f393956a.length() == 0)) {
                    if (res.f393958c >= 0) {
                        e(100L, new x1(res, this));
                        return;
                    } else {
                        e(100L, new z1(res, this));
                        return;
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLivePkGiftEffect", "#append bad data", null);
    }

    public final void e(long j16, di5.a aVar) {
        final u1 u1Var = new u1(System.currentTimeMillis(), j16, aVar);
        xd5.a aVar2 = this.f393730e;
        if (aVar2 != null) {
            aVar2.postDelayed(new Runnable(u1Var) { // from class: wm4.a2

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f393681d;

                {
                    kotlin.jvm.internal.o.g(u1Var, "function");
                    this.f393681d = u1Var;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f393681d.invoke();
                }
            }, j16);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLivePkGiftEffect", "#glThread holy.. where is your threadHandler", null);
        }
    }
}
