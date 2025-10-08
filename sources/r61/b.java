package r61;

import android.os.SystemClock;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Set;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a */
    public final SparseArray f342747a = new SparseArray();

    /* renamed from: b */
    public final a f342748b = new a();

    public final void a() {
        this.f342748b.f342745a.clear();
        SparseArray sparseArray = this.f342747a;
        synchronized (sparseArray) {
            sparseArray.clear();
        }
    }

    public final void b(int i16, String ret) {
        Object obj;
        kotlin.jvm.internal.o.g(ret, "ret");
        SparseArray sparseArray = this.f342747a;
        synchronized (sparseArray) {
            obj = sparseArray.get(i16, null);
            if (obj != null) {
                sparseArray.remove(i16);
            }
        }
        g gVar = (g) obj;
        if (gVar == null) {
            return;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - gVar.f342768d;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = gVar.f342765a;
        String appId = c0Var != null ? c0Var.getAppId() : null;
        String str = gVar.f342769e;
        String strK = gVar.f342766b.k();
        String str2 = gVar.f342767c;
        int i17 = gVar.f342770f;
        Set set = com.tencent.mm.plugin.appbrand.report.model.e0.f82844a;
        if (!x8.K0(appId)) {
            com.tencent.mm.plugin.appbrand.report.model.c0 c0Var2 = (com.tencent.mm.plugin.appbrand.report.model.c0) ((ConcurrentLinkedQueue) com.tencent.mm.plugin.appbrand.report.model.e0.f82846c.f82843a).poll();
            if (c0Var2 == null) {
                c0Var2 = new com.tencent.mm.plugin.appbrand.report.model.c0(null);
            }
            c0Var2.f82836d = appId;
            c0Var2.f82837e = str;
            c0Var2.f82838f = strK;
            c0Var2.f82839g = str2;
            c0Var2.f82840h = i17;
            c0Var2.f82841i = jElapsedRealtime;
            c0Var2.f82842m = ret;
            ((AbstractExecutorService) com.tencent.mm.plugin.appbrand.report.model.e0.f82845b).submit(c0Var2);
        }
        a aVar = this.f342748b;
        aVar.getClass();
        aVar.f342745a.offer(gVar);
    }
}
