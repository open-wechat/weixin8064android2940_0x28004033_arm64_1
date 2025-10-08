package dn0;

import com.tencent.mm.plugin.report.service.g0;
import kotlin.jvm.internal.h0;

/* loaded from: classes13.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f215033d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f215034e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f215035f;

    public g(h0 h0Var, j jVar, di5.l lVar) {
        this.f215033d = h0Var;
        this.f215034e = jVar;
        this.f215035f = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!((fn0.b) this.f215033d.f292782d).a()) {
            g0.INSTANCE.idkeyStat(985L, 151L, 1L, false);
            kn0.b bVar = this.f215034e.f215044c;
            if (bVar != null) {
                bVar.cancel();
            }
        }
        if (!((fn0.b) this.f215033d.f292782d).b()) {
            g0.INSTANCE.idkeyStat(985L, 152L, 1L, false);
            kn0.b bVar2 = this.f215034e.f215045d;
            if (bVar2 != null) {
                bVar2.cancel();
            }
        }
        this.f215034e.f215058q = true;
        di5.l lVar = this.f215035f;
        if (lVar != null) {
            lVar.invoke(this.f215033d.f292782d);
        }
    }
}
