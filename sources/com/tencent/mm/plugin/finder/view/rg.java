package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class rg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f124928d;

    /* renamed from: e */
    public final /* synthetic */ vg f124929e;

    public rg(View view, vg vgVar) {
        this.f124928d = view;
        this.f124929e = vgVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow$initFirstPage$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TextView textView = (TextView) this.f124928d.findViewById(R.id.lks);
        WeImageView weImageView = (WeImageView) this.f124928d.findViewById(R.id.lkn);
        textView.setTextColor(this.f124929e.f125179c.getResources().getColor(R.color.m));
        weImageView.setIconColor(this.f124929e.f125179c.getResources().getColor(R.color.m));
        this.f124928d.setBackgroundDrawable(this.f124929e.f125179c.getResources().getDrawable(R.drawable.vo));
        rd5.u0 u0Var = rd5.t0.f344539d;
        qg qgVar = new qg(this.f124929e);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(qgVar, 200L, false);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[3];
        lVarArr[0] = new oh5.l("feedid", ah0.v.t(this.f124929e.f125180d));
        lVarArr[1] = new oh5.l("ad_label_option_type", 1);
        String string = this.f124929e.f125182f.getString(4);
        if (string == null) {
            string = "";
        }
        lVarArr[2] = new oh5.l("promotion_buffer", string);
        ((kq1.a) vVar).gc("promotion_comment_ad_label_option", "view_clk", ph5.c1.j(lVarArr), 1, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderPromotionFeedbackWindow$initFirstPage$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
