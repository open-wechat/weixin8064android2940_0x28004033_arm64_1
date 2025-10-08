package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.HBReportNewStruct;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class of implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f138634d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyNewYearReceiveUIV2 f138635e;

    public of(LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2, String str) {
        this.f138635e = luckyMoneyNewYearReceiveUIV2;
        this.f138634d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearReceiveUIV2", "click StatusLayout", null);
        int i16 = LuckyMoneyNewYearReceiveUIV2.S1;
        LuckyMoneyNewYearReceiveUIV2 luckyMoneyNewYearReceiveUIV2 = this.f138635e;
        luckyMoneyNewYearReceiveUIV2.U6(11);
        HBReportNewStruct hBReportNewStruct = new HBReportNewStruct();
        hBReportNewStruct.f55579d = 15L;
        hBReportNewStruct.k();
        com.tencent.mm.plugin.luckymoney.model.f4 f4Var = luckyMoneyNewYearReceiveUIV2.W;
        String str = f4Var.f136622h;
        String str2 = f4Var.f136623i;
        if (luckyMoneyNewYearReceiveUIV2.f137675t1) {
            str = f4Var.f136628q;
            str2 = f4Var.f136629r;
        }
        s44.c1 c1Var = new s44.c1();
        ArrayList arrayList2 = new ArrayList();
        e64.j0 j0Var = new e64.j0();
        j0Var.f219189d = "3";
        j0Var.f219191f = "https://support.weixin.qq.com/security/readtemplate?t=w_security_center_website/upgrade&scene=1#wechat_redirect";
        arrayList2.add(j0Var);
        c1Var.b(this.f138634d);
        c1Var.f("red_packet_2022@inner");
        s44.d1 d1Var = c1Var.f351811a;
        e64.b0 b0Var = d1Var.f218980d;
        b0Var.f219019h = str;
        b0Var.f219021m = str2;
        com.tencent.mm.plugin.luckymoney.model.f4 f4Var2 = luckyMoneyNewYearReceiveUIV2.W;
        b0Var.f219030v = f4Var2.f136624m;
        b0Var.f219031w = f4Var2.f136625n;
        c1Var.h(f4Var2.f136626o);
        c1Var.g(luckyMoneyNewYearReceiveUIV2.W.f136620f);
        d1Var.f218980d.f219017f = 2;
        c1Var.c(arrayList2);
        ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).ga(luckyMoneyNewYearReceiveUIV2.getContext(), d1Var);
        luckyMoneyNewYearReceiveUIV2.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearReceiveUIV2$25", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
