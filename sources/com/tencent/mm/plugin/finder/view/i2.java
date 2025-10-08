package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import wq4.dt0;
import wq4.wo0;

/* loaded from: classes3.dex */
public final class i2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f124333d;

    /* renamed from: e */
    public final /* synthetic */ l2 f124334e;

    public i2(View view, l2 l2Var) {
        this.f124333d = view;
        this.f124334e = l2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow$initFirstPage$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f124333d;
        TextView textView = (TextView) view2.findViewById(R.id.lks);
        WeImageView weImageView = (WeImageView) view2.findViewById(R.id.lkn);
        l2 l2Var = this.f124334e;
        textView.setTextColor(l2Var.f124536c.getResources().getColor(R.color.m));
        weImageView.setIconColor(l2Var.f124536c.getResources().getColor(R.color.m));
        view2.setBackgroundDrawable(l2Var.f124536c.getResources().getDrawable(R.drawable.vo));
        l2Var.f124544k.setVisibility(8);
        TextView textView2 = l2Var.f124545l;
        textView2.setVisibility(0);
        TextView textView3 = l2Var.f124546m;
        textView3.setVisibility(0);
        Context context = l2Var.f124536c;
        textView2.setText(context.getResources().getString(R.string.cp7));
        textView3.setText(context.getResources().getString(R.string.cp5));
        FlowLayout flowLayout = (FlowLayout) l2Var.getContentView().findViewById(R.id.lko);
        View viewFindViewById = l2Var.getContentView().findViewById(R.id.gdv);
        View viewFindViewById2 = l2Var.getContentView().findViewById(R.id.gdw);
        TextView textView4 = (TextView) l2Var.getContentView().findViewById(R.id.e0j);
        textView4.setVisibility(0);
        l2Var.b(textView4);
        flowLayout.removeAllViews();
        for (Object obj : l2Var.f124538e) {
            dt0 dt0Var = obj instanceof dt0 ? (dt0) obj : null;
            if (dt0Var == null || (string = dt0Var.getString(1)) == null) {
                wo0 wo0Var = obj instanceof wo0 ? (wo0) obj : null;
                String string2 = wo0Var != null ? wo0Var.getString(1) : null;
                string = string2 == null ? "" : string2;
            }
            View viewA = l2Var.a(string, -1);
            flowLayout.addView(viewA);
            viewA.setOnClickListener(new j2(viewA, l2Var, obj, textView4));
        }
        textView4.setOnClickListener(new k2(l2Var));
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "initSecondPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "initSecondPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "initSecondPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow", "initSecondPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderBaseAdFeedbackWindow$initFirstPage$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
