package r61;

import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ph5.n0;
import wq4.l27;

/* loaded from: classes8.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final e0 f342755a = new e0();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f342756b = oh5.h.a(y.f342813d);

    /* renamed from: c, reason: collision with root package name */
    public static final long f342757c = TimeUnit.MINUTES.toMillis(5);

    /* renamed from: d, reason: collision with root package name */
    public static final e4 f342758d = new e4(Looper.getMainLooper(), (d4) d0.f342753d, true);

    /* renamed from: e, reason: collision with root package name */
    public static final HashSet f342759e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    public static final v f342760f = new v();

    /* renamed from: g, reason: collision with root package name */
    public static long f342761g;

    public final synchronized void a(List list, w wVar) {
        e4 e4Var = f342758d;
        long j16 = f342757c;
        e4Var.c(j16, j16);
        boolean z16 = x8.f182599a;
        f342761g = SystemClock.elapsedRealtime();
        m2.j("MicroMsg.AppBrand.JsApiOperateRealtimeReport.RealtimeReportQueue", "doCgi queue.size=" + list.size() + ", reason=" + wVar.name(), null);
        if (list.isEmpty()) {
            return;
        }
        ((q91.c) c()).b(1074L, 1L, list.size());
        c().a(1074L, 4L);
        f fVar = new f();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            x xVar = (x) it.next();
            LinkedList linkedList = fVar.f342763b.f403131d;
            l27 l27Var = new l27();
            l27Var.f403701d = xVar.f342807b;
            l27Var.f403702e = com.tencent.mm.protobuf.g.c(xVar.f342808c);
            l27Var.f403703f = xVar.f342811f;
            linkedList.add(l27Var);
        }
        fVar.a(null, new a0(list));
    }

    public final void b(com.tencent.mm.plugin.appbrand.y component, int i16, int i17, String content, k priority) {
        long j16;
        kotlin.jvm.internal.o.g(component, "component");
        kotlin.jvm.internal.o.g(content, "content");
        kotlin.jvm.internal.o.g(priority, "priority");
        HashSet hashSet = f342759e;
        synchronized (hashSet) {
            AppBrandRuntime runtime = component.getRuntime();
            kotlin.jvm.internal.o.e(runtime, "null cannot be cast to non-null type com.tencent.luggage.sdk.runtime.AppBrandRuntimeLU");
            boolean zAdd = hashSet.add((ge.n) runtime);
            if (zAdd && hashSet.size() == 1) {
                e4 e4Var = f342758d;
                long j17 = f342757c;
                e4Var.c(j17, j17);
            }
            if (zAdd) {
                component.getRuntime().M.a(new c0(component));
            }
        }
        c().a(1074L, 0L);
        synchronized (this) {
            v vVar = f342760f;
            vVar.b(new x(i16, i17, content, priority, component));
            m mVar = new m();
            mVar.b(component);
            mVar.f342789f = i16;
            mVar.f342790g = i17;
            mVar.f342791h = priority;
            mVar.f342792i = TimeUnit.MILLISECONDS.toSeconds(f342757c);
            mVar.f342793j = 0;
            mVar.f342794k = l.f342779e;
            mVar.a();
            if (z.f342814a[priority.ordinal()] == 1) {
                f342755a.a(vVar.a(65536L), w.f342804g);
            } else {
                u[] uVarArr = vVar.f342800a;
                ArrayList arrayList = new ArrayList(uVarArr.length);
                for (u uVar : uVarArr) {
                    synchronized (uVar.f342798c) {
                        j16 = uVar.f342799d;
                    }
                    arrayList.add(Long.valueOf(j16));
                }
                if (n0.H0(arrayList) >= 65536) {
                    f342755a.a(f342760f.a(65536L), w.f342802e);
                } else {
                    long j18 = f342761g;
                    if (j18 > 0) {
                        boolean z16 = x8.f182599a;
                        if (SystemClock.elapsedRealtime() - j18 >= f342757c) {
                            m2.j("MicroMsg.AppBrand.JsApiOperateRealtimeReport.RealtimeReportQueue", "enqueue, Util.ticksToNow(lastDoCgiTick) >= REPORT_PERIOD_INTERVAL", null);
                            f342755a.d(w.f342801d);
                        }
                    }
                }
            }
        }
    }

    public final com.tencent.mm.plugin.appbrand.profile.a c() {
        return (com.tencent.mm.plugin.appbrand.profile.a) ((oh5.n) f342756b).getValue();
    }

    public final void d(w wVar) {
        a(f342760f.a(65536L), wVar);
    }
}
