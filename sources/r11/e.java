package r11;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class e extends f0 {

    /* renamed from: J */
    public final /* synthetic */ AppBrandRuntime f341392J;
    public final /* synthetic */ h K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, AppBrandRuntime appBrandRuntime, AppBrandRuntime appBrandRuntime2) {
        super(appBrandRuntime);
        this.K = hVar;
        this.f341392J = appBrandRuntime2;
    }

    @Override // r11.f0
    public void w(b bVar, b bVar2) {
        f[] fVarArr;
        m2.j("Luggage.AppRunningStateController", "runtime : %d appid : %s running state did change from %s to %s", Integer.valueOf(this.f341392J.hashCode()), this.f341392J.f70470m, bVar == null ? "null" : bVar.name().toLowerCase(), b.DESTROYED == bVar2 ? "terminated" : bVar2.name().toLowerCase());
        h hVar = this.K;
        synchronized (hVar.f341415c) {
            t0.b bVar3 = hVar.f341415c;
            fVarArr = (f[]) ((t0.j) bVar3.keySet()).toArray(new f[bVar3.f360074f]);
        }
        for (f fVar : fVarArr) {
            fVar.a(hVar.f341414b.f70470m, bVar2);
        }
    }

    @Override // r11.f0
    public void x() {
        f[] fVarArr;
        boolean zN1 = this.K.f341414b.n1();
        m2.j("Luggage.AppRunningStateController", "onSuspendTimeout, %s, shouldHandle?:%b", this.K.f341414b, Boolean.valueOf(zN1));
        if (zN1) {
            this.K.f341414b.O();
            h hVar = this.K;
            d dVar = new d(this);
            synchronized (hVar.f341415c) {
                t0.b bVar = hVar.f341415c;
                fVarArr = (f[]) ((t0.j) bVar.keySet()).toArray(new f[bVar.f360074f]);
            }
            for (f fVar : fVarArr) {
                if (fVar instanceof g) {
                    dVar.apply((g) fVar);
                }
            }
        }
    }
}
