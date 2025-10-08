package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.HBReportNewStruct;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class gg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUI f138322d;

    public gg(LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI) {
        this.f138322d = luckyMoneyNewYearSendUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        LuckyMoneyNewYearSendUI luckyMoneyNewYearSendUI = this.f138322d;
        if (id6 == R.id.f42187j43) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13079, 5, 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUI", "mSendBtn click!", null);
            int i16 = LuckyMoneyNewYearSendUI.f137692z1;
            luckyMoneyNewYearSendUI.N6(0);
        } else if (view.getId() == R.id.j46) {
            luckyMoneyNewYearSendUI.finish();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13079, 6, 1);
            luckyMoneyNewYearSendUI.W = new HBReportNewStruct();
            HBReportNewStruct hBReportNewStruct = luckyMoneyNewYearSendUI.W;
            hBReportNewStruct.f55579d = 11L;
            hBReportNewStruct.k();
            luckyMoneyNewYearSendUI.Q6(2);
        } else if (view.getId() == R.id.j3g || view.getId() == R.id.j3o) {
            luckyMoneyNewYearSendUI.W = new HBReportNewStruct();
            HBReportNewStruct hBReportNewStruct2 = luckyMoneyNewYearSendUI.W;
            hBReportNewStruct2.f55579d = 3L;
            hBReportNewStruct2.k();
            LuckyMoneyNewYearSendUI.M6(luckyMoneyNewYearSendUI);
        } else if (view.getId() == R.id.j3k) {
            luckyMoneyNewYearSendUI.U = null;
            luckyMoneyNewYearSendUI.V = null;
            luckyMoneyNewYearSendUI.P6(0);
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_NEW_YEAR_LAST_SEND_EMOJI_MD5_STRING, "");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13079, 3, 1);
            luckyMoneyNewYearSendUI.W = new HBReportNewStruct();
            HBReportNewStruct hBReportNewStruct3 = luckyMoneyNewYearSendUI.W;
            hBReportNewStruct3.f55579d = 5L;
            hBReportNewStruct3.k();
        } else if (view.getId() == R.id.f42184j40) {
            luckyMoneyNewYearSendUI.A.b();
            luckyMoneyNewYearSendUI.O6();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13079, 4, 1);
            luckyMoneyNewYearSendUI.W = new HBReportNewStruct();
            HBReportNewStruct hBReportNewStruct4 = luckyMoneyNewYearSendUI.W;
            hBReportNewStruct4.f55579d = 2L;
            hBReportNewStruct4.k();
        } else if (view.getId() == R.id.f42185j41) {
            ((com.tencent.mm.feature.emoji.x1) ((com.tencent.mm.feature.emoji.api.i6) bv4.n0.c(com.tencent.mm.feature.emoji.api.i6.class))).aa(luckyMoneyNewYearSendUI.f137704q1);
            luckyMoneyNewYearSendUI.T6(false);
            luckyMoneyNewYearSendUI.P6(4);
        } else if (view.getId() == R.id.j3f) {
            LuckyMoneyNewYearSendUI.M6(luckyMoneyNewYearSendUI);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
