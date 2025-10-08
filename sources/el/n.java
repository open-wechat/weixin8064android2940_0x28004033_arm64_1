package el;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CRelativeLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import com.tencent.mm.view.x2c.X2CView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class n extends r75.g {
    @Override // r75.e0
    public String a() {
        return "sns_finder_tier_layout_x2c";
    }

    @Override // r75.g
    public View c(Context context) {
        o();
        X2CLinearLayout x2CLinearLayout = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        if (x2CLinearLayout == null) {
            x2CLinearLayout = new X2CLinearLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup = x2CLinearLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(context, q0.f343066d);
        i0 i0Var = j0.f343046a;
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        i0Var.o(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 17);
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 1);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view = x2CTextView;
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view, "com.tencent.mm.view.x2c.X2CTextView", R.id.n8p);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", -2);
        i0Var.o(context, view, "com.tencent.mm.view.x2c.X2CTextView", 17);
        i0Var.L(context, view, "com.tencent.mm.view.x2c.X2CTextView", t(context, view, "com.tencent.mm.view.x2c.X2CTextView", "@string/sns_finder_tip_text", R.string.f48976ja4));
        i0Var.N(context, view, "com.tencent.mm.view.x2c.X2CTextView", p(context, view, "com.tencent.mm.view.x2c.X2CTextView", "@color/FG_2", R.color.FG_2));
        i0Var.O(context, view, "com.tencent.mm.view.x2c.X2CTextView", u(context, view, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36662gz));
        i0Var.c(context, layoutParams, "X2CLinearLayout.LayoutParams", 0, q(context, view, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36530db), 0, 0);
        view.setLayoutParams(layoutParams);
        viewGroup.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CTextView", false, 1);
        View x2CRelativeLayout = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 2);
        if (x2CRelativeLayout == null) {
            x2CRelativeLayout = new X2CRelativeLayout(context, q0.f343066d);
        }
        View view2 = x2CRelativeLayout;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.view.x2c.X2CRelativeLayout", R.id.n8o);
        i0Var.B(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams2, "X2CLinearLayout.LayoutParams", 17);
        i0Var.c(context, layoutParams2, "X2CLinearLayout.LayoutParams", 0, q(context, view2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36506cn), 0, q(context, view2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36535df));
        view2.setLayoutParams(layoutParams2);
        viewGroup.addView(view2);
        d(context, view2, "com.tencent.mm.view.x2c.X2CRelativeLayout", false, 2);
        View x2CView = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 3);
        if (x2CView == null) {
            x2CView = new X2CView(context, q0.f343066d);
        }
        View view3 = x2CView;
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams3, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams3, "X2CLinearLayout.LayoutParams", q(context, view3, "com.tencent.mm.view.x2c.X2CView", 1, 0.5f, 0));
        i0Var.f(context, view3, "com.tencent.mm.view.x2c.X2CView", r(context, view3, "com.tencent.mm.view.x2c.X2CView", "@drawable/grey_divider", R.drawable.afv));
        view3.setLayoutParams(layoutParams3);
        viewGroup.addView(view3);
        d(context, view3, "com.tencent.mm.view.x2c.X2CView", false, 3);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", true, 0);
        n();
        return viewGroup;
    }

    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        View view;
        if (i16 == 0) {
            o();
        }
        i0 i0Var = j0.f343046a;
        if (i16 == 0) {
            view = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            if (view != null) {
                i0Var.o(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 17);
                i0Var.H(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        } else {
            view = null;
        }
        if (i16 == 1) {
            X2CTextView x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 1);
            if (x2CTextView != null) {
                i0Var.p(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", R.id.n8p);
                i0Var.o(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", 17);
                i0Var.L(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", t(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", "@string/sns_finder_tip_text", R.string.f48976ja4));
                i0Var.N(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", p(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", "@color/FG_2", R.color.FG_2));
                i0Var.O(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", u(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36662gz));
            }
            g(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", 1);
            view = x2CTextView;
        }
        if (i16 == 2) {
            view = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 2);
            if (view != null) {
                view.setId(R.id.n8o);
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CRelativeLayout", 2);
        }
        if (i16 == 3) {
            X2CView x2CView = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 3);
            if (x2CView != null) {
                x2CView.setBackground(r(context, x2CView, "com.tencent.mm.view.x2c.X2CView", "@drawable/grey_divider", R.drawable.afv));
            }
            g(context, x2CView, "com.tencent.mm.view.x2c.X2CView", 3);
            view = x2CView;
        }
        if (i16 == 3) {
            n();
        }
        return view;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.crq;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Sns_Finder_Tier_Layout_X2c_X2C";
    }
}
