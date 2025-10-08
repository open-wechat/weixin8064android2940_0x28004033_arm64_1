package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import wq4.em3;

/* loaded from: classes10.dex */
public class rl implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LuckyMoneyPickEnvelopeUI f138766a;

    public rl(LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI) {
        this.f138766a = luckyMoneyPickEnvelopeUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        em3 em3Var;
        LuckyMoneyPickEnvelopeUI luckyMoneyPickEnvelopeUI = this.f138766a;
        int i16 = luckyMoneyPickEnvelopeUI.f137876w;
        if (i16 < 0 || i16 >= ((ArrayList) luckyMoneyPickEnvelopeUI.f137874u).size()) {
            return;
        }
        em emVar = (em) ((ArrayList) luckyMoneyPickEnvelopeUI.f137874u).get(luckyMoneyPickEnvelopeUI.f137876w);
        if (!emVar.f138237a || (em3Var = emVar.f138238b) == null) {
            return;
        }
        String str = em3Var.f398298f;
        HashMap map = new HashMap();
        map.put("key_red_packet_preview_material_id", str);
        map.put("key_red_packet_preview_scene", "1");
        ((com.tencent.mm.feature.wxpay.j) ((gc0.n) bv4.n0.c(gc0.n.class))).da(luckyMoneyPickEnvelopeUI.getContext(), map);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18892, 3, Integer.valueOf(luckyMoneyPickEnvelopeUI.f137877x + 1), Integer.valueOf(luckyMoneyPickEnvelopeUI.f137876w + 1), luckyMoneyPickEnvelopeUI.L, emVar.f138238b.f398298f, luckyMoneyPickEnvelopeUI.K, Integer.valueOf(luckyMoneyPickEnvelopeUI.f137865o.getItemCount() - 1), Integer.valueOf(luckyMoneyPickEnvelopeUI.R6()), Integer.valueOf(luckyMoneyPickEnvelopeUI.b7()), luckyMoneyPickEnvelopeUI.a7());
    }
}
