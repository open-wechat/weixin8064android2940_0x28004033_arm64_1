package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class jn implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn f138448d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ on f138449e;

    public jn(rn rnVar, on onVar) {
        this.f138448d = rnVar;
        this.f138449e = onVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUIRedDotUIC$doShowUpdateRedDotStyle$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f138448d.dismiss();
        on onVar = this.f138449e;
        AppCompatActivity activity = onVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI");
        ((LuckyMoneyPickEnvelopeUI) activity).Z6(28);
        AppCompatActivity activity2 = onVar.getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI");
        ((LuckyMoneyPickEnvelopeUI) activity2).U6();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUIRedDotUIC$doShowUpdateRedDotStyle$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
