package com.tencent.matrix.resource.watcher;

import android.app.Application;
import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.matrix.resource.analyzer.model.DestroyedActivityInfo;
import com.tencent.matrix.resource.x;
import com.tencent.mm.matrix.o0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import ji.b0;
import ji.k;
import ji.r;
import ji.y;
import yh.c0;

/* loaded from: classes11.dex */
public class f extends c0 {

    /* renamed from: q */
    public static final long f34391q = TimeUnit.DAYS.toMillis(1);

    /* renamed from: r */
    public static final /* synthetic */ int f34392r = 0;

    /* renamed from: e */
    public final x f34393e;

    /* renamed from: f */
    public final j f34394f;

    /* renamed from: g */
    public final int f34395g;

    /* renamed from: h */
    public final long f34396h;

    /* renamed from: i */
    public final long f34397i;

    /* renamed from: j */
    public final Handler f34398j;

    /* renamed from: k */
    public final ConcurrentLinkedQueue f34399k;

    /* renamed from: l */
    public final ji.c f34400l;

    /* renamed from: m */
    public final di.b f34401m;

    /* renamed from: n */
    public final Application.ActivityLifecycleCallbacks f34402n;

    /* renamed from: o */
    public final i f34403o;

    /* renamed from: p */
    public long f34404p;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(Application application, x xVar) {
        ji.c aVar;
        long j16 = f34391q;
        xVar.getClass();
        super(application, j16, "memory", xVar);
        this.f34402n = new b(this);
        this.f34403o = new e(this);
        this.f34404p = 0L;
        this.f34393e = xVar;
        HandlerThread handlerThreadC = vi.g.c("matrix_res", 5);
        this.f34398j = new Handler(handlerThreadC.getLooper());
        di.c cVar = xVar.f34413h;
        di.b bVar = cVar.f211613b;
        this.f34401m = bVar;
        long j17 = di.c.f211610h;
        gb5.a aVar2 = cVar.f211612a;
        String strB = ((o0) aVar2).b("clicfg_matrix_resource_detect_interval_millis_bg", "");
        this.f34396h = x8.K0(strB) ? j17 : x8.U(strB, j17);
        this.f34397i = cVar.a();
        this.f34394f = new j(cVar.a(), handlerThreadC);
        this.f34395g = ((o0) aVar2).a("clicfg_matrix_resource_max_detect_times", 10);
        switch (bVar.ordinal()) {
            case 1:
                aVar = new ji.a(this);
                break;
            case 2:
                aVar = new ji.f(this, cVar.f211614c);
                break;
            case 3:
                aVar = new ji.e(this);
                break;
            case 4:
                aVar = new b0(this);
                break;
            case 5:
                aVar = new ji.d(this);
                break;
            case 6:
                aVar = new k(this);
                break;
            case 7:
                aVar = new r(this);
                break;
            case 8:
                aVar = new ji.x(this);
                break;
            default:
                aVar = new y(this);
                break;
        }
        this.f34400l = aVar;
        this.f34399k = new ConcurrentLinkedQueue();
    }

    public final void c(Object obj) {
        String name = obj.getClass().getName();
        di.b bVar = this.f34401m;
        if (bVar == di.b.NO_DUMP || bVar == di.b.AUTO_DUMP) {
            this.f34393e.f34413h.getClass();
            if (a(name)) {
                vi.j.c("Matrix.ActivityRefWatcher", "object leak with name %s had published, just ignore", name);
                return;
            }
        }
        this.f34399k.add(DestroyedActivityInfo.newInstance(name, obj));
        synchronized (this.f34399k) {
            this.f34399k.notifyAll();
        }
        vi.j.a("Matrix.ActivityRefWatcher", "mDestroyedActivityInfos add %s", name);
    }

    public void d() throws InterruptedException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f34401m == di.b.NO_DUMP && jCurrentTimeMillis - this.f34404p < (this.f34393e.f34413h.a() / 2) - 100) {
            vi.j.e("Matrix.ActivityRefWatcher", "skip triggering gc for frequency", new Object[0]);
            return;
        }
        this.f34404p = jCurrentTimeMillis;
        vi.j.e("Matrix.ActivityRefWatcher", "triggering gc...", new Object[0]);
        Runtime.getRuntime().gc();
        try {
            Thread.sleep(100L);
        } catch (InterruptedException e16) {
            vi.j.d("Matrix.ActivityRefWatcher", e16, "", new Object[0]);
        }
        Runtime.getRuntime().runFinalization();
        vi.j.e("Matrix.ActivityRefWatcher", "gc was triggered.", new Object[0]);
    }
}
