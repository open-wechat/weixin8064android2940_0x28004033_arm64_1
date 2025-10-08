package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class f4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j4 f92558d;

    /* renamed from: e */
    public final /* synthetic */ bq.a0 f92559e;

    public f4(j4 j4Var, bq.a0 a0Var) {
        this.f92558d = j4Var;
        this.f92559e = a0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f92558d.f92631n.invoke(this.f92559e);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
