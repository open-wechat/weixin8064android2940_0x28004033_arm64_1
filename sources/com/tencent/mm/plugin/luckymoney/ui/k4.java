package com.tencent.mm.plugin.luckymoney.ui;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.em3;
import wq4.le3;

/* loaded from: classes10.dex */
public class k4 implements com.tencent.mm.wallet_core.model.d {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f138470a;

    /* renamed from: b */
    public final /* synthetic */ LuckyMoneyHistoryEnvelopeUI f138471b;

    public k4(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI, com.tencent.mm.ui.widget.dialog.r3 r3Var) {
        this.f138471b = luckyMoneyHistoryEnvelopeUI;
        this.f138470a = r3Var;
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // com.tencent.mm.wallet_core.model.d
    public void b(Object obj, int i16, int i17) {
        ArrayList arrayList;
        le3 le3Var = (le3) obj;
        LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI = this.f138471b;
        if (luckyMoneyHistoryEnvelopeUI.isFinishing() || luckyMoneyHistoryEnvelopeUI.isDestroyed()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "activity has destroyed", null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f138470a;
        if (r3Var != null && r3Var.isShowing()) {
            r3Var.dismiss();
        }
        luckyMoneyHistoryEnvelopeUI.f137441u.N(0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "do get show source net callback", null);
        if (i16 != 0 || i17 != 0 || le3Var == null) {
            com.tencent.mm.wallet_core.ui.r1.M(luckyMoneyHistoryEnvelopeUI.getContext(), "");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "retcode: %s", Integer.valueOf(le3Var.f403999d));
        if (le3Var.f403999d != 0) {
            com.tencent.mm.wallet_core.ui.r1.N(le3Var.f404000e);
            return;
        }
        luckyMoneyHistoryEnvelopeUI.A = le3Var.f404003h == 1;
        luckyMoneyHistoryEnvelopeUI.B = le3Var.f404002g;
        List list = luckyMoneyHistoryEnvelopeUI.f137445y;
        LinkedList linkedList = le3Var.f404005m;
        ((ArrayList) list).addAll(linkedList);
        Iterator it = le3Var.f404001f.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            arrayList = luckyMoneyHistoryEnvelopeUI.f137444x;
            if (!zHasNext) {
                break;
            }
            em3 em3Var = (em3) it.next();
            if (em3Var.f398301i == 1 || em3Var.f398305p == 1 || linkedList.contains(em3Var.f398298f)) {
                f5 f5Var = new f5(luckyMoneyHistoryEnvelopeUI);
                f5Var.f138257d = em3Var;
                arrayList.add(f5Var);
                luckyMoneyHistoryEnvelopeUI.f137443w.notifyDataSetChanged();
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(le3Var.f404009q)) {
            return;
        }
        r5 r5Var = new r5(luckyMoneyHistoryEnvelopeUI);
        r5Var.f138743d = le3Var.f404009q;
        arrayList.add(r5Var);
    }
}
