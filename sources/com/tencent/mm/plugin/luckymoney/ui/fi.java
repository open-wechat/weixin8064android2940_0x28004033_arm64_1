package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.plugin.wallet.api.LuckyMoneyNewYearStateInfo;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class fi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f138276d;

    /* renamed from: e */
    public final /* synthetic */ LuckyMoneyNewYearStateReceiveUI f138277e;

    public fi(String str, LuckyMoneyNewYearStateReceiveUI luckyMoneyNewYearStateReceiveUI) {
        this.f138276d = str;
        this.f138277e = luckyMoneyNewYearStateReceiveUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearStateReceiveUI$updateViewRec$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyNewYearStateReceiveUI", "click StatusLayout", null);
        s44.c1 c1Var = new s44.c1();
        ArrayList arrayList2 = new ArrayList();
        e64.j0 j0Var = new e64.j0();
        j0Var.f219189d = "3";
        j0Var.f219191f = "https://support.weixin.qq.com/security/readtemplate?t=w_security_center_website/upgrade&scene=1#wechat_redirect";
        arrayList2.add(j0Var);
        c1Var.b(this.f138276d);
        c1Var.f("red_packet_2022@inner");
        LuckyMoneyNewYearStateReceiveUI luckyMoneyNewYearStateReceiveUI = this.f138277e;
        LuckyMoneyNewYearStateInfo luckyMoneyNewYearStateInfo = luckyMoneyNewYearStateReceiveUI.A;
        if (luckyMoneyNewYearStateInfo == null) {
            kotlin.jvm.internal.o.o("info");
            throw null;
        }
        s44.d1 d1Var = c1Var.f351811a;
        e64.b0 b0Var = d1Var.f218980d;
        b0Var.f219019h = luckyMoneyNewYearStateInfo.f167539p;
        if (luckyMoneyNewYearStateInfo == null) {
            kotlin.jvm.internal.o.o("info");
            throw null;
        }
        b0Var.f219021m = luckyMoneyNewYearStateInfo.f167540q;
        if (luckyMoneyNewYearStateInfo == null) {
            kotlin.jvm.internal.o.o("info");
            throw null;
        }
        b0Var.f219030v = luckyMoneyNewYearStateInfo.f167541r;
        if (luckyMoneyNewYearStateInfo == null) {
            kotlin.jvm.internal.o.o("info");
            throw null;
        }
        b0Var.f219031w = luckyMoneyNewYearStateInfo.f167542s;
        if (luckyMoneyNewYearStateInfo == null) {
            kotlin.jvm.internal.o.o("info");
            throw null;
        }
        c1Var.h(luckyMoneyNewYearStateInfo.f167543t);
        LuckyMoneyNewYearStateInfo luckyMoneyNewYearStateInfo2 = luckyMoneyNewYearStateReceiveUI.A;
        if (luckyMoneyNewYearStateInfo2 == null) {
            kotlin.jvm.internal.o.o("info");
            throw null;
        }
        c1Var.g(luckyMoneyNewYearStateInfo2.f167538o);
        d1Var.f218980d.f219017f = 2;
        c1Var.c(arrayList2);
        ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).ga(luckyMoneyNewYearStateReceiveUI.getContext(), d1Var);
        Intent intent = new Intent();
        intent.putExtra("msg", "send state and close");
        luckyMoneyNewYearStateReceiveUI.setResult(-1, intent);
        luckyMoneyNewYearStateReceiveUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyNewYearStateReceiveUI$updateViewRec$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
