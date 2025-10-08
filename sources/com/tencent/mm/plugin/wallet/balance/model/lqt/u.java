package com.tencent.mm.plugin.wallet.balance.model.lqt;

import java.util.Iterator;
import wq4.ec4;
import wq4.h45;
import wq4.i45;
import wq4.kw4;

/* loaded from: classes10.dex */
public class u extends com.tencent.mm.wallet_core.model.h1 {
    public u(int i16, int i17, int i18) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new h45();
        lVar.f66575b = new i45();
        lVar.f66577d = 1916;
        lVar.f66576c = "/cgi-bin/mmpay-bin/qryautoplanorderlist";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        h45 h45Var = (h45) oVarA.f66620a.f66594a;
        h45Var.f400517d = i16;
        h45Var.f400518e = i17;
        h45Var.f400519f = i18;
        k(oVarA);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiLqtPlanOrderList", "CgiLqtPlanOrderList Req\uff1aplan_id: %s, offset: %s, limit: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
    }

    public static kw4 p(CgiLqtPlanOrderList$PlanItemParcel cgiLqtPlanOrderList$PlanItemParcel) {
        if (cgiLqtPlanOrderList$PlanItemParcel == null) {
            return null;
        }
        kw4 kw4Var = new kw4();
        kw4Var.f403519p = cgiLqtPlanOrderList$PlanItemParcel.f167583i;
        kw4Var.f403511e = cgiLqtPlanOrderList$PlanItemParcel.f167579e;
        kw4Var.f403510d = cgiLqtPlanOrderList$PlanItemParcel.f167578d;
        kw4Var.f403522s = cgiLqtPlanOrderList$PlanItemParcel.f167586o;
        kw4Var.f403521r = cgiLqtPlanOrderList$PlanItemParcel.f167585n;
        kw4Var.f403512f = cgiLqtPlanOrderList$PlanItemParcel.f167580f;
        kw4Var.f403513g = cgiLqtPlanOrderList$PlanItemParcel.f167581g;
        kw4Var.f403520q = cgiLqtPlanOrderList$PlanItemParcel.f167584m;
        kw4Var.f403523t = cgiLqtPlanOrderList$PlanItemParcel.f167587p;
        if (cgiLqtPlanOrderList$PlanItemParcel.f167582h != null) {
            ec4 ec4Var = new ec4();
            kw4Var.f403518o = ec4Var;
            CgiLqtPlanOrderList$MngPlanItemParcel cgiLqtPlanOrderList$MngPlanItemParcel = cgiLqtPlanOrderList$PlanItemParcel.f167582h;
            ec4Var.f398100d = cgiLqtPlanOrderList$MngPlanItemParcel.f167575d;
            ec4Var.f398101e = cgiLqtPlanOrderList$MngPlanItemParcel.f167576e;
            Iterator it = cgiLqtPlanOrderList$MngPlanItemParcel.f167577f.iterator();
            while (it.hasNext()) {
                kw4Var.f403518o.f398102f.add((Integer) it.next());
            }
        }
        return kw4Var;
    }

    public static CgiLqtPlanOrderList$PlanItemParcel q(kw4 kw4Var) {
        if (kw4Var == null) {
            return null;
        }
        CgiLqtPlanOrderList$PlanItemParcel cgiLqtPlanOrderList$PlanItemParcel = new CgiLqtPlanOrderList$PlanItemParcel();
        cgiLqtPlanOrderList$PlanItemParcel.f167583i = kw4Var.f403519p;
        cgiLqtPlanOrderList$PlanItemParcel.f167579e = kw4Var.f403511e;
        cgiLqtPlanOrderList$PlanItemParcel.f167578d = kw4Var.f403510d;
        cgiLqtPlanOrderList$PlanItemParcel.f167586o = kw4Var.f403522s;
        cgiLqtPlanOrderList$PlanItemParcel.f167585n = kw4Var.f403521r;
        cgiLqtPlanOrderList$PlanItemParcel.f167580f = kw4Var.f403512f;
        cgiLqtPlanOrderList$PlanItemParcel.f167581g = kw4Var.f403513g;
        cgiLqtPlanOrderList$PlanItemParcel.f167584m = kw4Var.f403520q;
        cgiLqtPlanOrderList$PlanItemParcel.f167587p = kw4Var.f403523t;
        if (kw4Var.f403518o != null) {
            CgiLqtPlanOrderList$MngPlanItemParcel cgiLqtPlanOrderList$MngPlanItemParcel = new CgiLqtPlanOrderList$MngPlanItemParcel();
            cgiLqtPlanOrderList$PlanItemParcel.f167582h = cgiLqtPlanOrderList$MngPlanItemParcel;
            ec4 ec4Var = kw4Var.f403518o;
            cgiLqtPlanOrderList$MngPlanItemParcel.f167575d = ec4Var.f398100d;
            cgiLqtPlanOrderList$MngPlanItemParcel.f167576e = ec4Var.f398101e;
            Iterator it = ec4Var.f398102f.iterator();
            while (it.hasNext()) {
                cgiLqtPlanOrderList$PlanItemParcel.f167582h.f167577f.add((Integer) it.next());
            }
        }
        return cgiLqtPlanOrderList$PlanItemParcel;
    }
}
