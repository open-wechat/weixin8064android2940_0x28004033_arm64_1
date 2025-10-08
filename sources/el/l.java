package el;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView;
import com.tencent.mm.view.x2c.X2CImageView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class l extends r75.g {
    @Override // r75.e0
    public String a() {
        return "improve_translate_layout_x2c";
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
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        X2CLinearLayout x2CLinearLayout2 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        if (x2CLinearLayout2 == null) {
            x2CLinearLayout2 = new X2CLinearLayout(context, q0.f343066d);
        }
        X2CLinearLayout x2CLinearLayout3 = x2CLinearLayout2;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.ojf);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.c(context, layoutParams, "X2CLinearLayout.LayoutParams", 0, q(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.aaz), 0, q(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.aaz));
        x2CLinearLayout3.setLayoutParams(layoutParams);
        viewGroup.addView(x2CLinearLayout3);
        View x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 2);
        if (x2CImageView == null) {
            x2CImageView = new X2CImageView(context, q0.f343066d);
        }
        View view = x2CImageView;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams2, "X2CLinearLayout.LayoutParams", q(context, view, "com.tencent.mm.view.x2c.X2CImageView", 1, 0.0f, 0));
        i0Var.y(context, layoutParams2, "X2CLinearLayout.LayoutParams", q(context, view, "com.tencent.mm.view.x2c.X2CImageView", 1, 0.5f, 0));
        i0Var.x(context, layoutParams2, "X2CLinearLayout.LayoutParams", 16);
        i0Var.A(context, layoutParams2, "X2CLinearLayout.LayoutParams", 1.0f);
        i0Var.I(context, view, "com.tencent.mm.view.x2c.X2CImageView", ImageView.ScaleType.FIT_XY);
        i0Var.K(context, view, "com.tencent.mm.view.x2c.X2CImageView", r(context, view, "com.tencent.mm.view.x2c.X2CImageView", "@color/small_line_color", R.color.a4m));
        view.setLayoutParams(layoutParams2);
        x2CLinearLayout3.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CImageView", false, 2);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 3);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view2 = x2CTextView;
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.view.x2c.X2CTextView", R.id.nc6);
        i0Var.B(context, layoutParams3, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams3, "X2CLinearLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams3, "X2CLinearLayout.LayoutParams", 5);
        i0Var.N(context, view2, "com.tencent.mm.view.x2c.X2CTextView", p(context, view2, "com.tencent.mm.view.x2c.X2CTextView", "@color/sns_translate_brand_color", R.color.a6j));
        i0Var.O(context, view2, "com.tencent.mm.view.x2c.X2CTextView", u(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.aay));
        i0Var.c(context, layoutParams3, "X2CLinearLayout.LayoutParams", q(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 1, 5.0f, 0), 0, 0, 0);
        view2.setLayoutParams(layoutParams3);
        x2CLinearLayout3.addView(view2);
        d(context, view2, "com.tencent.mm.view.x2c.X2CTextView", false, 3);
        d(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 1);
        View improveTextView = (ImproveTextView) h(context, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 4);
        if (improveTextView == null) {
            improveTextView = new ImproveTextView(context, q0.f343066d);
        }
        View view3 = improveTextView;
        ViewGroup.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view3, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", R.id.nc7);
        i0Var.B(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.N(context, view3, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", p(context, view3, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", "@color/sns_translate_loading_text_color", R.color.a6l));
        view3.setLayoutParams(layoutParams4);
        viewGroup.addView(view3);
        d(context, view3, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", false, 4);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", true, 0);
        n();
        return viewGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.view.View, android.widget.TextView, com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView] */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View, com.tencent.mm.view.x2c.X2CTextView] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.view.View, android.widget.ImageView, com.tencent.mm.view.x2c.X2CImageView] */
    /* JADX WARN: Type inference failed for: r8v0, types: [r75.i0] */
    /* JADX WARN: Type inference failed for: r9v0, types: [el.l, r75.g] */
    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        X2CLinearLayout x2CLinearLayout;
        if (i16 == 0) {
            o();
        }
        if (i16 == 0) {
            x2CLinearLayout = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            if (x2CLinearLayout != null) {
                x2CLinearLayout.setOrientation(1);
            }
            g(context, x2CLinearLayout, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        } else {
            x2CLinearLayout = null;
        }
        if (i16 == 1) {
            x2CLinearLayout = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
            if (x2CLinearLayout != null) {
                x2CLinearLayout.setId(R.id.ojf);
                x2CLinearLayout.setOrientation(0);
            }
            g(context, x2CLinearLayout, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        }
        if (i16 == 2) {
            ?? r06 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 2);
            if (r06 != 0) {
                ImageView.ScaleType value = ImageView.ScaleType.FIT_XY;
                kotlin.jvm.internal.o.g(value, "value");
                r06.setScaleType(value);
                r06.setImageDrawable(r(context, r06, "com.tencent.mm.view.x2c.X2CImageView", "@color/small_line_color", R.color.a4m));
            }
            g(context, r06, "com.tencent.mm.view.x2c.X2CImageView", 2);
            x2CLinearLayout = r06;
        }
        if (i16 == 3) {
            ?? r07 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 3);
            if (r07 != 0) {
                ?? r86 = j0.f343046a;
                r86.p(context, r07, "com.tencent.mm.view.x2c.X2CTextView", R.id.nc6);
                r86.N(context, r07, "com.tencent.mm.view.x2c.X2CTextView", p(context, r07, "com.tencent.mm.view.x2c.X2CTextView", "@color/sns_translate_brand_color", R.color.a6j));
                r86.O(context, r07, "com.tencent.mm.view.x2c.X2CTextView", u(context, r07, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.aay));
            }
            g(context, r07, "com.tencent.mm.view.x2c.X2CTextView", 3);
            x2CLinearLayout = r07;
        }
        if (i16 == 4) {
            ?? r08 = (ImproveTextView) h(context, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 4);
            if (r08 != 0) {
                r08.setId(R.id.nc7);
                r08.setTextColor(p(context, r08, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", "@color/sns_translate_loading_text_color", R.color.a6l));
            }
            g(context, r08, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 4);
            x2CLinearLayout = r08;
        }
        if (i16 == 4) {
            n();
        }
        return x2CLinearLayout;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.f45229bl5;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Improve_Translate_Layout_X2c_X2C";
    }
}
