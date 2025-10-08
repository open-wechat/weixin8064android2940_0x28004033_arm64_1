package com.tencent.mm.plugin.finder.view;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ql implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f124862d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f124863e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f124864f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f124865g;

    public ql(View view, long j16, kotlin.jvm.internal.g0 g0Var, ConstraintLayout constraintLayout) {
        this.f124862d = view;
        this.f124863e = j16;
        this.f124864f = g0Var;
        this.f124865g = constraintLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfile$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f124862d;
        String string = view2.getContext().getString(R.string.f46365tr);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        pl plVar = new pl(view2, this.f124863e, this.f124864f);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(this.f124865g.getContext(), 1, false);
        i1Var.f198461i = new sl(view2, string);
        i1Var.f198469q = new tl(plVar);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfile$1$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
