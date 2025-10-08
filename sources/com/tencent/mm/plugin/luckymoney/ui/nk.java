package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.HashMap;
import wq4.em3;

/* loaded from: classes10.dex */
public final class nk implements com.tencent.mm.wallet_core.ui.z {

    /* renamed from: a */
    public final /* synthetic */ ok f138610a;

    /* renamed from: b */
    public final /* synthetic */ int f138611b;

    public nk(ok okVar, int i16) {
        this.f138610a = okVar;
        this.f138611b = i16;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public final void onClick(View view) {
        HashMap map = new HashMap();
        ok okVar = this.f138610a;
        em3 em3Var = okVar.f138641d;
        if (em3Var == null) {
            kotlin.jvm.internal.o.o("hbEnvelopSource");
            throw null;
        }
        String str = em3Var.f398298f;
        if (str == null) {
            str = "";
        }
        map.put("key_red_packet_preview_material_id", str);
        map.put("key_red_packet_preview_scene", "1");
        StringBuilder sb6 = new StringBuilder("click preview \uff1a ");
        em3 em3Var2 = okVar.f138641d;
        if (em3Var2 == null) {
            kotlin.jvm.internal.o.o("hbEnvelopSource");
            throw null;
        }
        sb6.append(em3Var2.f398298f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeItemDetailUI", sb6.toString(), null);
        int intExtra = okVar.getIntent().getIntExtra("key_source_original_pos", -1);
        String stringExtra = okVar.getIntent().getStringExtra("key_source_original_coverid");
        String stringExtra2 = okVar.getIntent().getStringExtra("key_source_sessionid");
        int intExtra2 = okVar.getIntent().getIntExtra("key_source_cover_count", 0);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[8];
        objArr[0] = 3;
        objArr[1] = Integer.valueOf(intExtra + 1);
        objArr[2] = Integer.valueOf(this.f138611b + 1);
        objArr[3] = stringExtra;
        em3 em3Var3 = okVar.f138641d;
        if (em3Var3 == null) {
            kotlin.jvm.internal.o.o("hbEnvelopSource");
            throw null;
        }
        objArr[4] = em3Var3.f398298f;
        objArr[5] = stringExtra2;
        objArr[6] = Integer.valueOf(intExtra2);
        objArr[7] = 2;
        g0Var.c(18892, objArr);
        ((com.tencent.mm.feature.wxpay.j) ((gc0.n) bv4.n0.c(gc0.n.class))).da(okVar.getContext(), map);
    }
}
