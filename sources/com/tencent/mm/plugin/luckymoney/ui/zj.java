package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class zj implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ak f139110d;

    public zj(ak akVar) {
        this.f139110d = akVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeItemDetailDecorationDefaultUIC$updateConfirmBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeItemDetailUI", "click confirmbtn", null);
        Intent intent = new Intent();
        ak akVar = this.f139110d;
        AppCompatActivity activity = akVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeItemDetailUINew");
        intent.putExtra("key_source_materialId", ((LuckyMoneyPickEnvelopeItemDetailUINew) activity).f137846g);
        AppCompatActivity activity2 = akVar.getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeItemDetailUINew");
        intent.putExtra("key_source_material_flag", ((LuckyMoneyPickEnvelopeItemDetailUINew) activity2).f137847h);
        AppCompatActivity activity3 = akVar.getActivity();
        kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeItemDetailUINew");
        intent.putExtra("key_source_timelimit_promo_signature", ((LuckyMoneyPickEnvelopeItemDetailUINew) activity3).f137848i);
        akVar.getActivity().setResult(-1, intent);
        akVar.getActivity().finish();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeItemDetailDecorationDefaultUIC$updateConfirmBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
