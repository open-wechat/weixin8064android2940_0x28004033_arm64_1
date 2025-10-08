package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;
import wq4.af0;

/* loaded from: classes9.dex */
public final class z1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99358d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ af0 f99359e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c2 f99360f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f99361g;

    public z1(c75.s0 s0Var, af0 af0Var, c2 c2Var, String str) {
        this.f99358d = s0Var;
        this.f99359e = af0Var;
        this.f99360f = c2Var;
        this.f99361g = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderEmojiForAllConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((com.tencent.mm.feature.emoji.b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Na(this.f99358d.f20431e, this.f99359e, this.f99360f.f97482f, 56, this.f99361g);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderEmojiForAllConvert$onBindViewHolder$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
