package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GotoCardHomePageEvent;
import com.tencent.mm.plugin.card.model.CardGiftInfo;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class f1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardGiftReceiveUI f89626d;

    public f1(CardGiftReceiveUI cardGiftReceiveUI) {
        this.f89626d = cardGiftReceiveUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardGiftReceiveUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CardGiftReceiveUI cardGiftReceiveUI = this.f89626d;
        if (x8.K0(cardGiftReceiveUI.f89449g.f89296x0)) {
            CardGiftInfo cardGiftInfo = cardGiftReceiveUI.f89449g;
            int i16 = cardGiftInfo.X;
            if (i16 == 1) {
                if ("cardhomepage".equals(cardGiftInfo.Y)) {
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
            } else if (i16 == 2) {
                um1.d.d(cardGiftInfo.H, cardGiftInfo.Z, cardGiftInfo.f89287p0, 1028, 0);
            }
        } else {
            AppCompatActivity context = cardGiftReceiveUI.getContext();
            com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
            aVar.f198335s = cardGiftReceiveUI.f89449g.f89296x0;
            aVar.f198339w = c05.b.a(context).getString(R.string.f46319sg);
            aVar.f198338v = c05.b.a(context).getString(R.string.f45976i4);
            aVar.E = new e1(this);
            aVar.Z = true;
            com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
            g0Var.e(aVar);
            com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
            if (a0Var != null) {
                a0Var.a(g0Var.f198412r);
            }
            g0Var.show();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardGiftReceiveUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
