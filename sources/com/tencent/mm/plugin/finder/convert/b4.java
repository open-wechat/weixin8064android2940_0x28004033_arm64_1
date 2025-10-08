package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class b4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f97419d;

    /* renamed from: e */
    public final /* synthetic */ f4 f97420e;

    /* renamed from: f */
    public final /* synthetic */ boolean[] f97421f;

    public b4(c75.s0 s0Var, f4 f4Var, boolean[] zArr) {
        this.f97419d = s0Var;
        this.f97420e = f4Var;
        this.f97421f = zArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        boolean z17;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$refreshAwesomeIv$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f97419d;
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.a_z);
        sf2.y0 y0Var = (sf2.y0) s0Var.f20435i;
        jm2.g1 g1Var = jm2.m1.f281150g;
        jm2.m1 m1Var = jm2.m1.f281151h;
        f4 f4Var = this.f97420e;
        boolean zI = m1Var.i(f4Var.f97744e.i0().field_id, y0Var.f355659d, f4Var.f97744e.I());
        if (f4Var.f97744e.U()) {
            if (zI) {
                tw4.u7.makeText(s0Var.f20431e, R.string.m7l, 0).show();
            } else {
                tw4.u7.makeText(s0Var.f20431e, R.string.m7j, 0).show();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$refreshAwesomeIv$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean z18 = !zI;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int iS = f4Var.s(context, z18, f4Var.f97744e);
        weImageView.setImageDrawable(z18 ? com.tencent.mm.ui.gk.e(s0Var.f20431e, R.raw.icons_filled_good, iS) : com.tencent.mm.ui.gk.e(s0Var.f20431e, R.raw.icons_outlined_star_new, iS));
        f4Var.f97744e.E(weImageView, s0Var.getAdapterPosition());
        int iB = m1Var.b(f4Var.f97744e.i0().field_id, y0Var.f355659d, f4Var.f97744e.I());
        if (iB > 0) {
            z16 = false;
            s0Var.s(R.id.aa0, 0);
            s0Var.q(R.id.aa0, String.valueOf(iB));
        } else {
            z16 = false;
            s0Var.s(R.id.aa0, 8);
            s0Var.q(R.id.aa0, "");
        }
        TextView textView = (TextView) s0Var.n(R.id.aa0);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        textView.setTextColor(f4Var.s(context2, z18, f4Var.f97744e));
        if (z18) {
            z17 = z16;
            str = "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$refreshAwesomeIv$3";
            str2 = "android/view/View$OnClickListener";
            pn2.f0.m(pn2.f0.f329013a, weImageView, 0L, 2, null);
            j42.a1.d(weImageView);
        } else {
            z17 = z16;
            str = "com/tencent/mm/plugin/finder/convert/FinderFeedCommentConvert$refreshAwesomeIv$3";
            str2 = "android/view/View$OnClickListener";
        }
        if (z18) {
            boolean[] zArr = this.f97421f;
            if (zArr[z17 ? 1 : 0]) {
                zArr[z17 ? 1 : 0] = z17;
            } else {
                xc3.r rVar = xc3.r.INSTANCE;
                rVar.m7("ce_feed_comment_like", "<FeedCommentLike>");
                rVar.r2("ce_feed_comment_like", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
                rVar.G9("ce_feed_comment_like");
            }
        }
        view.setTag(R.id.e5w, Boolean.valueOf(z18));
        view.setTag(R.id.e61, Integer.valueOf(iB));
        view.announceForAccessibility(s0Var.f20431e.getString(z18 ? R.string.mgl : R.string.mgm));
        ie0.a.h(this, str, str2, "onClick", "(Landroid/view/View;)V");
    }
}
