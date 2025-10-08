package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import wq4.af0;

/* loaded from: classes9.dex */
public final class f2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f97738d;

    /* renamed from: e */
    public final /* synthetic */ sf2.n0 f97739e;

    /* renamed from: f */
    public final /* synthetic */ g2 f97740f;

    public f2(c75.s0 s0Var, sf2.n0 n0Var, g2 g2Var) {
        this.f97738d = s0Var;
        this.f97739e = n0Var;
        this.f97740f = g2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderEmojiSingleConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.feature.emoji.api.s5 s5Var = (com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class);
        Context context = this.f97738d.f20431e;
        af0 af0Var = this.f97739e.f355480d;
        g2 g2Var = this.f97740f;
        ((com.tencent.mm.feature.emoji.b0) s5Var).Na(context, af0Var, g2Var.f97824e, g2Var.f97825f, g2Var.f97826g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderEmojiSingleConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
