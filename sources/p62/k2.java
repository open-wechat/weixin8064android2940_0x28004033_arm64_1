package p62;

import android.os.Looper;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class k2 implements b2, t21.a {

    /* renamed from: d */
    public final tb2.e f324877d;

    /* renamed from: e */
    public final String f324878e;

    /* renamed from: f */
    public final int f324879f;

    /* renamed from: g */
    public final int f324880g;

    /* renamed from: h */
    public int f324881h;

    /* renamed from: i */
    public c2 f324882i;

    /* renamed from: m */
    public final com.tencent.mm.sdk.platformtools.q3 f324883m;

    /* renamed from: n */
    public final t21.i f324884n;

    /* renamed from: o */
    public final com.tencent.mm.sdk.platformtools.e4 f324885o;

    public k2(tb2.e liveData, aj0.c statusMonitor) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f324877d = liveData;
        this.f324878e = "Finder.FinderLiveCastScreenPresenter";
        this.f324879f = 7;
        this.f324880g = 10;
        this.f324883m = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new e2(this));
        this.f324884n = new j2(this);
        this.f324885o = new com.tencent.mm.sdk.platformtools.e4("finder_live_device_search", (com.tencent.mm.sdk.platformtools.d4) new d2(this), true);
    }

    @Override // t21.a
    public void N2(t21.h hVar) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f324878e, "onUpdateDevice " + hVar, null);
        c2 c2Var = this.f324882i;
        if (c2Var != null) {
            ah0.v.V(new y2(hVar, (b3) c2Var));
        }
    }

    public void c() {
        t21.h hVar;
        StringBuilder sb6 = new StringBuilder("breakDevice: ");
        tb2.e eVar = this.f324877d;
        sb6.append(eVar);
        sb6.append(".business(LiveCastScreenSlice::class.java).selectedDevice");
        com.tencent.mm.sdk.platformtools.m2.j(this.f324878e, sb6.toString(), null);
        if (((h62.i) eVar.a(h62.i.class)).f259273f == null || (hVar = ((h62.i) eVar.a(h62.i.class)).f259273f) == null) {
            return;
        }
        hVar.e(new i2(this));
    }

    public void e() {
        String str = this.f324878e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "cleanUp", null);
        try {
            this.f324885o.d();
            t21.b bVarB = t21.b.b();
            bVarB.f360300a = true;
            for (t21.h hVar : ((HashMap) bVarB.f360301b).values()) {
                hVar.h();
                hVar.i();
                hVar.f360324h = null;
            }
            bVarB.e(this);
            bVarB.a();
            try {
                int i16 = u21.i0.f369134h;
                u21.h0.f369130a.a();
            } catch (x21.a unused) {
            }
            u21.n.f369155a.a();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "Error happen while cleaning up " + e16.getMessage(), null);
        }
    }

    public void f() {
        String str = this.f324878e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "prepare", null);
        try {
            int i16 = u21.i0.f369134h;
            u21.h0.f369130a.b();
            u21.n.f369155a.b();
            t21.b.b().c(this);
        } catch (x21.a e16) {
            com.tencent.mm.sdk.platformtools.m2.s(str, "RouterException: " + e16.getMessage(), null);
        }
    }

    @Override // t21.a
    public void o(t21.h hVar) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f324878e, "onRemoveDevice " + hVar, null);
        c2 c2Var = this.f324882i;
        if (c2Var != null) {
            ah0.v.V(new w2(hVar, (b3) c2Var));
        }
    }

    @Override // gj2.a
    public void onDetach() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f324878e, "onDetach", null);
        e();
        this.f324882i = null;
    }

    @Override // t21.a
    public void z2(t21.h hVar) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f324878e, "onAddDevice " + hVar, null);
        c2 c2Var = this.f324882i;
        if (c2Var != null) {
            ah0.v.V(new s2(hVar, (b3) c2Var));
        }
    }
}
