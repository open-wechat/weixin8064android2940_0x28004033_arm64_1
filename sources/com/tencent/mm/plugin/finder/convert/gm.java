package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class gm implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lm f97886d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97887e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.r1 f97888f;

    public gm(lm lmVar, c75.s0 s0Var, sf2.r1 r1Var) {
        this.f97886d = lmVar;
        this.f97887e = s0Var;
        this.f97888f = r1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$refreshDescContent$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lm lmVar = this.f97886d;
        c75.s0 s0Var = this.f97887e;
        sf2.r1 r1Var = this.f97888f;
        lmVar.getClass();
        od.x0(lmVar, s0Var, r1Var, false, 0L, null, 0, 4, lmVar instanceof com.tencent.mm.plugin.finder.feed.lq, 0L, this.f97886d.L(this.f97887e), 0, 1336, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$refreshDescContent$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
