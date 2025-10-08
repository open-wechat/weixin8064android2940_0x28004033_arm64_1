package cm2;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.uniComments.q3;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import tw4.u7;

/* loaded from: classes2.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f25189d;

    /* renamed from: e */
    public final /* synthetic */ n0 f25190e;

    public m0(c75.s0 s0Var, n0 n0Var) {
        this.f25189d = s0Var;
        this.f25190e = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        Drawable drawableE;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentConvert$refreshAwesomeIv$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) view;
        c75.s0 s0Var = this.f25189d;
        fm2.i iVar = (fm2.i) s0Var.f20435i;
        am2.n nVar = am2.n.f4461f;
        am2.n nVar2 = am2.n.f4461f;
        n0 n0Var = this.f25190e;
        boolean zB = nVar2.b(((q3) n0Var.f25192e).n().a(), iVar.f231789d, ((q3) n0Var.f25192e).f122596i);
        if (((q3) n0Var.f25192e).f122610z) {
            if (zB) {
                u7.makeText(s0Var.f20431e, R.string.m7l, 0).show();
            } else {
                u7.makeText(s0Var.f20431e, R.string.m7j, 0).show();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentConvert$refreshAwesomeIv$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean z16 = !zB;
        if (z16) {
            Context context = s0Var.f20431e;
            drawableE = gk.e(context, R.raw.icon_filled_awesome, context.getResources().getColor(R.color.Red_90));
        } else {
            Context context2 = s0Var.f20431e;
            drawableE = gk.e(context2, R.raw.icon_outlined_awesome, context2.getResources().getColor(R.color.f5));
        }
        imageView.setImageDrawable(drawableE);
        ((q3) n0Var.f25192e).E(imageView, s0Var.getAdapterPosition());
        int iA = nVar2.a(((q3) n0Var.f25192e).n().a(), iVar.f231789d, ((q3) n0Var.f25192e).f122596i);
        if (iA > 0) {
            s0Var.s(R.id.aa0, 0);
            s0Var.q(R.id.aa0, String.valueOf(iA));
        } else {
            s0Var.s(R.id.aa0, 8);
            s0Var.q(R.id.aa0, "");
        }
        if (z16) {
            ((TextView) s0Var.n(R.id.aa0)).setTextColor(s0Var.f20431e.getResources().getColor(R.color.Red_90));
        } else {
            ((TextView) s0Var.n(R.id.aa0)).setTextColor(s0Var.f20431e.getResources().getColor(R.color.BW_0_Alpha_0_3));
        }
        if (z16) {
            pn2.f0.m(pn2.f0.f329013a, imageView, 0L, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/uniComments/convert/UniFeedCommentConvert$refreshAwesomeIv$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
