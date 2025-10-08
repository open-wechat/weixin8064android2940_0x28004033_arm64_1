package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class v1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f125157d;

    /* renamed from: e */
    public final /* synthetic */ z1 f125158e;

    public v1(View view, z1 z1Var) {
        this.f125157d = view;
        this.f125158e = z1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow$initFirstPage$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextView textView = (TextView) this.f125157d.findViewById(R.id.lks);
        WeImageView weImageView = (WeImageView) this.f125157d.findViewById(R.id.lkn);
        textView.setTextColor(this.f125158e.f125400c.getResources().getColor(R.color.m));
        weImageView.setIconColor(this.f125158e.f125400c.getResources().getColor(R.color.m));
        this.f125157d.setBackgroundDrawable(this.f125158e.f125400c.getResources().getDrawable(R.drawable.vo));
        rd5.u0 u0Var = rd5.t0.f344539d;
        u1 u1Var = new u1(this.f125158e);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(u1Var, 200L, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow$initFirstPage$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
