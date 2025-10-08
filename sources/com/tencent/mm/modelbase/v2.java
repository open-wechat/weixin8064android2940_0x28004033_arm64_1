package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.x8;
import nt0.jd;
import nt0.p8;
import nt0.q8;
import tq4.fg;
import tq4.jg;
import tq4.kg;
import tq4.pf;
import wq4.ab;
import wq4.ji4;
import wq4.qe6;

/* loaded from: classes11.dex */
public class v2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f66723d;

    /* renamed from: e */
    public final /* synthetic */ int f66724e;

    /* renamed from: f */
    public final /* synthetic */ String f66725f;

    /* renamed from: g */
    public final /* synthetic */ y2 f66726g;

    public v2(y2 y2Var, int i16, int i17, String str) {
        this.f66726g = y2Var;
        this.f66723d = i16;
        this.f66724e = i17;
        this.f66725f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ab abVar;
        y2 y2Var = this.f66726g;
        y2Var.f66742d.getType();
        boolean z16 = x8.f182599a;
        final jg jgVar = (jg) y2Var.f66742d.getReqObj();
        final kg kgVar = (kg) y2Var.f66742d.getRespObj();
        if (kgVar == null) {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.RemoteReqResp", "null auth.resp", null);
            return;
        }
        ((p8) fg.f366597a).getClass();
        if (!rg0.j1.a()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMReqRespAuth", "summerauth onAutoAuthEnd but account not ready", null);
            return;
        }
        qe6 qe6Var = kgVar.f366612a;
        if (qe6Var == null || (abVar = qe6Var.f408226e) == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "summerauth mmtls auto not set as ret:%s", Integer.valueOf(kgVar.getRetCode()));
        } else {
            int i16 = abVar.f394591z;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "summerauth mmtls auto:%s", Integer.valueOf(i16));
            rg0.j1.i();
            rg0.j1.u().f345454a.f(47, Integer.valueOf(i16));
            com.tencent.mm.network.s sVar = rg0.j1.n().f345592b.f66669d;
            if (sVar != null) {
                sVar.d1((i16 & 1) == 0);
            }
        }
        int i17 = this.f66723d;
        Integer numValueOf = Integer.valueOf(i17);
        int i18 = this.f66724e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "summerauth onAutoAuthEnd errType:%d, errCode:%d, errMsg:%s", numValueOf, Integer.valueOf(i18), this.f66725f);
        if (i17 == 0 && i18 == 0) {
            wq4.i1 i1Var = qe6Var.f408227f;
            if (i1Var != null) {
                jd.p(i1Var.f401246w);
                jd.n(qe6Var.f408227f.f401247x);
                jd.j(qe6Var.f408227f.f401248y);
            }
            zq.g.b(q8.class, new zq.o() { // from class: nt0.p8$$a
                @Override // zq.o
                public final boolean a(zq.n nVar) {
                    ((uf1.a) ((q8) nVar)).getClass();
                    sf1.i iVar = (sf1.i) bv4.n0.c(sf1.i.class);
                    iVar.getClass();
                    kg kgVar2 = kgVar;
                    g7.b(kgVar2.f366612a, true);
                    iVar.f355233d.onAuthResponse(jgVar, kgVar2, true);
                    return false;
                }
            });
            return;
        }
        if (i17 != 4 || i18 != -301) {
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(148L, pf.f366649a ? 119L : 120L, 1L, false);
            fVar.idkeyStat(148L, pf.f366650b ? 121L : 122L, 1L, false);
            return;
        }
        ql3.f.INSTANCE.idkeyStat(148L, 18L, 1L, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespAuth", "dkidc onAutoAuthEnd RedirectIDC", null);
        if (qe6Var == null || qe6Var.f408228g == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMReqRespAuth", "dkidc onAutoAuthEnd RedirectIDC but NetworkSectResp is null", null);
        } else {
            ji4 ji4Var = kgVar.f366612a.f408228g;
            p8.c(ji4Var.f402404f, ji4Var.f402403e, ji4Var.f402402d, true, ji4Var.f402405g);
        }
    }
}
