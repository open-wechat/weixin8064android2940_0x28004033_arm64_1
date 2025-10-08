package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class in implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ on f138416d;

    public in(on onVar) {
        this.f138416d = onVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUIRedDotUIC$doShowNewRedDotStyle$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppCompatActivity activity = this.f138416d.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeUI");
        ((LuckyMoneyPickEnvelopeUI) activity).U6();
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUIRedDotUIC$doShowNewRedDotStyle$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
