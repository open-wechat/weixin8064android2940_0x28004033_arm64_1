package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.HBReportNewStruct;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class ug implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyNewYearSendUIV2 f138887d;

    public ug(LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2) {
        this.f138887d = luckyMoneyNewYearSendUIV2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int id6 = view.getId();
        LuckyMoneyNewYearSendUIV2 luckyMoneyNewYearSendUIV2 = this.f138887d;
        if (id6 == R.id.f42187j43 || view.getId() == R.id.j4_) {
            int i16 = LuckyMoneyNewYearSendUIV2.E2;
            luckyMoneyNewYearSendUIV2.Y6(5);
            if (luckyMoneyNewYearSendUIV2.f137739k2 == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "mSendBtn click, but need wait upload voice result", null);
                luckyMoneyNewYearSendUIV2.f137747o2 = true;
                luckyMoneyNewYearSendUIV2.e7();
                View view2 = luckyMoneyNewYearSendUIV2.f137736i;
                if (view2 != null) {
                    view2.postDelayed(new tg(this), 10000L);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "mSendBtn click!", null);
                luckyMoneyNewYearSendUIV2.R6(0);
            }
        } else if (view.getId() == R.id.j46) {
            luckyMoneyNewYearSendUIV2.finish();
            int i17 = LuckyMoneyNewYearSendUIV2.E2;
            luckyMoneyNewYearSendUIV2.Y6(6);
            luckyMoneyNewYearSendUIV2.S1 = new HBReportNewStruct();
            HBReportNewStruct hBReportNewStruct = luckyMoneyNewYearSendUIV2.S1;
            hBReportNewStruct.f55579d = 11L;
            hBReportNewStruct.k();
            luckyMoneyNewYearSendUIV2.a7(2);
        } else if (view.getId() == R.id.j3g || view.getId() == R.id.j3o || view.getId() == R.id.j3v) {
            luckyMoneyNewYearSendUIV2.S1 = new HBReportNewStruct();
            HBReportNewStruct hBReportNewStruct2 = luckyMoneyNewYearSendUIV2.S1;
            hBReportNewStruct2.f55579d = 3L;
            hBReportNewStruct2.k();
            LuckyMoneyNewYearSendUIV2.N6(luckyMoneyNewYearSendUIV2);
        } else if (view.getId() == R.id.j3k || view.getId() == R.id.j3l) {
            luckyMoneyNewYearSendUIV2.Q1 = null;
            luckyMoneyNewYearSendUIV2.R1 = null;
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HONGBAO_NEW_YEAR_LAST_SEND_EMOJI_MD5_NEW_STRING, "");
            luckyMoneyNewYearSendUIV2.T6();
            luckyMoneyNewYearSendUIV2.Y6(3);
            luckyMoneyNewYearSendUIV2.S1 = new HBReportNewStruct();
            HBReportNewStruct hBReportNewStruct3 = luckyMoneyNewYearSendUIV2.S1;
            hBReportNewStruct3.f55579d = 5L;
            hBReportNewStruct3.k();
        } else if (view.getId() == R.id.f42184j40 || view.getId() == R.id.f42149iy0 || view.getId() == R.id.j4b) {
            luckyMoneyNewYearSendUIV2.G.b();
            luckyMoneyNewYearSendUIV2.S6();
            luckyMoneyNewYearSendUIV2.T6();
            luckyMoneyNewYearSendUIV2.Y6(4);
            luckyMoneyNewYearSendUIV2.S1 = new HBReportNewStruct();
            HBReportNewStruct hBReportNewStruct4 = luckyMoneyNewYearSendUIV2.S1;
            hBReportNewStruct4.f55579d = 2L;
            hBReportNewStruct4.k();
        } else if (view.getId() == R.id.f42185j41) {
            ((com.tencent.mm.feature.emoji.x1) ((com.tencent.mm.feature.emoji.api.i6) bv4.n0.c(com.tencent.mm.feature.emoji.api.i6.class))).aa(luckyMoneyNewYearSendUIV2.f137728b2);
            luckyMoneyNewYearSendUIV2.g7(false);
            luckyMoneyNewYearSendUIV2.U6(3);
        } else if (view.getId() == R.id.j3f) {
            LuckyMoneyNewYearSendUIV2.N6(luckyMoneyNewYearSendUIV2);
        } else if (view.getId() == R.id.r3p) {
            int i18 = LuckyMoneyNewYearSendUIV2.E2;
            luckyMoneyNewYearSendUIV2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearSendUIV2", "showVoiceOperateSheet", null);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) luckyMoneyNewYearSendUIV2, 1, false);
            i1Var.f198461i = new vg(luckyMoneyNewYearSendUIV2);
            i1Var.f198469q = new wg(luckyMoneyNewYearSendUIV2);
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearSendUIV2$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
