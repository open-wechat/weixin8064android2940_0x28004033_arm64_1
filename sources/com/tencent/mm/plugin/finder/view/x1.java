package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.List;
import wq4.dt0;

/* loaded from: classes3.dex */
public final class x1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f125290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z1 f125291e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dt0 f125292f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f125293g;

    public x1(View view, z1 z1Var, dt0 dt0Var, TextView textView) {
        this.f125290d = view;
        this.f125291e = z1Var;
        this.f125292f = dt0Var;
        this.f125293g = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow$initSecondPage$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f125290d;
        TextView textView = (TextView) view2.findViewById(R.id.lks);
        WeImageView weImageView = (WeImageView) view2.findViewById(R.id.lkn);
        z1 z1Var = this.f125291e;
        ArrayList arrayList2 = (ArrayList) z1Var.f125410m;
        dt0 reason = this.f125292f;
        if (arrayList2.contains(reason)) {
            textView.setTextColor(z1Var.f125400c.getResources().getColor(R.color.FG_0));
            weImageView.setIconColor(z1Var.f125400c.getResources().getColor(R.color.FG_0));
            view2.setBackgroundDrawable(z1Var.f125400c.getResources().getDrawable(R.drawable.f38325vn));
            ((ArrayList) z1Var.f125410m).remove(reason);
        } else {
            textView.setTextColor(z1Var.f125400c.getResources().getColor(R.color.f35342m));
            weImageView.setIconColor(z1Var.f125400c.getResources().getColor(R.color.f35342m));
            view2.setBackgroundDrawable(z1Var.f125400c.getResources().getDrawable(R.drawable.f38326vo));
            List list = z1Var.f125410m;
            kotlin.jvm.internal.o.f(reason, "$reason");
            ((ArrayList) list).add(reason);
        }
        TextView applyBtn = this.f125293g;
        kotlin.jvm.internal.o.f(applyBtn, "$applyBtn");
        z1Var.b(applyBtn);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow$initSecondPage$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
