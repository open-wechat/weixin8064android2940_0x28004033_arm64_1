package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.uc2;
import wq4.wc2;

/* loaded from: classes.dex */
public final class rt implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bu f127680d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f127681e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f127682f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127683g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ wc2 f127684h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ uc2 f127685i;

    public rt(bu buVar, View view, View view2, c75.s0 s0Var, wc2 wc2Var, uc2 uc2Var) {
        this.f127680d = buVar;
        this.f127681e = view;
        this.f127682f = view2;
        this.f127683g = s0Var;
        this.f127684h = wc2Var;
        this.f127685i = uc2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC$refreshHeaderLayout$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bu buVar = this.f127680d;
        View likeLayout = this.f127681e;
        kotlin.jvm.internal.o.f(likeLayout, "$likeLayout");
        bu.r4(buVar, likeLayout, true, null, true, 4, null);
        this.f127682f.setEnabled(false);
        likeLayout.setEnabled(false);
        c75.s0 s0Var = this.f127683g;
        String string = s0Var.f20431e.getString(R.string.hsa);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        this.f127680d.E3(s0Var, this.f127684h, this.f127685i, string);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderNpsSurveyUIC$refreshHeaderLayout$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
