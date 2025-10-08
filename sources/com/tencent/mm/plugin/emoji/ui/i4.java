package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class i4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j4 f92618d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ bq.a0 f92619e;

    public i4(j4 j4Var, bq.a0 a0Var) {
        this.f92618d = j4Var;
        this.f92619e = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f92618d.f92631n.invoke(this.f92619e);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
