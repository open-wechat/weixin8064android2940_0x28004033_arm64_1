package qd5;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes15.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f335725d;

    public g0(i0 i0Var) {
        this.f335725d = i0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        z00.o oVar;
        kd5.d dVar = this.f335725d.f335735c.f335743i;
        if (dVar != null) {
            e14.k kVar = (e14.k) dVar;
            kVar.getClass();
            m2.j("MicroMsg.SoterManager", "request authorize failed", null);
            if (kVar.f217726b != 1 || (oVar = kVar.f217725a) == null) {
                return;
            }
            oVar.c(1, new ld5.a());
        }
    }
}
