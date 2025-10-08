package ub0;

import android.content.Context;
import androidx.lifecycle.j1;
import bv4.n0;
import com.tencent.mm.app.l2;
import com.tencent.mm.repairer.config.search.RepairerConfigWebSearchCommonSyncRedDot;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import tb0.y0;
import u01.v0;
import v55.c1;

/* loaded from: classes9.dex */
public final class q extends ug0.g {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f371787i;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f371788m;

    /* renamed from: n, reason: collision with root package name */
    public static final boolean f371789n;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f371790f;

    /* renamed from: g, reason: collision with root package name */
    public final l2 f371791g;

    /* renamed from: h, reason: collision with root package name */
    public final y0 f371792h;

    static {
        RepairerConfigWebSearchCommonSyncRedDot repairerConfigWebSearchCommonSyncRedDot = new RepairerConfigWebSearchCommonSyncRedDot();
        c1 c1Var = c1.f378898a;
        boolean zSb = false;
        if (c1Var.g(repairerConfigWebSearchCommonSyncRedDot) == -1) {
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "isCommonSyncRedDotEnabled: false, disabled by Repairer.", null);
        } else if (c1Var.g(repairerConfigWebSearchCommonSyncRedDot) == 1) {
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "isCommonSyncRedDotEnabled: true, enabled by Repairer.", null);
            zSb = true;
        } else {
            zSb = ((oy1.e) ((e0) n0.c(e0.class))).sb(c0.clicfg_android_search_tabtips_reddot, false);
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "isCommonSyncRedDotEnabled: " + zSb, null);
        }
        f371789n = zSb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(ug0.o service) {
        super(service);
        kotlin.jvm.internal.o.g(service, "service");
        this.f371790f = oh5.h.a(j.f371777d);
        this.f371791g = new k(this);
        this.f371792h = new vb0.a();
    }

    public static final q I3(ug0.o hostService) {
        kotlin.jvm.internal.o.g(hostService, "hostService");
        if (!ug0.g.class.isAssignableFrom(q.class)) {
            throw new IllegalArgumentException(hostService.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        androidx.lifecycle.c1 c1VarA = new j1(hostService.getViewModel(), new ug0.e(hostService)).a(q.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (q) ((ug0.g) c1VarA);
    }

    @Override // ug0.g
    public void D3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "onAccountInit", null);
        ((s01.f) ((y20.i) n0.c(y20.i.class))).aa();
        ((ec3.h) ((f60.u) n0.c(f60.u.class))).Fa();
        ((ec3.h) ((f60.u) n0.c(f60.u.class))).Ca();
        if (!f371789n) {
            m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "onAccountInit, CommonSyncRedDot not enabled, skipped observing.", null);
            return;
        }
        ah0.v.V(new o(this));
        C3(new p(this));
        com.tencent.mm.app.x.INSTANCE.a(this.f371791g);
        z20.e eVar = (z20.e) n0.c(z20.e.class);
        wb0.a aVar = new wb0.a();
        ((b30.a) eVar).getClass();
        v0.f368756a.add(aVar);
        ((b30.a) ((z20.e) n0.c(z20.e.class))).da();
        J3(3006, 8, false, null);
    }

    @Override // ug0.g
    public void G3() {
        m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", "onAccountRelease", null);
        com.tencent.mm.app.x.INSTANCE.p(this.f371791g);
    }

    public final void J3(int i16, int i17, boolean z16, byte[] bArr) {
        StringBuilder sb6 = new StringBuilder("nativeSync, syncScene: ");
        sb6.append(i16);
        sb6.append(", shouldCheckConfig: ");
        sb6.append(z16);
        sb6.append(", contextBufferSize: ");
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        m2.j("MicroMsg.WebSearchCommonSyncRedDotFSC", sb6.toString(), null);
        LifecycleScope lifecycleScopeFa = this.f372752d.fa();
        if (lifecycleScopeFa != null) {
            us4.i.d(lifecycleScopeFa, null, new l(z16, i17, i16, bArr, null), 1, null);
        }
    }
}
