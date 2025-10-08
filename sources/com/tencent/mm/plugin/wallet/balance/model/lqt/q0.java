package com.tencent.mm.plugin.wallet.balance.model.lqt;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.WCPayLqtSaveFetchUIShowDialogEvent;
import wq4.vm4;

/* loaded from: classes10.dex */
public class q0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f167681a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e65.b f167682b;

    public q0(s0 s0Var, int i16, e65.b bVar) {
        this.f167681a = i16;
        this.f167682b = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDetailInteractor", "lqtOnClickPurchase end, errType: %s, errCode: %s", Integer.valueOf(fVar.f66520a), Integer.valueOf(fVar.f66521b));
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            if (((vm4) fVar.f66523d).A != null) {
                WCPayLqtSaveFetchUIShowDialogEvent wCPayLqtSaveFetchUIShowDialogEvent = new WCPayLqtSaveFetchUIShowDialogEvent();
                wCPayLqtSaveFetchUIShowDialogEvent.f52289g.f212269a = ((vm4) fVar.f66523d).A;
                wCPayLqtSaveFetchUIShowDialogEvent.e();
            }
            b3.c(((vm4) fVar.f66523d).B);
            l0 l0Var = l0.f167643q;
            l0Var.e(((vm4) fVar.f66523d).f412636f, true, false, "");
            l0Var.f((vm4) fVar.f66523d, this.f167681a);
        } else {
            co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.l0g), 1).show();
        }
        this.f167682b.resume();
        return null;
    }
}
