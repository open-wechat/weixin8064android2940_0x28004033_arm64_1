package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.HBReportNewStruct;
import com.tencent.mm.autogen.mmdata.rpt.LuckyMoneyNewYearReportStruct;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class v4 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ String f190250d;

    /* renamed from: e */
    public final /* synthetic */ p4 f190251e;

    public v4(p4 p4Var, String str) {
        this.f190251e = p4Var;
        this.f190250d = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        Intent intent = new Intent();
        int itemId = menuItem.getItemId();
        p4 p4Var = this.f190251e;
        if (itemId == 0) {
            d4 d4Var = p4Var.f189835a;
            String str = this.f190250d;
            d4.u(d4Var, str);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(18890, 5, 0, str, "", "");
            g0Var.c(28838, 0, 1, 0, 0, 2);
            d4.K(4, 0, p4Var.f189835a.f188448l);
            boolean zFa = ((pb0.p3) ((qb0.f0) bv4.n0.c(qb0.f0.class))).fa();
            d4.q(p4Var.f189835a, "view_clk", zFa);
            if (zFa) {
                g0Var.y(182, 218);
            }
            ((i60.m) ((j60.p) bv4.n0.c(j60.p.class))).getClass();
            jc3.i.ga().a(56);
            return;
        }
        if (itemId != 1) {
            if (itemId != 2) {
                return;
            }
            d4.s(p4Var.f189835a);
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var2.c(11701, 1, 0, 0, 1, 3);
        intent.putExtra("key_username", p4Var.f189835a.E());
        intent.putExtra("key_way", 0);
        intent.putExtra("pay_channel", 11);
        ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
        if (com.tencent.mm.plugin.luckymoney.model.z4.s()) {
            oq4.l.j(p4Var.f189835a.f188446j.g(), "luckymoney", ".ui.LuckyMoneyNewYearSendUI", intent, null);
        } else {
            oq4.l.j(p4Var.f189835a.f188446j.g(), "luckymoney", ".ui.LuckyMoneyNewYearSendUIV2", intent, null);
            LuckyMoneyNewYearReportStruct luckyMoneyNewYearReportStruct = new LuckyMoneyNewYearReportStruct();
            luckyMoneyNewYearReportStruct.f55871e = 1L;
            luckyMoneyNewYearReportStruct.f55870d = 17L;
            luckyMoneyNewYearReportStruct.k();
        }
        g0Var2.c(28838, 0, 1, 0, 0, 3);
        HBReportNewStruct hBReportNewStruct = new HBReportNewStruct();
        hBReportNewStruct.f55579d = 1L;
        hBReportNewStruct.k();
        d4.K(5, 0, p4Var.f189835a.f188448l);
    }
}
