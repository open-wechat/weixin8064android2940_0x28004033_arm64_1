package com.tencent.mm.plugin.luckymoney.ui;

import java.util.ArrayList;
import java.util.Iterator;
import wq4.b50;

/* loaded from: classes10.dex */
public class i4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f138393a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f138394b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyHistoryEnvelopeUI f138395c;

    public i4(LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI, com.tencent.mm.ui.widget.dialog.r3 r3Var, String str) {
        this.f138395c = luckyMoneyHistoryEnvelopeUI;
        this.f138393a = r3Var;
        this.f138394b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "do confirm errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        LuckyMoneyHistoryEnvelopeUI luckyMoneyHistoryEnvelopeUI = this.f138395c;
        if (luckyMoneyHistoryEnvelopeUI.isDestroyed() || luckyMoneyHistoryEnvelopeUI.isFinishing()) {
            return null;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f138393a;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            com.tencent.mm.wallet_core.ui.r1.M(luckyMoneyHistoryEnvelopeUI.getContext(), fVar.f66522c);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyHistoryEnvelopeUI", "retcode: %s", Integer.valueOf(((b50) fVar.f66523d).f395312d));
        b50 b50Var = (b50) fVar.f66523d;
        if (b50Var.f395312d != 0) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(b50Var.f395313e)) {
                return null;
            }
            com.tencent.mm.wallet_core.ui.r1.O(luckyMoneyHistoryEnvelopeUI.getContext(), ((b50) fVar.f66523d).f395313e);
            return null;
        }
        ArrayList arrayList = luckyMoneyHistoryEnvelopeUI.f137444x;
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            c75.c cVar = (c75.c) it.next();
            if ((cVar instanceof f5) && ((f5) cVar).f138257d.f398298f.equals(this.f138394b)) {
                arrayList.remove(cVar);
                break;
            }
            i16++;
        }
        if (i16 < 0) {
            return null;
        }
        luckyMoneyHistoryEnvelopeUI.f137443w.notifyItemRemoved(i16);
        return null;
    }
}
