package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f124292d;

    /* renamed from: e */
    public final /* synthetic */ l2 f124293e;

    public h2(View view, l2 l2Var) {
        this.f124292d = view;
        this.f124293e = l2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow$initFirstPage$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextView textView = (TextView) this.f124292d.findViewById(R.id.lks);
        WeImageView weImageView = (WeImageView) this.f124292d.findViewById(R.id.lkn);
        textView.setTextColor(this.f124293e.f124536c.getResources().getColor(R.color.m));
        weImageView.setIconColor(this.f124293e.f124536c.getResources().getColor(R.color.m));
        this.f124292d.setBackgroundDrawable(this.f124293e.f124536c.getResources().getDrawable(R.drawable.vo));
        rd5.u0 u0Var = rd5.t0.f344539d;
        g2 g2Var = new g2(this.f124293e);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(g2Var, 200L, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow$initFirstPage$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
