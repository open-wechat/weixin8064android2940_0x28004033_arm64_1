package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class s6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a7 f98811d;

    /* renamed from: e */
    public final /* synthetic */ sf2.y0 f98812e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f98813f;

    public s6(a7 a7Var, sf2.y0 y0Var, c75.s0 s0Var) {
        this.f98811d = a7Var;
        this.f98812e = y0Var;
        this.f98813f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$onBindViewHolder$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f98811d.J(this.f98812e, this.f98813f, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$onBindViewHolder$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
