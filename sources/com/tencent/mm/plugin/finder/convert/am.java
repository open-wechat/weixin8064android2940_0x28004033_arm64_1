package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class am implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lm f97380d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97381e;

    public am(lm lmVar, c75.s0 s0Var) {
        this.f97380d = lmVar;
        this.f97381e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f97381e;
        Object obj = s0Var.f20435i;
        kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
        kotlin.jvm.internal.o.d(view);
        this.f97380d.h0(s0Var, (BaseFinderFeed) obj, view, 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderLongVideoConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
