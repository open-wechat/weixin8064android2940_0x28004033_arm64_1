package dz0;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import x52.nl;

/* loaded from: classes9.dex */
public final class j2 implements com.tencent.mm.app.l2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w6 f217225d;

    public j2(w6 w6Var) {
        this.f217225d = w6Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        w6 w6Var = this.f217225d;
        ((d2) w6Var.f217474p0).getClass();
        com.tencent.mm.sdk.platformtools.m2.e("FinderCommonService", "abandonAudioFocus not support!", null);
        fk2.p1 p1Var = fk2.p1.f230543a;
        ah0.v.V(fk2.m1.f230471d);
        tb5.f.f363403a.a("onAppBackground");
        if (((Number) ((o32.g) ((oh5.n) nl.f420475j0).getValue()).p()).intValue() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", "onAppBackground start delay scan", null);
            v3 v3Var = w6Var.f217477q1;
            com.tencent.mm.sdk.platformtools.x3.l(v3Var);
            com.tencent.mm.sdk.platformtools.x3.i(v3Var, 300000L);
        }
        ik2.d dVar = ik2.d.f270569b;
        ConcurrentHashMap concurrentHashMap = dVar.f270570a;
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            ((ik2.a) entry.getValue()).f270565c = kc.c();
            dVar.b((String) entry.getKey(), (ik2.a) entry.getValue(), "onAppBackground");
        }
        concurrentHashMap.clear();
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        w6 w6Var = this.f217225d;
        if (!((d2) w6Var.f217474p0).hb()) {
            if (!(((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).f381339h.size() > 0)) {
                if (!(((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).f381340i.size() > 0)) {
                    return;
                }
            }
        }
        ((d2) w6Var.f217474p0).getClass();
        com.tencent.mm.sdk.platformtools.m2.e("FinderCommonService", "requestAudioFocus not support!", null);
    }
}
