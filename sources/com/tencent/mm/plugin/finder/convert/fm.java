package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class fm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lm f97793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f97794e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97795f;

    public fm(lm lmVar, sf2.r1 r1Var, c75.s0 s0Var) {
        this.f97793d = lmVar;
        this.f97794e = r1Var;
        this.f97795f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$refreshDescContent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        sf2.r1 r1Var = this.f97794e;
        lm lmVar = this.f97793d;
        if (lmVar.B(r1Var)) {
            lm lmVar2 = this.f97793d;
            c75.s0 s0Var = this.f97795f;
            sf2.r1 r1Var2 = this.f97794e;
            lmVar2.getClass();
            od.x0(lmVar2, s0Var, r1Var2, false, 0L, null, 0, 4, lmVar2 instanceof com.tencent.mm.plugin.finder.feed.lq, 0L, lmVar.L(this.f97795f), 0, 1336, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$refreshDescContent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
