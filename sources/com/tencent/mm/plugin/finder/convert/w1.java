package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;
import wq4.fa0;

/* loaded from: classes9.dex */
public final class w1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fa0 f99134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x1 f99135e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y1 f99136f;

    public w1(fa0 fa0Var, x1 x1Var, y1 y1Var) {
        this.f99134d = fa0Var;
        this.f99135e = x1Var;
        this.f99136f = y1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderEmojiDesignerIPSetListConvert$onBindViewHolder$3$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vj.a0 a0Var = new vj.a0(this.f99134d);
        a0Var.f383170a = 57;
        String str = this.f99135e.f99212d;
        kotlin.jvm.internal.o.g(str, "<set-?>");
        a0Var.f383126g = str;
        a0Var.f383127h = 60;
        a0Var.f383125f = this.f99136f.f99285e;
        com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
        if (p6Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderEmojiDesignerIPSetListConvert", "unable to get emoticon liteapp feature service", null);
        } else {
            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(view.getContext(), a0Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderEmojiDesignerIPSetListConvert$onBindViewHolder$3$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
