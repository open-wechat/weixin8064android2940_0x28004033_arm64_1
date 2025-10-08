package el;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class u extends r75.g {
    @Override // r75.e0
    public String a() {
        return "sns_post_outsider_item_x2c";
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
        i0Var.p(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.nad);
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        i0Var.f(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/friendactivity_comment_list_normal", R.drawable.adw));
        i0Var.o(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.c(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", 0, 0, 0, q(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 13.0f, 0));
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        View weImageView = (WeImageView) h(context, "com.tencent.mm.ui.widget.imageview.WeImageView", 1);
        if (weImageView == null) {
            weImageView = new WeImageView(context, q0.f343066d);
        }
        View view = weImageView;
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view, "com.tencent.mm.ui.widget.imageview.WeImageView", R.id.r4n);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, view, "com.tencent.mm.ui.widget.imageview.WeImageView", 0, 0.0f, R.dimen.f36511cs));
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, view, "com.tencent.mm.ui.widget.imageview.WeImageView", 0, 0.0f, R.dimen.f36511cs));
        i0Var.K(context, view, "com.tencent.mm.ui.widget.imageview.WeImageView", r(context, view, "com.tencent.mm.ui.widget.imageview.WeImageView", "@raw/icons_outlined_newlifeshare", R.raw.icons_outlined_newlifeshare));
        r75.j jVar = r75.k.f343047a;
        jVar.a(context, view, "com.tencent.mm.ui.widget.imageview.WeImageView", p(context, view, "com.tencent.mm.ui.widget.imageview.WeImageView", "@color/link_color", R.color.f36137vo));
        i0Var.c(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, view, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 7.0f, 0), 0, 0, 0);
        view.setLayoutParams(layoutParams);
        viewGroup.addView(view);
        d(context, view, "com.tencent.mm.ui.widget.imageview.WeImageView", false, 1);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 2);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view2 = x2CTextView;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.view.x2c.X2CTextView", R.id.naa);
        i0Var.B(context, layoutParams2, "X2CLinearLayout.LayoutParams", q(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 1, 0.0f, 0));
        i0Var.y(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams2, "X2CLinearLayout.LayoutParams", 17);
        i0Var.A(context, layoutParams2, "X2CLinearLayout.LayoutParams", 1.0f);
        i0Var.l(context, view2, "com.tencent.mm.view.x2c.X2CTextView", TextUtils.TruncateAt.END);
        i0Var.D(context, view2, "com.tencent.mm.view.x2c.X2CTextView", s(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 2, 0));
        i0Var.L(context, view2, "com.tencent.mm.view.x2c.X2CTextView", t(context, view2, "com.tencent.mm.view.x2c.X2CTextView", "@string/sns_post_outsider_tip", R.string.jdw));
        i0Var.N(context, view2, "com.tencent.mm.view.x2c.X2CTextView", p(context, view2, "com.tencent.mm.view.x2c.X2CTextView", "@color/sns_word_color", R.color.a6q));
        i0Var.d(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 0, q(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 1, 6.0f, 0), 0, q(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 1, 6.0f, 0));
        i0Var.c(context, layoutParams2, "X2CLinearLayout.LayoutParams", q(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36462bl), 0, 0, 0);
        view2.setLayoutParams(layoutParams2);
        viewGroup.addView(view2);
        d(context, view2, "com.tencent.mm.view.x2c.X2CTextView", false, 2);
        View weImageView2 = (WeImageView) h(context, "com.tencent.mm.ui.widget.imageview.WeImageView", 3);
        if (weImageView2 == null) {
            weImageView2 = new WeImageView(context, q0.f343066d);
        }
        View view3 = weImageView2;
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams3, "X2CLinearLayout.LayoutParams", q(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", 0, 0.0f, R.dimen.f36506cn));
        i0Var.y(context, layoutParams3, "X2CLinearLayout.LayoutParams", -2);
        i0Var.K(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", r(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", "@drawable/right_arrow", R.drawable.brd));
        jVar.a(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", p(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", "@color/BW_0_Alpha_0_3", R.color.BW_0_Alpha_0_3));
        i0Var.c(context, layoutParams3, "X2CLinearLayout.LayoutParams", 0, 0, q(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", 0, 0.0f, R.dimen.f36550dv), 0);
        view3.setLayoutParams(layoutParams3);
        viewGroup.addView(view3);
        d(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", false, 3);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", true, 0);
        n();
        return viewGroup;
    }

    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        View view;
        String str2;
        int i17;
        Context context2;
        View view2;
        int i18;
        View view3;
        Context context3;
        View view4;
        String str3;
        int i19;
        if (i16 == 0) {
            o();
        }
        i0 i0Var = j0.f343046a;
        if (i16 == 0) {
            View view5 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            if (view5 != null) {
                i0Var.p(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.nad);
                i0Var.f(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/friendactivity_comment_list_normal", R.drawable.adw));
                i0Var.o(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
                i0Var.H(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            }
            g(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            view = view5;
        } else {
            view = null;
        }
        View view6 = view;
        if (i16 == 1) {
            WeImageView weImageView = (WeImageView) h(context, "com.tencent.mm.ui.widget.imageview.WeImageView", 1);
            if (weImageView != null) {
                weImageView.setId(R.id.r4n);
                weImageView.setImageDrawable(r(context, weImageView, "com.tencent.mm.ui.widget.imageview.WeImageView", "@raw/icons_outlined_newlifeshare", R.raw.icons_outlined_newlifeshare));
                weImageView.setIconColor(p(context, weImageView, "com.tencent.mm.ui.widget.imageview.WeImageView", "@color/link_color", R.color.f36137vo));
            }
            g(context, weImageView, "com.tencent.mm.ui.widget.imageview.WeImageView", 1);
            view6 = weImageView;
        }
        if (i16 == 2) {
            View view7 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 2);
            if (view7 != null) {
                i0Var.p(context, view7, "com.tencent.mm.view.x2c.X2CTextView", R.id.naa);
                i0Var.l(context, view7, "com.tencent.mm.view.x2c.X2CTextView", TextUtils.TruncateAt.END);
                i0Var.D(context, view7, "com.tencent.mm.view.x2c.X2CTextView", s(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 2, 0));
                i0Var.L(context, view7, "com.tencent.mm.view.x2c.X2CTextView", t(context, view7, "com.tencent.mm.view.x2c.X2CTextView", "@string/sns_post_outsider_tip", R.string.jdw));
                i0Var.N(context, view7, "com.tencent.mm.view.x2c.X2CTextView", p(context, view7, "com.tencent.mm.view.x2c.X2CTextView", "@color/sns_word_color", R.color.a6q));
                view4 = view7;
                str3 = "com.tencent.mm.view.x2c.X2CTextView";
                i19 = 2;
                str2 = "com.tencent.mm.ui.widget.imageview.WeImageView";
                i17 = i16;
                context2 = context;
                i0Var.d(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 0, q(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 1, 6.0f, 0), 0, q(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 1, 6.0f, 0));
            } else {
                view4 = view7;
                str3 = "com.tencent.mm.view.x2c.X2CTextView";
                i19 = 2;
                str2 = "com.tencent.mm.ui.widget.imageview.WeImageView";
                i17 = i16;
                context2 = context;
            }
            g(context2, view4, str3, i19);
            view2 = view4;
        } else {
            str2 = "com.tencent.mm.ui.widget.imageview.WeImageView";
            i17 = i16;
            context2 = context;
            view2 = view6;
        }
        if (i17 == 3) {
            WeImageView weImageView2 = (WeImageView) h(context2, str2, 3);
            if (weImageView2 != null) {
                context3 = context2;
                i18 = i17;
                weImageView2.setImageDrawable(r(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", "@drawable/right_arrow", R.drawable.brd));
                weImageView2.setIconColor(p(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", "@color/BW_0_Alpha_0_3", R.color.BW_0_Alpha_0_3));
            } else {
                context3 = context2;
                i18 = i17;
            }
            g(context3, weImageView2, str2, 3);
            view3 = weImageView2;
        } else {
            i18 = i17;
            view3 = view2;
        }
        if (i18 == 3) {
            n();
        }
        return view3;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.ct6;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Sns_Post_Outsider_Item_X2c_X2C";
    }
}
