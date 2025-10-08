package cm2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.uniComments.q3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes2.dex */
public final class b1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f25134d;

    /* renamed from: e */
    public final /* synthetic */ c1 f25135e;

    public b1(c75.s0 s0Var, c1 c1Var) {
        this.f25134d = s0Var;
        this.f25135e = c1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert$refreshAwesomeIv$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageView");
        WeImageView weImageView = (WeImageView) view;
        c75.s0 s0Var = this.f25134d;
        fm2.i iVar = (fm2.i) s0Var.f20435i;
        am2.n nVar = am2.n.f4461f;
        am2.n nVar2 = am2.n.f4461f;
        c1 c1Var = this.f25135e;
        boolean zB = nVar2.b(((q3) c1Var.f25141e).n().a(), iVar.f231789d, ((q3) c1Var.f25141e).f122596i);
        if (((q3) c1Var.f25141e).f122610z) {
            if (zB) {
                u7.makeText(s0Var.f20431e, R.string.m7l, 0).show();
            } else {
                u7.makeText(s0Var.f20431e, R.string.m7j, 0).show();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert$refreshAwesomeIv$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean z16 = !zB;
        if (z16) {
            weImageView.setImageResource(R.raw.icon_filled_awesome);
            weImageView.setIconColor(s0Var.f20431e.getResources().getColor(R.color.Red_90));
        } else {
            weImageView.setImageResource(R.raw.icon_outlined_awesome);
            weImageView.setIconColor(s0Var.f20431e.getResources().getColor(R.color.f5));
        }
        ((q3) c1Var.f25141e).E(weImageView, s0Var.getAdapterPosition());
        int iA = nVar2.a(((q3) c1Var.f25141e).n().a(), iVar.f231789d, ((q3) c1Var.f25141e).f122596i);
        if (iA > 0) {
            s0Var.s(R.id.aa0, 0);
            s0Var.q(R.id.aa0, String.valueOf(iA));
        } else {
            s0Var.s(R.id.aa0, 8);
            s0Var.q(R.id.aa0, "");
        }
        if (z16) {
            ((TextView) s0Var.n(R.id.aa0)).setTextColor(s0Var.f20431e.getResources().getColor(R.color.Red_100));
        } else {
            ((TextView) s0Var.n(R.id.aa0)).setTextColor(s0Var.f20431e.getResources().getColor(R.color.BW_0_Alpha_0_3));
        }
        if (z16) {
            pn2.f0.m(pn2.f0.f329013a, weImageView, 0L, 2, null);
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(s0Var.n(R.id.a_z), "finder_feed_second_comment_awesome_iv");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentLevel2Convert$refreshAwesomeIv$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
