package md;

import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CopyOnWriteArrayList;
import rd5.t0;

/* loaded from: classes8.dex */
public class c extends v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f303878d;

    public c(g gVar) {
        this.f303878d = gVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void b() {
        m2.j("MicroMsg.MBNiReporter", "hy: onCreate", null);
        g gVar = this.f303878d;
        gVar.getClass();
        m2.j("MicroMsg.MBNiReporter", "hy: initStatis!", null);
        CopyOnWriteArrayList copyOnWriteArrayList = gVar.f303891i;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.size() > 0) {
            gVar.f303891i.clear();
        }
        synchronized (gVar.f303892j) {
            if (gVar.f303892j.size() > 0) {
                gVar.f303892j.clear();
            }
        }
        gVar.f303887e = false;
        gVar.f303883a = 0;
        gVar.f303884b = 0L;
        gVar.f303885c = 0L;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        m2.j("MicroMsg.MBNiReporter", "hy: onDestroy", null);
        g gVar = this.f303878d;
        gVar.getClass();
        m2.j("MicroMsg.MBNiReporter", "hy: release!", null);
        x0.e(gVar.f303886d, gVar.f303893k);
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(w0 w0Var) {
        m2.j("MicroMsg.MBNiReporter", "hy: onPause", null);
        g gVar = this.f303878d;
        if (gVar.f303887e) {
            m2.j("MicroMsg.MBNiReporter", "hy: hasReported!", null);
            return;
        }
        ((t0) t0.f344539d).g(new e(gVar));
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        m2.j("MicroMsg.MBNiReporter", "hy: onResume", null);
    }
}
