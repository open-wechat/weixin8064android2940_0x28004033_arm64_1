package u32;

import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import java.util.ArrayList;
import wq4.jt0;

/* loaded from: classes2.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v f369439d;

    /* renamed from: e */
    public final /* synthetic */ sf2.y0 f369440e;

    public q(v vVar, sf2.y0 y0Var) {
        this.f369439d = vVar;
        this.f369440e = y0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderAdCommentConvert$refreshAdContainer$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CommentDrawerContract.NPresenter nPresenter = this.f369439d.f369371e;
        kotlin.jvm.internal.o.d(view);
        sf2.y0 y0Var = this.f369440e;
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
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderAdCommentConvert$refreshAdContainer$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
