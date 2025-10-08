package u32;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.kj;

/* loaded from: classes2.dex */
public final class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f369367d;

    public j0(c75.s0 s0Var) {
        this.f369367d = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        View view;
        View view2;
        c75.s0 s0Var;
        int width;
        int width2;
        TextView textView;
        int width3;
        c75.s0 s0Var2 = this.f369367d;
        View viewN = s0Var2.n(R.id.dz_);
        View viewN2 = s0Var2.n(R.id.a_4);
        TextView textView2 = (TextView) s0Var2.n(R.id.kbf);
        View viewN3 = s0Var2.n(R.id.ehq);
        TextView textView3 = (TextView) s0Var2.n(R.id.hgh);
        TextView textView4 = (TextView) s0Var2.n(R.id.f40501c85);
        View viewN4 = s0Var2.n(R.id.a_z);
        TextView textView5 = (TextView) s0Var2.n(R.id.f40034aa0);
        TextView textView6 = (TextView) s0Var2.n(R.id.tr7);
        View viewN5 = s0Var2.n(R.id.f42858lo4);
        View viewN6 = s0Var2.n(R.id.f39408kr);
        View viewN7 = s0Var2.n(R.id.ed9);
        View viewN8 = s0Var2.n(R.id.c7p);
        TextView textView7 = (TextView) s0Var2.n(R.id.f42694l23);
        TextView textView8 = (TextView) s0Var2.n(R.id.jfu);
        View viewN9 = s0Var2.n(R.id.tjx);
        View view3 = (View) (viewN4 != null ? viewN4.getParent() : null);
        if (viewN.getWidth() > 0) {
            int iF = is4.a.f(s0Var2.f20431e, R.dimen.f36462bl);
            view = viewN;
            int width4 = viewN.getWidth() - is4.a.f(s0Var2.f20431e, R.dimen.f36518cz);
            int width5 = viewN2.getWidth();
            int width6 = (viewN3 == null || viewN3.getVisibility() != 0) ? 0 : viewN3.getWidth();
            int iQ = (viewN6 == null || viewN6.getVisibility() != 0 || viewN7 == null || viewN7.getVisibility() != 0) ? 0 : j42.a1.q(textView5, 0) + is4.a.f(s0Var2.f20431e, R.dimen.f36526d7) + viewN6.getPaddingLeft() + viewN6.getPaddingRight();
            if (view3 != null && view3.getVisibility() == 0 && viewN4.getVisibility() == 0) {
                width = viewN4.getWidth() + view3.getPaddingLeft() + view3.getPaddingRight();
                if (textView5 != null && textView5.getVisibility() == 0) {
                    width += j42.a1.q(textView5, iF);
                }
            } else {
                width = 0;
            }
            int iF2 = is4.a.f(s0Var2.f20431e, R.dimen.f36530db);
            if (width < iF2) {
                width = iF2;
            }
            View view4 = (View) (viewN5 != null ? viewN5.getParent() : null);
            if (view4 == null || view4.getVisibility() != 0 || textView6 == null || textView6.getVisibility() != 0) {
                width2 = 0;
            } else {
                width2 = textView6.getWidth() + view4.getPaddingLeft() + view4.getPaddingRight();
                if (textView5 != null && textView6.getVisibility() == 0) {
                    width2 += j42.a1.q(textView6, iF);
                }
            }
            int width7 = viewN8 != null ? viewN8.getWidth() : 0;
            if (viewN9 != null) {
                width3 = viewN9.getWidth();
                textView = textView4;
            } else {
                textView = textView4;
                width3 = 0;
            }
            int iQ2 = j42.a1.q(textView, iF);
            int iQ3 = j42.a1.q(textView3, iF);
            int iQ4 = j42.a1.q(textView7, iF);
            int iQ5 = j42.a1.q(textView8, iF);
            kotlin.jvm.internal.o.d(textView2);
            int iO = j42.a1.o(textView2);
            view2 = view3;
            StringBuilder sb6 = new StringBuilder("minMax ");
            Context context = s0Var2.f20431e;
            s0Var = s0Var2;
            float f16 = iO * 2.5f;
            sb6.append(s65.x.b(context, f16));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommentConvert", sb6.toString(), null);
            int i16 = width4 - (((((((((((width5 + width6) + iQ4) + iQ5) + iQ2) + iQ3) + width) + iQ) + width7) + iO) + width2) + width3);
            int i17 = (int) f16;
            if (i16 < i17) {
                i16 = i17;
            }
            textView2.setMaxWidth(i16);
        } else {
            view = viewN;
            view2 = view3;
            s0Var = s0Var2;
        }
        View view5 = view;
        kj kjVar = new kj(view5);
        view5.setTouchDelegate(kjVar);
        int iB = is4.a.b(s0Var.f20431e, 8);
        if (view2 != null) {
            View view6 = view2;
            view6.post(new i0(view6, iB, kjVar));
        }
    }
}
