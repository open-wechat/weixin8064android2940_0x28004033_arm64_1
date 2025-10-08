package u32;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f369318d;

    /* renamed from: e */
    public final /* synthetic */ w2 f369319e;

    /* renamed from: f */
    public final /* synthetic */ boolean[] f369320f;

    public d2(c75.s0 s0Var, w2 w2Var, boolean[] zArr) {
        this.f369318d = s0Var;
        this.f369319e = w2Var;
        this.f369320f = zArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        String str;
        Drawable drawableE;
        String str2;
        String str3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshAwesomeIv$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f369318d;
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.a_z);
        sf2.y0 y0Var = (sf2.y0) s0Var.f20435i;
        jm2.g1 g1Var = jm2.m1.f281150g;
        jm2.m1 m1Var = jm2.m1.f281151h;
        w2 w2Var = this.f369319e;
        boolean zI = m1Var.i(w2Var.f369371e.i0().field_id, y0Var.f355659d, w2Var.f369371e.I());
        if (w2Var.f369371e.U()) {
            if (zI) {
                Context context = s0Var.f20431e;
                int i16 = c4.f198366n;
                b4 b4Var = new b4(context);
                b4Var.d(R.string.m7l);
                b4Var.c();
            } else {
                Context context2 = s0Var.f20431e;
                int i17 = c4.f198366n;
                b4 b4Var2 = new b4(context2);
                b4Var2.d(R.string.m7j);
                b4Var2.c();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshAwesomeIv$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        boolean z16 = !zI;
        l0 l0Var = l0.f369383a;
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        int iA = l0Var.a(context3, z16, w2Var.f369371e.U());
        if (z16) {
            str = "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshAwesomeIv$3";
            drawableE = gk.e(s0Var.f20431e, R.raw.icons_filled_good, iA);
        } else {
            str = "com/tencent/mm/plugin/finder/convert/comment/FinderNewCommentConvert$refreshAwesomeIv$3";
            drawableE = gk.e(s0Var.f20431e, R.raw.icons_outlined_star_new, iA);
        }
        weImageView.setImageDrawable(drawableE);
        w2Var.f369371e.E(weImageView, s0Var.getAdapterPosition());
        int iB = m1Var.b(w2Var.f369371e.i0().field_id, y0Var.f355659d, w2Var.f369371e.I());
        if (iB > 0) {
            s0Var.s(R.id.aa0, 0);
            s0Var.q(R.id.aa0, String.valueOf(iB));
        } else {
            s0Var.s(R.id.aa0, 8);
            s0Var.q(R.id.aa0, "");
        }
        TextView textView = (TextView) s0Var.n(R.id.aa0);
        Context context4 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        textView.setTextColor(l0Var.a(context4, z16, w2Var.f369371e.U()));
        if (z16) {
            str3 = str;
            str2 = "android/view/View$OnClickListener";
            pn2.f0.m(pn2.f0.f329013a, weImageView, 0L, 2, null);
            j42.a1.d(weImageView);
        } else {
            str2 = "android/view/View$OnClickListener";
            str3 = str;
        }
        if (z16) {
            boolean[] zArr = this.f369320f;
            if (zArr[0]) {
                zArr[0] = false;
            } else {
                xc3.r rVar = xc3.r.INSTANCE;
                rVar.m7("ce_feed_comment_like", "<FeedCommentLike>");
                rVar.r2("ce_feed_comment_like", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
                rVar.G9("ce_feed_comment_like");
            }
        }
        view.setTag(R.id.e5w, Boolean.valueOf(z16));
        view.setTag(R.id.e61, Integer.valueOf(iB));
        view.announceForAccessibility(s0Var.f20431e.getString(z16 ? R.string.mgl : R.string.mgm));
        ie0.a.h(this, str3, str2, "onClick", "(Landroid/view/View;)V");
    }
}
