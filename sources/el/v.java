package el;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import com.tencent.mm.view.x2c.X2CView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class v extends r75.g {
    @Override // r75.e0
    public String a() {
        return "sns_retry_edit_x2c";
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
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        X2CLinearLayout x2CLinearLayout2 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        if (x2CLinearLayout2 == null) {
            x2CLinearLayout2 = new X2CLinearLayout(context, q0.f343066d);
        }
        X2CLinearLayout x2CLinearLayout3 = x2CLinearLayout2;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.nan);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams, "X2CLinearLayout.LayoutParams", 17);
        i0Var.c(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36518cz), q(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36539dj), q(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36518cz), q(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36539dj));
        x2CLinearLayout3.setLayoutParams(layoutParams);
        viewGroup.addView(x2CLinearLayout3);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 2);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view = x2CTextView;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view, "com.tencent.mm.view.x2c.X2CTextView", R.id.nam);
        i0Var.B(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.O(context, view, "com.tencent.mm.view.x2c.X2CTextView", u(context, view, "com.tencent.mm.view.x2c.X2CTextView", 1, 14.0f, 0));
        i0Var.N(context, view, "com.tencent.mm.view.x2c.X2CTextView", p(context, view, "com.tencent.mm.view.x2c.X2CTextView", "@color/FG_2", R.color.FG_2));
        i0Var.L(context, view, "com.tencent.mm.view.x2c.X2CTextView", t(context, view, "com.tencent.mm.view.x2c.X2CTextView", "@string/sns_retry_edit_desc_text", R.string.f48999je2));
        view.setLayoutParams(layoutParams2);
        x2CLinearLayout3.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CTextView", false, 2);
        View x2CTextView2 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 3);
        if (x2CTextView2 == null) {
            x2CTextView2 = new X2CTextView(context, q0.f343066d);
        }
        View view2 = x2CTextView2;
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.view.x2c.X2CTextView", R.id.nal);
        i0Var.B(context, layoutParams3, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams3, "X2CLinearLayout.LayoutParams", -2);
        i0Var.O(context, view2, "com.tencent.mm.view.x2c.X2CTextView", u(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 1, 14.0f, 0));
        i0Var.N(context, view2, "com.tencent.mm.view.x2c.X2CTextView", p(context, view2, "com.tencent.mm.view.x2c.X2CTextView", "@color/Link", R.color.f35365a5));
        i0Var.L(context, view2, "com.tencent.mm.view.x2c.X2CTextView", t(context, view2, "com.tencent.mm.view.x2c.X2CTextView", "@string/sns_retry_edit_text", R.string.f49000je3));
        i0Var.c(context, layoutParams3, "X2CLinearLayout.LayoutParams", q(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36506cn), 0, 0, 0);
        view2.setLayoutParams(layoutParams3);
        x2CLinearLayout3.addView(view2);
        d(context, view2, "com.tencent.mm.view.x2c.X2CTextView", false, 3);
        d(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 1);
        View x2CView = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 4);
        if (x2CView == null) {
            x2CView = new X2CView(context, q0.f343066d);
        }
        View view3 = x2CView;
        ViewGroup.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams4, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams4, "X2CLinearLayout.LayoutParams", q(context, view3, "com.tencent.mm.view.x2c.X2CView", 1, 0.5f, 0));
        i0Var.f(context, view3, "com.tencent.mm.view.x2c.X2CView", r(context, view3, "com.tencent.mm.view.x2c.X2CView", "@drawable/grey_divider", R.drawable.afv));
        view3.setLayoutParams(layoutParams4);
        viewGroup.addView(view3);
        d(context, view3, "com.tencent.mm.view.x2c.X2CView", false, 4);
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
        if (i16 == 0) {
            X2CLinearLayout x2CLinearLayout = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            if (x2CLinearLayout != null) {
                x2CLinearLayout.setOrientation(1);
            }
            g(context, x2CLinearLayout, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            view = x2CLinearLayout;
        } else {
            view = null;
        }
        if (i16 == 1) {
            view = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
            if (view != null) {
                view.setId(R.id.nan);
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        }
        i0 i0Var = j0.f343046a;
        View view2 = view;
        if (i16 == 2) {
            View view3 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 2);
            if (view3 != null) {
                i0Var.p(context, view3, "com.tencent.mm.view.x2c.X2CTextView", R.id.nam);
                i0Var.O(context, view3, "com.tencent.mm.view.x2c.X2CTextView", u(context, view3, "com.tencent.mm.view.x2c.X2CTextView", 1, 14.0f, 0));
                i0Var.N(context, view3, "com.tencent.mm.view.x2c.X2CTextView", p(context, view3, "com.tencent.mm.view.x2c.X2CTextView", "@color/FG_2", R.color.FG_2));
                i0Var.L(context, view3, "com.tencent.mm.view.x2c.X2CTextView", t(context, view3, "com.tencent.mm.view.x2c.X2CTextView", "@string/sns_retry_edit_desc_text", R.string.f48999je2));
            }
            g(context, view3, "com.tencent.mm.view.x2c.X2CTextView", 2);
            view2 = view3;
        }
        View view4 = view2;
        if (i16 == 3) {
            View view5 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 3);
            if (view5 != null) {
                i0Var.p(context, view5, "com.tencent.mm.view.x2c.X2CTextView", R.id.nal);
                i0Var.O(context, view5, "com.tencent.mm.view.x2c.X2CTextView", u(context, view5, "com.tencent.mm.view.x2c.X2CTextView", 1, 14.0f, 0));
                i0Var.N(context, view5, "com.tencent.mm.view.x2c.X2CTextView", p(context, view5, "com.tencent.mm.view.x2c.X2CTextView", "@color/Link", R.color.f35365a5));
                i0Var.L(context, view5, "com.tencent.mm.view.x2c.X2CTextView", t(context, view5, "com.tencent.mm.view.x2c.X2CTextView", "@string/sns_retry_edit_text", R.string.f49000je3));
            }
            g(context, view5, "com.tencent.mm.view.x2c.X2CTextView", 3);
            view4 = view5;
        }
        View view6 = view4;
        if (i16 == 4) {
            View view7 = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 4);
            if (view7 != null) {
                view7.setBackground(r(context, view7, "com.tencent.mm.view.x2c.X2CView", "@drawable/grey_divider", R.drawable.afv));
            }
            g(context, view7, "com.tencent.mm.view.x2c.X2CView", 4);
            view6 = view7;
        }
        if (i16 == 4) {
            n();
        }
        return view6;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.ctb;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Sns_Retry_Edit_X2c_X2C";
    }
}
