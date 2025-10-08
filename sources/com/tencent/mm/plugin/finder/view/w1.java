package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.FlowLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.dt0;
import wq4.et0;

/* loaded from: classes3.dex */
public final class w1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f125212d;

    /* renamed from: e */
    public final /* synthetic */ z1 f125213e;

    public w1(View view, z1 z1Var) {
        this.f125212d = view;
        this.f125213e = z1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LinkedList<dt0> list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow$initFirstPage$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f125212d;
        TextView textView = (TextView) view2.findViewById(R.id.lks);
        WeImageView weImageView = (WeImageView) view2.findViewById(R.id.lkn);
        z1 z1Var = this.f125213e;
        textView.setTextColor(z1Var.f125400c.getResources().getColor(R.color.m));
        weImageView.setIconColor(z1Var.f125400c.getResources().getColor(R.color.m));
        view2.setBackgroundDrawable(z1Var.f125400c.getResources().getDrawable(R.drawable.vo));
        z1Var.f125407j.setVisibility(8);
        TextView textView2 = z1Var.f125408k;
        textView2.setVisibility(0);
        TextView textView3 = z1Var.f125409l;
        textView3.setVisibility(0);
        Context context = z1Var.f125400c;
        textView2.setText(context.getResources().getString(R.string.cp7));
        textView3.setText(context.getResources().getString(R.string.cp5));
        FlowLayout flowLayout = (FlowLayout) z1Var.getContentView().findViewById(R.id.lko);
        View viewFindViewById = z1Var.getContentView().findViewById(R.id.gdv);
        View viewFindViewById2 = z1Var.getContentView().findViewById(R.id.gdw);
        TextView textView4 = (TextView) z1Var.getContentView().findViewById(R.id.e0j);
        textView4.setVisibility(0);
        z1Var.b(textView4);
        flowLayout.removeAllViews();
        et0 et0Var = z1Var.f125404g;
        if (et0Var != null && (list = et0Var.getList(6)) != null) {
            for (dt0 dt0Var : list) {
                String string = dt0Var.getString(1);
                if (string == null) {
                    string = "";
                }
                View viewA = z1Var.a(string, -1);
                flowLayout.addView(viewA);
                viewA.setOnClickListener(new x1(viewA, z1Var, dt0Var, textView4));
            }
        }
        textView4.setOnClickListener(new y1(z1Var));
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "initSecondPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "initSecondPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "initSecondPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow", "initSecondPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderAdFeedbackWindow$initFirstPage$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
