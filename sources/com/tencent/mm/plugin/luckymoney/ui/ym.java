package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class ym implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ em f139074d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hn f139075e;

    public ym(hn hnVar, em emVar) {
        this.f139075e = hnVar;
        this.f139074d = emVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f139075e.o(this.f139074d.f138238b, true);
        ie0.a.h(this, "com/tencent/mm/plugin/luckymoney/ui/LuckyMoneyPickEnvelopeUI$NormalVH$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
