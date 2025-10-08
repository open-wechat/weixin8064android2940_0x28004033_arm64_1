package com.tencent.mm.plugin.luckymoney.ui;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes10.dex */
public final class mk implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ok f138581d;

    public mk(ok okVar) {
        this.f138581d = okVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ok okVar = this.f138581d;
        TextView textView = okVar.f138646i;
        if (textView == null) {
            kotlin.jvm.internal.o.o("tempLabelTv");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        AppCompatActivity activity = okVar.getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeItemDetailUINew");
        int i16 = ((LuckyMoneyPickEnvelopeItemDetailUINew) activity).f137850n;
        AppCompatActivity activity2 = okVar.getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyPickEnvelopeItemDetailUINew");
        int i17 = i16 - ((LuckyMoneyPickEnvelopeItemDetailUINew) activity2).f137851o;
        TextView textView2 = okVar.f138646i;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("tempLabelTv");
            throw null;
        }
        layoutParams2.topMargin = i17 - textView2.getHeight();
        TextView textView3 = okVar.f138646i;
        if (textView3 != null) {
            textView3.setLayoutParams(layoutParams2);
        } else {
            kotlin.jvm.internal.o.o("tempLabelTv");
            throw null;
        }
    }
}
