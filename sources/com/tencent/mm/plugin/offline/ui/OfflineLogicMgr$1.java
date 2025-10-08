package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.autogen.events.WalletPayResultEvent;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes10.dex */
class OfflineLogicMgr$1 extends IListener<WalletPayResultEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PayInfo f143699d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f143700e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfflineLogicMgr$1(a1 a1Var, androidx.lifecycle.y yVar, PayInfo payInfo) {
        super(yVar);
        this.f143700e = a1Var;
        this.f143699d = payInfo;
        this.__eventId = 520089918;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        WalletPayResultEvent walletPayResultEvent = (WalletPayResultEvent) iEvent;
        if (walletPayResultEvent.f52306g.f213973e) {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.OfflineLogicMgr", "WalletPayResultEvent is from kinda, ScanQRCodePay", null);
            return false;
        }
        dead();
        int i16 = walletPayResultEvent.f52306g.f213971c;
        a1 a1Var = this.f143700e;
        if (i16 != 0) {
            if (i16 != -1) {
                return false;
            }
            com.tencent.mm.plugin.offline.q.e();
            ((WalletOfflineCoinPurseUI) a1Var.f143782b).j7();
            return false;
        }
        PayInfo payInfo = this.f143699d;
        nd3.d dVar = new nd3.d(payInfo.f181654m, payInfo.f181649e, payInfo.f181651g);
        rg0.j1.i();
        rg0.j1.n().f345592b.g(dVar);
        com.tencent.mm.plugin.offline.q.e();
        ((WalletOfflineCoinPurseUI) a1Var.f143782b).j7();
        return false;
    }
}
