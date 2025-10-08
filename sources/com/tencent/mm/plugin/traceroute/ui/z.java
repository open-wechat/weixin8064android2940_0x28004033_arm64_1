package com.tencent.mm.plugin.traceroute.ui;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;
import nt0.w1;
import nt0.y9;

/* loaded from: classes11.dex */
public class z implements y9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NetworkDiagnoseUI f165367a;

    public z(NetworkDiagnoseUI networkDiagnoseUI) {
        this.f165367a = networkDiagnoseUI;
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) {
        if (sVar == null) {
            return;
        }
        ba4.m mVar = new ba4.m(w1.s());
        NetworkDiagnoseUI networkDiagnoseUI = this.f165367a;
        networkDiagnoseUI.f165337g = mVar;
        networkDiagnoseUI.f165337g.b(sVar.S0(true), true);
        networkDiagnoseUI.f165337g.b(sVar.S0(false), false);
        ba4.m mVar2 = networkDiagnoseUI.f165337g;
        mVar2.f13949f = new v(this);
        mVar2.f13948e = new w(this);
        mVar2.f13951h = new x(this);
        mVar2.f13950g = new y(this);
        Map map = mVar2.f13946c;
        if (map == null || ((HashMap) map).size() == 0) {
            m2.e("MicroMsg.MMTraceRoute", "no iplist", null);
        } else {
            if (ba4.m.f13943j == null) {
                ba4.m.f13943j = new ba4.p();
            }
            ot4.d.b(new ba4.l(mVar2, null), "MMTraceRoute_start");
        }
        networkDiagnoseUI.f165340m.c(1200L, 1200L);
    }
}
