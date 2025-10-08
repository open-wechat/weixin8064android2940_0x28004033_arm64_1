package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.List;
import wq4.dt0;

/* loaded from: classes2.dex */
public final class tg implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f125083d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vg f125084e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ dt0 f125085f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f125086g;

    public tg(View view, vg vgVar, dt0 dt0Var, TextView textView) {
        this.f125083d = view;
        this.f125084e = vgVar;
        this.f125085f = dt0Var;
        this.f125086g = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow$initSecondPage$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f125083d;
        TextView textView = (TextView) view2.findViewById(R.id.lks);
        WeImageView weImageView = (WeImageView) view2.findViewById(R.id.lkn);
        vg vgVar = this.f125084e;
        ArrayList arrayList2 = (ArrayList) vgVar.f125187k;
        dt0 reason = this.f125085f;
        if (arrayList2.contains(reason)) {
            textView.setTextColor(vgVar.f125179c.getResources().getColor(R.color.FG_0));
            weImageView.setIconColor(vgVar.f125179c.getResources().getColor(R.color.FG_0));
            view2.setBackgroundDrawable(vgVar.f125179c.getResources().getDrawable(R.drawable.f38325vn));
            ((ArrayList) vgVar.f125187k).remove(reason);
        } else {
            textView.setTextColor(vgVar.f125179c.getResources().getColor(R.color.f35342m));
            weImageView.setIconColor(vgVar.f125179c.getResources().getColor(R.color.f35342m));
            view2.setBackgroundDrawable(vgVar.f125179c.getResources().getDrawable(R.drawable.f38326vo));
            List list = vgVar.f125187k;
            kotlin.jvm.internal.o.f(reason, "$reason");
            ((ArrayList) list).add(reason);
        }
        TextView applyBtn = this.f125086g;
        kotlin.jvm.internal.o.f(applyBtn, "$applyBtn");
        vgVar.b(applyBtn);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow$initSecondPage$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
