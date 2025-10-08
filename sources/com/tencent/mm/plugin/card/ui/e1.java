package com.tencent.mm.plugin.card.ui;

import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.autogen.events.GotoCardHomePageEvent;
import com.tencent.mm.plugin.card.model.CardGiftInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes13.dex */
public class e1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f1 f89609d;

    public e1(f1 f1Var) {
        this.f89609d = f1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        f1 f1Var = this.f89609d;
        CardGiftInfo cardGiftInfo = f1Var.f89626d.f89449g;
        int i17 = cardGiftInfo.X;
        if (i17 != 1) {
            if (i17 == 2) {
                um1.d.d(cardGiftInfo.H, cardGiftInfo.Z, cardGiftInfo.f89287p0, 1028, 0);
                return;
            }
            return;
        }
        boolean zEquals = "cardhomepage".equals(cardGiftInfo.Y);
        CardGiftReceiveUI cardGiftReceiveUI = f1Var.f89626d;
        if (zEquals) {
            GotoCardHomePageEvent gotoCardHomePageEvent = new GotoCardHomePageEvent();
            gotoCardHomePageEvent.f51772g.f212420a = cardGiftReceiveUI.getContext();
            gotoCardHomePageEvent.e();
        } else if ("cardhomepage/couponandgiftcard".equals(cardGiftReceiveUI.f89449g.Y)) {
            if (((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_CARD_ENTRANCE_SWITCH_V2_BOOLEAN_SYNC, Boolean.TRUE)).booleanValue()) {
                Intent intent = new Intent();
                intent.putExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1);
                oq4.l.j(cardGiftReceiveUI.getContext(), "card", ".ui.v3.CouponCardListUI", intent, null);
            } else {
                GotoCardHomePageEvent gotoCardHomePageEvent2 = new GotoCardHomePageEvent();
                gotoCardHomePageEvent2.f51772g.f212420a = cardGiftReceiveUI.getContext();
                gotoCardHomePageEvent2.e();
            }
        }
    }
}
