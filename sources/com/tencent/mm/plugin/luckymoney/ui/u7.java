package com.tencent.mm.plugin.luckymoney.ui;

import wq4.nv2;

/* loaded from: classes10.dex */
public final class u7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewDetailUI f138872a;

    public u7(LuckyMoneyNewDetailUI luckyMoneyNewDetailUI) {
        this.f138872a = luckyMoneyNewDetailUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[getHKRecordList] resp\uff0cerrtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = this.f138872a;
        if (i16 != 0 || fVar.f66521b != 0) {
            tw4.e1.S(luckyMoneyNewDetailUI.getContext(), fVar.f66522c);
            luckyMoneyNewDetailUI.finish();
            return null;
        }
        nv2 nv2Var = (nv2) fVar.f66523d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewDetailUI", "[getHKRecordList] resp\uff0cretcode: %s, retmsg: %s", Integer.valueOf(nv2Var.f406042d), nv2Var.f406043e);
        if (nv2Var.f406042d != 0) {
            tw4.e1.S(luckyMoneyNewDetailUI.getContext(), nv2Var.f406043e);
            luckyMoneyNewDetailUI.finish();
            return null;
        }
        com.tencent.mm.plugin.luckymoney.model.z0 z0VarE = com.tencent.mm.plugin.luckymoney.model.t4.e(nv2Var);
        luckyMoneyNewDetailUI.O2 = z0VarE;
        luckyMoneyNewDetailUI.h7(z0VarE);
        return null;
    }
}
