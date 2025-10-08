package com.tencent.mm.plugin.luckymoney.ui;

import wq4.nv2;

/* loaded from: classes10.dex */
public class w1 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyDetailUI f138965a;

    public w1(LuckyMoneyDetailUI luckyMoneyDetailUI) {
        this.f138965a = luckyMoneyDetailUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar == null) {
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "do query detail: errtype: %s, errcode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        int i16 = fVar.f66520a;
        LuckyMoneyDetailUI luckyMoneyDetailUI = this.f138965a;
        if (i16 != 0 || fVar.f66521b != 0) {
            tw4.e1.S(luckyMoneyDetailUI.getContext(), fVar.f66522c);
            luckyMoneyDetailUI.finish();
            return null;
        }
        nv2 nv2Var = (nv2) fVar.f66523d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "do query detail: retcode: %s, retmsg: %s", Integer.valueOf(nv2Var.f406042d), nv2Var.f406043e);
        if (nv2Var.f406042d != 0) {
            tw4.e1.S(luckyMoneyDetailUI.getContext(), nv2Var.f406043e);
            luckyMoneyDetailUI.finish();
            return null;
        }
        com.tencent.mm.plugin.luckymoney.model.z0 z0VarE = com.tencent.mm.plugin.luckymoney.model.t4.e(nv2Var);
        luckyMoneyDetailUI.O2 = z0VarE;
        luckyMoneyDetailUI.c7(z0VarE);
        return null;
    }
}
