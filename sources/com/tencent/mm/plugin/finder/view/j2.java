package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class j2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f124415d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f124416e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f124417f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f124418g;

    public j2(View view, l2 l2Var, Object obj, TextView textView) {
        this.f124415d = view;
        this.f124416e = l2Var;
        this.f124417f = obj;
        this.f124418g = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow$initSecondPage$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f124415d;
        TextView textView = (TextView) view2.findViewById(R.id.lks);
        WeImageView weImageView = (WeImageView) view2.findViewById(R.id.lkn);
        l2 l2Var = this.f124416e;
        ArrayList arrayList2 = (ArrayList) l2Var.f124547n;
        Object obj = this.f124417f;
        if (arrayList2.contains(obj)) {
            textView.setTextColor(l2Var.f124536c.getResources().getColor(R.color.FG_0));
            weImageView.setIconColor(l2Var.f124536c.getResources().getColor(R.color.FG_0));
            view2.setBackgroundDrawable(l2Var.f124536c.getResources().getDrawable(R.drawable.f38325vn));
            ((ArrayList) l2Var.f124547n).remove(obj);
        } else {
            textView.setTextColor(l2Var.f124536c.getResources().getColor(R.color.f35342m));
            weImageView.setIconColor(l2Var.f124536c.getResources().getColor(R.color.f35342m));
            view2.setBackgroundDrawable(l2Var.f124536c.getResources().getDrawable(R.drawable.f38326vo));
            ((ArrayList) l2Var.f124547n).add(obj);
        }
        TextView applyBtn = this.f124418g;
        kotlin.jvm.internal.o.f(applyBtn, "$applyBtn");
        l2Var.b(applyBtn);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow$initSecondPage$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
