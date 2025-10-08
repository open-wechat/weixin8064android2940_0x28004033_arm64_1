package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.uc2;
import wq4.wc2;

/* loaded from: classes.dex */
public final class qt implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f127528d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f127529e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f127530f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127531g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ wc2 f127532h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ uc2 f127533i;

    public qt(bu buVar, View view, View view2, c75.s0 s0Var, wc2 wc2Var, uc2 uc2Var) {
        this.f127528d = buVar;
        this.f127529e = view;
        this.f127530f = view2;
        this.f127531g = s0Var;
        this.f127532h = wc2Var;
        this.f127533i = uc2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC$refreshHeaderLayout$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bu buVar = this.f127528d;
        View dislikeLayout = this.f127529e;
        kotlin.jvm.internal.o.f(dislikeLayout, "$dislikeLayout");
        bu.r4(buVar, dislikeLayout, true, null, false, 4, null);
        dislikeLayout.setEnabled(false);
        this.f127530f.setEnabled(false);
        c75.s0 s0Var = this.f127531g;
        String string = s0Var.f20431e.getString(R.string.hs_);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f127528d.E3(s0Var, this.f127532h, this.f127533i, string);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC$refreshHeaderLayout$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
