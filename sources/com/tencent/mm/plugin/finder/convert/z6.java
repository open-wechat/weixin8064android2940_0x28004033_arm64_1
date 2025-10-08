package com.tencent.mm.plugin.finder.convert;

import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class z6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f99373d;

    /* renamed from: e */
    public final /* synthetic */ a7 f99374e;

    /* renamed from: f */
    public final /* synthetic */ boolean[] f99375f;

    public z6(c75.s0 s0Var, a7 a7Var, boolean[] zArr) {
        this.f99373d = s0Var;
        this.f99374e = a7Var;
        this.f99375f = zArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$refreshAwesomeIv$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f99373d;
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.a_z);
        sf2.y0 y0Var = (sf2.y0) s0Var.f20435i;
        jm2.g1 g1Var = jm2.m1.f281150g;
        jm2.m1 m1Var = jm2.m1.f281151h;
        a7 a7Var = this.f99374e;
        boolean zI = m1Var.i(a7Var.f97350e.i0().field_id, y0Var.f355659d, a7Var.f97350e.I());
        if (a7Var.f97350e.U()) {
            if (zI) {
                tw4.u7.makeText(s0Var.f20431e, R.string.m7l, 0).show();
            } else {
                tw4.u7.makeText(s0Var.f20431e, R.string.m7j, 0).show();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$refreshAwesomeIv$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean z17 = !zI;
        if (z17) {
            weImageView.setImageResource(R.raw.icons_filled_good);
            weImageView.setIconColor(s0Var.f20431e.getResources().getColor(R.color.Red_90));
        } else {
            weImageView.setImageResource(R.raw.icons_outlined_star_new);
            weImageView.setIconColor(s0Var.f20431e.getResources().getColor(R.color.f5));
        }
        CommentDrawerContract.NPresenter nPresenter = a7Var.f97350e;
        kotlin.jvm.internal.o.d(weImageView);
        nPresenter.E(weImageView, s0Var.getAdapterPosition());
        int iB = m1Var.b(a7Var.f97350e.i0().field_id, y0Var.f355659d, a7Var.f97350e.I());
        if (iB > 0) {
            s0Var.s(R.id.aa0, 0);
            s0Var.q(R.id.aa0, String.valueOf(iB));
        } else {
            s0Var.s(R.id.aa0, 8);
            s0Var.q(R.id.aa0, "");
        }
        if (z17) {
            ((TextView) s0Var.n(R.id.aa0)).setTextColor(s0Var.f20431e.getResources().getColor(R.color.Red_100));
        } else {
            ((TextView) s0Var.n(R.id.aa0)).setTextColor(s0Var.f20431e.getResources().getColor(R.color.BW_0_Alpha_0_5));
        }
        if (z17) {
            z16 = false;
            str = "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$refreshAwesomeIv$3";
            str2 = "android/view/View$OnClickListener";
            pn2.f0.m(pn2.f0.f329013a, weImageView, 0L, 2, null);
            j42.a1.d(weImageView);
        } else {
            z16 = false;
            str = "com/tencent/mm/plugin/finder/convert/FinderFeedCommentLevel2Convert$refreshAwesomeIv$3";
            str2 = "android/view/View$OnClickListener";
        }
        if (z17) {
            boolean[] zArr = this.f99375f;
            if (zArr[z16 ? 1 : 0]) {
                zArr[z16 ? 1 : 0] = z16;
            } else {
                xc3.r rVar = xc3.r.INSTANCE;
                rVar.m7("ce_feed_comment_like", "<FeedCommentLike>");
                rVar.r2("ce_feed_comment_like", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
                rVar.G9("ce_feed_comment_like");
            }
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(s0Var.n(R.id.a_z), "finder_feed_second_comment_awesome_iv");
        view.setTag(R.id.e5w, Boolean.valueOf(z17));
        view.setTag(R.id.e61, Integer.valueOf(iB));
        ie0.a.h(this, str, str2, "onClick", "(Landroid/view/View;)V");
    }
}
