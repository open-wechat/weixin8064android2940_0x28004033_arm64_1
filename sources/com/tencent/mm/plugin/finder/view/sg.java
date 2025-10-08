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
import wq4.jt0;

/* loaded from: classes2.dex */
public final class sg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f125003d;

    /* renamed from: e */
    public final /* synthetic */ vg f125004e;

    public sg(View view, vg vgVar) {
        this.f125003d = view;
        this.f125004e = vgVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        LinkedList<dt0> list;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow$initFirstPage$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f125003d;
        TextView textView = (TextView) view2.findViewById(R.id.lks);
        WeImageView weImageView = (WeImageView) view2.findViewById(R.id.lkn);
        vg vgVar = this.f125004e;
        textView.setTextColor(vgVar.f125179c.getResources().getColor(R.color.m));
        weImageView.setIconColor(vgVar.f125179c.getResources().getColor(R.color.m));
        view2.setBackgroundDrawable(vgVar.f125179c.getResources().getDrawable(R.drawable.vo));
        vgVar.f125184h.setVisibility(8);
        TextView textView2 = vgVar.f125185i;
        textView2.setVisibility(0);
        TextView textView3 = vgVar.f125186j;
        textView3.setVisibility(0);
        Context context = vgVar.f125179c;
        textView2.setText(context.getResources().getString(R.string.cp7));
        textView3.setText(context.getResources().getString(R.string.cp5));
        FlowLayout flowLayout = (FlowLayout) vgVar.getContentView().findViewById(R.id.lko);
        View viewFindViewById = vgVar.getContentView().findViewById(R.id.gdv);
        View viewFindViewById2 = vgVar.getContentView().findViewById(R.id.gdw);
        TextView textView4 = (TextView) vgVar.getContentView().findViewById(R.id.e0j);
        textView4.setVisibility(0);
        vgVar.b(textView4);
        flowLayout.removeAllViews();
        jt0 jt0Var = vgVar.f125182f;
        if (jt0Var != null && (list = jt0Var.getList(1)) != null) {
            for (dt0 dt0Var : list) {
                String string = dt0Var.getString(1);
                if (string == null) {
                    string = "";
                }
                View viewA = vgVar.a(string, -1);
                flowLayout.addView(viewA);
                viewA.setOnClickListener(new tg(viewA, vgVar, dt0Var, textView4));
            }
        }
        textView4.setOnClickListener(new ug(vgVar));
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "initSecondPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "initSecondPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "initSecondPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow", "initSecondPage", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("feedid", ah0.v.t(vgVar.f125180d));
        lVarArr[1] = new oh5.l("ad_label_option_type", 2);
        String string2 = vgVar.f125182f.getString(4);
        if (string2 == null) {
            string2 = "";
        }
        lVarArr[2] = new oh5.l("promotion_buffer", string2);
        ((kq1.a) vVar).gc("promotion_comment_ad_label_option", "view_clk", ph5.c1.j(lVarArr), 1, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow$initFirstPage$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
