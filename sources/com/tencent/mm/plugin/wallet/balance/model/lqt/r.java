package com.tencent.mm.plugin.wallet.balance.model.lqt;

import java.util.Iterator;
import wq4.cf4;
import wq4.ec4;
import wq4.gb6;
import wq4.iw4;
import wq4.jw4;
import wq4.kw4;
import wq4.tc;

/* loaded from: classes10.dex */
public class r extends com.tencent.mm.wallet_core.model.h1 {
    public r() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new iw4();
        lVar.f66575b = new jw4();
        lVar.f66577d = 2796;
        lVar.f66576c = "/cgi-bin/mmpay-bin/planindex";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        k(oVarA);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiLqtPlanIndex", "isfirstclick: %s", null);
    }

    public static CgiLqtPlanIndex$PlanIndexParcel p(jw4 jw4Var) {
        if (jw4Var == null) {
            return null;
        }
        CgiLqtPlanIndex$PlanIndexParcel cgiLqtPlanIndex$PlanIndexParcel = new CgiLqtPlanIndex$PlanIndexParcel();
        cgiLqtPlanIndex$PlanIndexParcel.f167551d = jw4Var.f402722d;
        cgiLqtPlanIndex$PlanIndexParcel.f167552e = jw4Var.f402723e;
        Iterator it = jw4Var.f402724f.iterator();
        while (it.hasNext()) {
            kw4 kw4Var = (kw4) it.next();
            CgiLqtPlanIndex$PlanItemParcel cgiLqtPlanIndex$PlanItemParcel = new CgiLqtPlanIndex$PlanItemParcel();
            cgiLqtPlanIndex$PlanItemParcel.f167559d = kw4Var.f403510d;
            cgiLqtPlanIndex$PlanItemParcel.f167560e = kw4Var.f403511e;
            cgiLqtPlanIndex$PlanItemParcel.f167561f = kw4Var.f403512f;
            cgiLqtPlanIndex$PlanItemParcel.f167562g = kw4Var.f403513g;
            cgiLqtPlanIndex$PlanItemParcel.f167563h = kw4Var.f403514h;
            cgiLqtPlanIndex$PlanItemParcel.f167564i = kw4Var.f403515i;
            cgiLqtPlanIndex$PlanItemParcel.f167571s = kw4Var.f403522s;
            cgiLqtPlanIndex$PlanItemParcel.f167572t = kw4Var.f403523t;
            gb6 gb6Var = kw4Var.f403516m;
            if (gb6Var != null) {
                CgiLqtPlanIndex$TransTipsItemParcel cgiLqtPlanIndex$TransTipsItemParcel = new CgiLqtPlanIndex$TransTipsItemParcel();
                cgiLqtPlanIndex$PlanItemParcel.f167565m = cgiLqtPlanIndex$TransTipsItemParcel;
                cgiLqtPlanIndex$TransTipsItemParcel.f167573d = gb6Var.f399765d;
                cgiLqtPlanIndex$TransTipsItemParcel.f167574e = gb6Var.f399766e;
            }
            cf4 cf4Var = kw4Var.f403517n;
            if (cf4Var != null) {
                CgiLqtPlanIndex$MoreRecordsParcel cgiLqtPlanIndex$MoreRecordsParcel = new CgiLqtPlanIndex$MoreRecordsParcel();
                cgiLqtPlanIndex$PlanItemParcel.f167566n = cgiLqtPlanIndex$MoreRecordsParcel;
                cgiLqtPlanIndex$MoreRecordsParcel.f167549d = cf4Var.f396363d;
                cgiLqtPlanIndex$MoreRecordsParcel.f167550e = cf4Var.f396364e;
            }
            if (kw4Var.f403518o != null) {
                CgiLqtPlanIndex$MngPlanItemParcel cgiLqtPlanIndex$MngPlanItemParcel = new CgiLqtPlanIndex$MngPlanItemParcel();
                cgiLqtPlanIndex$PlanItemParcel.f167567o = cgiLqtPlanIndex$MngPlanItemParcel;
                ec4 ec4Var = kw4Var.f403518o;
                cgiLqtPlanIndex$MngPlanItemParcel.f167546d = ec4Var.f398100d;
                cgiLqtPlanIndex$MngPlanItemParcel.f167547e = ec4Var.f398101e;
                Iterator it5 = ec4Var.f398102f.iterator();
                while (it5.hasNext()) {
                    cgiLqtPlanIndex$PlanItemParcel.f167567o.f167548f.add((Integer) it5.next());
                }
            }
            cgiLqtPlanIndex$PlanItemParcel.f167568p = kw4Var.f403519p;
            cgiLqtPlanIndex$PlanItemParcel.f167569q = kw4Var.f403520q;
            cgiLqtPlanIndex$PlanItemParcel.f167570r = kw4Var.f403521r;
            cgiLqtPlanIndex$PlanIndexParcel.f167553f.add(cgiLqtPlanIndex$PlanItemParcel);
        }
        cgiLqtPlanIndex$PlanIndexParcel.f167554g = jw4Var.f402725g;
        cgiLqtPlanIndex$PlanIndexParcel.f167555h = jw4Var.f402726h;
        tc tcVar = jw4Var.f402727i;
        if (tcVar != null) {
            CgiLqtPlanIndex$BannerParcel cgiLqtPlanIndex$BannerParcel = new CgiLqtPlanIndex$BannerParcel();
            cgiLqtPlanIndex$PlanIndexParcel.f167556i = cgiLqtPlanIndex$BannerParcel;
            cgiLqtPlanIndex$BannerParcel.f167544d = tcVar.f410663d;
            cgiLqtPlanIndex$BannerParcel.f167545e = tcVar.f410664e;
        }
        cgiLqtPlanIndex$PlanIndexParcel.f167557m = jw4Var.f402728m;
        cgiLqtPlanIndex$PlanIndexParcel.f167558n = jw4Var.f402729n;
        return cgiLqtPlanIndex$PlanIndexParcel;
    }

    public static jw4 q(CgiLqtPlanIndex$PlanIndexParcel cgiLqtPlanIndex$PlanIndexParcel) {
        if (cgiLqtPlanIndex$PlanIndexParcel == null) {
            return null;
        }
        jw4 jw4Var = new jw4();
        jw4Var.f402722d = cgiLqtPlanIndex$PlanIndexParcel.f167551d;
        jw4Var.f402723e = cgiLqtPlanIndex$PlanIndexParcel.f167552e;
        Iterator it = cgiLqtPlanIndex$PlanIndexParcel.f167553f.iterator();
        while (it.hasNext()) {
            CgiLqtPlanIndex$PlanItemParcel cgiLqtPlanIndex$PlanItemParcel = (CgiLqtPlanIndex$PlanItemParcel) it.next();
            kw4 kw4Var = new kw4();
            kw4Var.f403510d = cgiLqtPlanIndex$PlanItemParcel.f167559d;
            kw4Var.f403511e = cgiLqtPlanIndex$PlanItemParcel.f167560e;
            kw4Var.f403512f = cgiLqtPlanIndex$PlanItemParcel.f167561f;
            kw4Var.f403513g = cgiLqtPlanIndex$PlanItemParcel.f167562g;
            kw4Var.f403514h = cgiLqtPlanIndex$PlanItemParcel.f167563h;
            kw4Var.f403515i = cgiLqtPlanIndex$PlanItemParcel.f167564i;
            kw4Var.f403523t = cgiLqtPlanIndex$PlanItemParcel.f167572t;
            kw4Var.f403522s = cgiLqtPlanIndex$PlanItemParcel.f167571s;
            if (cgiLqtPlanIndex$PlanItemParcel.f167565m != null) {
                gb6 gb6Var = new gb6();
                kw4Var.f403516m = gb6Var;
                CgiLqtPlanIndex$TransTipsItemParcel cgiLqtPlanIndex$TransTipsItemParcel = cgiLqtPlanIndex$PlanItemParcel.f167565m;
                gb6Var.f399765d = cgiLqtPlanIndex$TransTipsItemParcel.f167573d;
                gb6Var.f399766e = cgiLqtPlanIndex$TransTipsItemParcel.f167574e;
            }
            if (cgiLqtPlanIndex$PlanItemParcel.f167566n != null) {
                cf4 cf4Var = new cf4();
                kw4Var.f403517n = cf4Var;
                CgiLqtPlanIndex$MoreRecordsParcel cgiLqtPlanIndex$MoreRecordsParcel = cgiLqtPlanIndex$PlanItemParcel.f167566n;
                cf4Var.f396363d = cgiLqtPlanIndex$MoreRecordsParcel.f167549d;
                cf4Var.f396364e = cgiLqtPlanIndex$MoreRecordsParcel.f167550e;
            }
            if (cgiLqtPlanIndex$PlanItemParcel.f167567o != null) {
                ec4 ec4Var = new ec4();
                kw4Var.f403518o = ec4Var;
                CgiLqtPlanIndex$MngPlanItemParcel cgiLqtPlanIndex$MngPlanItemParcel = cgiLqtPlanIndex$PlanItemParcel.f167567o;
                ec4Var.f398100d = cgiLqtPlanIndex$MngPlanItemParcel.f167546d;
                ec4Var.f398101e = cgiLqtPlanIndex$MngPlanItemParcel.f167547e;
                Iterator it5 = cgiLqtPlanIndex$MngPlanItemParcel.f167548f.iterator();
                while (it5.hasNext()) {
                    kw4Var.f403518o.f398102f.add((Integer) it5.next());
                }
            }
            kw4Var.f403519p = cgiLqtPlanIndex$PlanItemParcel.f167568p;
            kw4Var.f403520q = cgiLqtPlanIndex$PlanItemParcel.f167569q;
            kw4Var.f403521r = cgiLqtPlanIndex$PlanItemParcel.f167570r;
            jw4Var.f402724f.add(kw4Var);
        }
        jw4Var.f402725g = cgiLqtPlanIndex$PlanIndexParcel.f167554g;
        jw4Var.f402726h = cgiLqtPlanIndex$PlanIndexParcel.f167555h;
        if (cgiLqtPlanIndex$PlanIndexParcel.f167556i != null) {
            tc tcVar = new tc();
            jw4Var.f402727i = tcVar;
            CgiLqtPlanIndex$BannerParcel cgiLqtPlanIndex$BannerParcel = cgiLqtPlanIndex$PlanIndexParcel.f167556i;
            tcVar.f410663d = cgiLqtPlanIndex$BannerParcel.f167544d;
            tcVar.f410664e = cgiLqtPlanIndex$BannerParcel.f167545e;
        }
        jw4Var.f402728m = cgiLqtPlanIndex$PlanIndexParcel.f167557m;
        jw4Var.f402729n = cgiLqtPlanIndex$PlanIndexParcel.f167558n;
        return jw4Var;
    }
}
