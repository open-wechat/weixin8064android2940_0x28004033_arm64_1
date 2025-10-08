package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import java.util.ArrayList;
import wq4.jt0;

/* loaded from: classes2.dex */
public final class g3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f4 f97828d;

    /* renamed from: e */
    public final /* synthetic */ sf2.y0 f97829e;

    public g3(f4 f4Var, sf2.y0 y0Var) {
        this.f97828d = f4Var;
        this.f97829e = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CommentDrawerContract.NPresenter nPresenter = this.f97828d.f97744e;
        kotlin.jvm.internal.o.d(view);
        sf2.y0 y0Var = this.f97829e;
        nPresenter.O(view, y0Var);
        if (y0Var.f355659d.p1()) {
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[2];
            lVarArr[0] = new oh5.l("feedid", ah0.v.t(y0Var.f355659d.field_feedId));
            jt0 promotion_info = y0Var.f355659d.D0().getPromotion_info();
            if (promotion_info == null || (string = promotion_info.getString(4)) == null) {
                string = "";
            }
            lVarArr[1] = new oh5.l("promotion_buffer", string);
            ((kq1.a) vVar).gc("promotion_comment_ad_label", "view_clk", ph5.c1.j(lVarArr), 1, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$onBindViewHolder$19", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
