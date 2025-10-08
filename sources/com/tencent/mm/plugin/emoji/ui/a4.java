package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import com.tencent.mm.feature.emoji.api.s5;
import java.util.ArrayList;
import wq4.af0;

/* loaded from: classes9.dex */
public final class a4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f92497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ af0 f92498e;

    public a4(e4 e4Var, af0 af0Var) {
        this.f92497d = e4Var;
        this.f92498e = af0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder$bind$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        s5 s5Var = (s5) bv4.n0.c(s5.class);
        e4 e4Var = this.f92497d;
        ((com.tencent.mm.feature.emoji.b0) s5Var).Na(e4Var.f92535e, this.f92498e, "", e4Var.f92537g, e4Var.f92542o);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmotionSummaryConvert$EmojiSummaryViewHolder$bind$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
