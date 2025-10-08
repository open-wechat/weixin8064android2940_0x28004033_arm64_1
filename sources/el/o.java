package el;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.x2c.X2CImageView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class o extends r75.g {
    @Override // r75.e0
    public String a() {
        return "sns_item_error_tip_x2c";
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
        i0Var.p(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.na6);
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        i0Var.f(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/friendactivity_comment_list_normal", R.drawable.adw));
        i0Var.o(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        View x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 1);
        if (x2CImageView == null) {
            x2CImageView = new X2CImageView(context, q0.f343066d);
        }
        View view = x2CImageView;
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, view, "com.tencent.mm.view.x2c.X2CImageView", 1, 18.0f, 0));
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, view, "com.tencent.mm.view.x2c.X2CImageView", 1, 18.0f, 0));
        i0Var.K(context, view, "com.tencent.mm.view.x2c.X2CImageView", r(context, view, "com.tencent.mm.view.x2c.X2CImageView", "@drawable/state_failed", R.drawable.b3i));
        i0Var.c(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, view, "com.tencent.mm.view.x2c.X2CImageView", 1, 10.0f, 0), 0, q(context, view, "com.tencent.mm.view.x2c.X2CImageView", 1, 6.0f, 0), 0);
        view.setLayoutParams(layoutParams);
        viewGroup.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CImageView", false, 1);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 2);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view2 = x2CTextView;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.view.x2c.X2CTextView", R.id.kzw);
        i0Var.B(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams2, "X2CLinearLayout.LayoutParams", 17);
        i0Var.o(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 3);
        i0Var.L(context, view2, "com.tencent.mm.view.x2c.X2CTextView", t(context, view2, "com.tencent.mm.view.x2c.X2CTextView", "@string/sns_post_error_touch_again", R.string.jds));
        i0Var.N(context, view2, "com.tencent.mm.view.x2c.X2CTextView", p(context, view2, "com.tencent.mm.view.x2c.X2CTextView", "@color/sns_word_color", R.color.a6q));
        i0Var.d(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 0, q(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 1, 6.0f, 0), 0, q(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 1, 6.0f, 0));
        view2.setLayoutParams(layoutParams2);
        viewGroup.addView(view2);
        d(context, view2, "com.tencent.mm.view.x2c.X2CTextView", false, 2);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", true, 0);
        n();
        return viewGroup;
    }

    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        View view;
        int i17;
        int i18;
        View view2;
        View view3;
        String str2;
        Context context2;
        if (i16 == 0) {
            o();
        }
        i0 i0Var = j0.f343046a;
        if (i16 == 0) {
            View view4 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            if (view4 != null) {
                i0Var.p(context, view4, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.na6);
                i0Var.f(context, view4, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, view4, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/friendactivity_comment_list_normal", R.drawable.adw));
                i0Var.o(context, view4, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
                i0Var.H(context, view4, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            }
            g(context, view4, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            view = view4;
        } else {
            view = null;
        }
        View view5 = view;
        if (i16 == 1) {
            X2CImageView x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 1);
            if (x2CImageView != null) {
                x2CImageView.setImageDrawable(r(context, x2CImageView, "com.tencent.mm.view.x2c.X2CImageView", "@drawable/state_failed", R.drawable.b3i));
            }
            g(context, x2CImageView, "com.tencent.mm.view.x2c.X2CImageView", 1);
            view5 = x2CImageView;
        }
        if (i16 == 2) {
            View view6 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 2);
            if (view6 != null) {
                i0Var.p(context, view6, "com.tencent.mm.view.x2c.X2CTextView", R.id.kzw);
                i0Var.o(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 3);
                i0Var.L(context, view6, "com.tencent.mm.view.x2c.X2CTextView", t(context, view6, "com.tencent.mm.view.x2c.X2CTextView", "@string/sns_post_error_touch_again", R.string.jds));
                i0Var.N(context, view6, "com.tencent.mm.view.x2c.X2CTextView", p(context, view6, "com.tencent.mm.view.x2c.X2CTextView", "@color/sns_word_color", R.color.a6q));
                view3 = view6;
                str2 = "com.tencent.mm.view.x2c.X2CTextView";
                i17 = 2;
                i18 = i16;
                context2 = context;
                i0Var.d(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 0, q(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 1, 6.0f, 0), 0, q(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 1, 6.0f, 0));
            } else {
                view3 = view6;
                str2 = "com.tencent.mm.view.x2c.X2CTextView";
                i17 = 2;
                i18 = i16;
                context2 = context;
            }
            g(context2, view3, str2, i17);
            view2 = view3;
        } else {
            i17 = 2;
            i18 = i16;
            view2 = view5;
        }
        if (i18 == i17) {
            n();
        }
        return view2;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.cs7;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Sns_Item_Error_Tip_X2c_X2C";
    }
}
