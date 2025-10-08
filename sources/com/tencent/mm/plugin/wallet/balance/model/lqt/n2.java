package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.autogen.events.WCPayLqtSaveFetchUIShowDialogEvent;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import java.util.HashMap;
import wq4.g35;
import wq4.gy4;

/* loaded from: classes10.dex */
public class n2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bankcard f167671a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v2 f167672b;

    public n2(v2 v2Var, Bankcard bankcard) {
        this.f167672b = v2Var;
        this.f167671a = bankcard;
    }

    @Override // a65.a
    public Object call(Object obj) {
        g35 g35Var = (g35) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtSaveFetchLogic", "doSaveLqt, prepayid: %s, cashierType: %d", g35Var.f399594f, Integer.valueOf(g35Var.f399597i));
        gy4 gy4Var = g35Var.f399598m;
        Bankcard bankcard = this.f167671a;
        v2 v2Var = this.f167672b;
        if (gy4Var == null) {
            v2Var.f167715n = false;
            ((HashMap) v2Var.f167714m).put(g35Var.f399594f, v2Var.f167704c);
            v2Var.c(g35Var, bankcard);
            return null;
        }
        v2Var.f167716o = g35Var;
        v2Var.f167717p = bankcard;
        e65.b bVarB = e65.u.b();
        v2Var.f167713l = bVarB;
        bVarB.b();
        WCPayLqtSaveFetchUIShowDialogEvent wCPayLqtSaveFetchUIShowDialogEvent = new WCPayLqtSaveFetchUIShowDialogEvent();
        wCPayLqtSaveFetchUIShowDialogEvent.f52289g.f212271c = g35Var.f399598m;
        wCPayLqtSaveFetchUIShowDialogEvent.e();
        return null;
    }
}
