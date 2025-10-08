package el;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.view.x2c.X2CFrameLayout;
import com.tencent.mm.view.x2c.X2CImageView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class s extends r75.g {
    @Override // r75.e0
    public String a() {
        return "sns_other_time_line_item_x2c";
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
        i0Var.p(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.jdl);
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        i0Var.f(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/sns_media_link_bg", R.drawable.b26));
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", q(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36380f), q(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36380f), q(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36380f), q(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36380f));
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        X2CFrameLayout x2CFrameLayout = (X2CFrameLayout) h(context, "com.tencent.mm.view.x2c.X2CFrameLayout", 1);
        if (x2CFrameLayout == null) {
            x2CFrameLayout = new X2CFrameLayout(context, q0.f343066d);
        }
        X2CFrameLayout x2CFrameLayout2 = x2CFrameLayout;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", -1);
        i0Var.x(context, layoutParams, "X2CLinearLayout.LayoutParams", 16);
        i0Var.F(context, x2CFrameLayout2, "com.tencent.mm.view.x2c.X2CFrameLayout", q(context, x2CFrameLayout2, "com.tencent.mm.view.x2c.X2CFrameLayout", 1, 42.0f, 0));
        i0Var.H(context, x2CFrameLayout2, "com.tencent.mm.view.x2c.X2CFrameLayout", 1);
        x2CFrameLayout2.setLayoutParams(layoutParams);
        viewGroup.addView(x2CFrameLayout2);
        View tagImageView = (TagImageView) h(context, "com.tencent.mm.plugin.sns.ui.TagImageView", 2);
        if (tagImageView == null) {
            tagImageView = new TagImageView(context, q0.f343066d);
        }
        View view = tagImageView;
        ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view, "com.tencent.mm.plugin.sns.ui.TagImageView", R.id.h9t);
        i0Var.B(context, layoutParams2, "X2CFrameLayout.LayoutParams", q(context, view, "com.tencent.mm.plugin.sns.ui.TagImageView", 1, 42.0f, 0));
        i0Var.y(context, layoutParams2, "X2CFrameLayout.LayoutParams", q(context, view, "com.tencent.mm.plugin.sns.ui.TagImageView", 1, 42.0f, 0));
        i0Var.C(context, view, "com.tencent.mm.plugin.sns.ui.TagImageView", q(context, view, "com.tencent.mm.plugin.sns.ui.TagImageView", 1, 350.0f, 0));
        i0Var.I(context, view, "com.tencent.mm.plugin.sns.ui.TagImageView", ImageView.ScaleType.CENTER_CROP);
        view.setContentDescription(t(context, view, "com.tencent.mm.plugin.sns.ui.TagImageView", "@string/sns_img", R.string.jar));
        i0Var.x(context, layoutParams2, "X2CFrameLayout.LayoutParams", 16);
        view.setLayoutParams(layoutParams2);
        x2CFrameLayout2.addView(view);
        d(context, view, "com.tencent.mm.plugin.sns.ui.TagImageView", false, 2);
        View x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 3);
        if (x2CImageView == null) {
            x2CImageView = new X2CImageView(context, q0.f343066d);
        }
        View view2 = x2CImageView;
        ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.view.x2c.X2CImageView", R.id.nh7);
        i0Var.B(context, layoutParams3, "X2CFrameLayout.LayoutParams", q(context, view2, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36511cs));
        i0Var.y(context, layoutParams3, "X2CFrameLayout.LayoutParams", q(context, view2, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36511cs));
        i0Var.C(context, view2, "com.tencent.mm.view.x2c.X2CImageView", q(context, view2, "com.tencent.mm.view.x2c.X2CImageView", 1, 350.0f, 0));
        view2.setImportantForAccessibility(2);
        i0Var.x(context, layoutParams3, "X2CFrameLayout.LayoutParams", 17);
        view2.setLayoutParams(layoutParams3);
        x2CFrameLayout2.addView(view2);
        d(context, view2, "com.tencent.mm.view.x2c.X2CImageView", false, 3);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 4);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view3 = x2CTextView;
        ViewGroup.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view3, "com.tencent.mm.view.x2c.X2CTextView", R.id.chh);
        i0Var.B(context, layoutParams4, "X2CFrameLayout.LayoutParams", q(context, view3, "com.tencent.mm.view.x2c.X2CTextView", 1, 42.0f, 0));
        i0Var.y(context, layoutParams4, "X2CFrameLayout.LayoutParams", q(context, view3, "com.tencent.mm.view.x2c.X2CTextView", 1, 42.0f, 0));
        i0Var.D(context, view3, "com.tencent.mm.view.x2c.X2CTextView", s(context, view3, "com.tencent.mm.view.x2c.X2CTextView", 3, 0));
        i0Var.l(context, view3, "com.tencent.mm.view.x2c.X2CTextView", TextUtils.TruncateAt.END);
        i0Var.o(context, view3, "com.tencent.mm.view.x2c.X2CTextView", 17);
        i0Var.f(context, view3, "com.tencent.mm.view.x2c.X2CTextView", r(context, view3, "com.tencent.mm.view.x2c.X2CTextView", "@color/BG_0", R.color.f35330a));
        i0Var.P(context, view3, "com.tencent.mm.view.x2c.X2CTextView", 8);
        i0Var.x(context, layoutParams4, "X2CFrameLayout.LayoutParams", 16);
        view3.setLayoutParams(layoutParams4);
        x2CFrameLayout2.addView(view3);
        d(context, view3, "com.tencent.mm.view.x2c.X2CTextView", false, 4);
        d(context, x2CFrameLayout2, "com.tencent.mm.view.x2c.X2CFrameLayout", false, 1);
        X2CLinearLayout x2CLinearLayout2 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 5);
        if (x2CLinearLayout2 == null) {
            x2CLinearLayout2 = new X2CLinearLayout(context, q0.f343066d);
        }
        X2CLinearLayout x2CLinearLayout3 = x2CLinearLayout2;
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams5, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams5, "X2CLinearLayout.LayoutParams", -1);
        i0Var.x(context, layoutParams5, "X2CLinearLayout.LayoutParams", 16);
        i0Var.o(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
        i0Var.H(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.c(context, layoutParams5, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36735j3), 0, 0, 0);
        x2CLinearLayout3.setLayoutParams(layoutParams5);
        viewGroup.addView(x2CLinearLayout3);
        View mMTextView = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 6);
        if (mMTextView == null) {
            mMTextView = new MMTextView(context, q0.f343066d);
        }
        View view4 = mMTextView;
        ViewGroup.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view4, "com.tencent.mm.ui.widget.MMTextView", R.id.odj);
        i0Var.B(context, layoutParams6, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams6, "X2CLinearLayout.LayoutParams", -2);
        i0Var.J(context, view4, "com.tencent.mm.ui.widget.MMTextView", false);
        i0Var.l(context, view4, "com.tencent.mm.ui.widget.MMTextView", TextUtils.TruncateAt.END);
        i0Var.N(context, view4, "com.tencent.mm.ui.widget.MMTextView", p(context, view4, "com.tencent.mm.ui.widget.MMTextView", "@color/normal_text_color", R.color.a0c));
        i0Var.O(context, view4, "com.tencent.mm.ui.widget.MMTextView", u(context, view4, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36665h2));
        view4.setLayoutParams(layoutParams6);
        x2CLinearLayout3.addView(view4);
        d(context, view4, "com.tencent.mm.ui.widget.MMTextView", false, 6);
        View mMTextView2 = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 7);
        if (mMTextView2 == null) {
            mMTextView2 = new MMTextView(context, q0.f343066d);
        }
        View view5 = mMTextView2;
        ViewGroup.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view5, "com.tencent.mm.ui.widget.MMTextView", R.id.m4o);
        i0Var.B(context, layoutParams7, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams7, "X2CLinearLayout.LayoutParams", -2);
        i0Var.J(context, view5, "com.tencent.mm.ui.widget.MMTextView", true);
        i0Var.N(context, view5, "com.tencent.mm.ui.widget.MMTextView", p(context, view5, "com.tencent.mm.ui.widget.MMTextView", "@color/sns_word_color", R.color.a6q));
        i0Var.O(context, view5, "com.tencent.mm.ui.widget.MMTextView", u(context, view5, "com.tencent.mm.ui.widget.MMTextView", 1, 12.0f, 0));
        view5.setLayoutParams(layoutParams7);
        x2CLinearLayout3.addView(view5);
        d(context, view5, "com.tencent.mm.ui.widget.MMTextView", false, 7);
        d(context, x2CLinearLayout3, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 5);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", true, 0);
        n();
        return viewGroup;
    }

    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        String str2;
        int i17;
        i0 i0Var;
        int i18;
        Context context2;
        View view;
        Context context3;
        i0 i0Var2;
        String str3;
        X2CImageView x2CImageView;
        TagImageView tagImageView;
        X2CLinearLayout x2CLinearLayout;
        if (i16 == 0) {
            o();
        }
        i0 i0Var3 = j0.f343046a;
        if (i16 == 0) {
            X2CLinearLayout x2CLinearLayout2 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            if (x2CLinearLayout2 != null) {
                i0Var3.p(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.jdl);
                i0Var3.f(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/sns_media_link_bg", R.drawable.b26));
                i0Var3.H(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
                x2CLinearLayout = x2CLinearLayout2;
                str2 = "com.tencent.mm.view.x2c.X2CLinearLayout";
                i17 = 0;
                i0Var = i0Var3;
                i18 = i16;
                context2 = context;
                i0Var3.d(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", q(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36380f), q(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36380f), q(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36380f), q(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36380f));
            } else {
                x2CLinearLayout = x2CLinearLayout2;
                str2 = "com.tencent.mm.view.x2c.X2CLinearLayout";
                i17 = 0;
                i0Var = i0Var3;
                i18 = i16;
                context2 = context;
            }
            g(context2, x2CLinearLayout, str2, i17);
            view = x2CLinearLayout;
        } else {
            str2 = "com.tencent.mm.view.x2c.X2CLinearLayout";
            i17 = 0;
            i0Var = i0Var3;
            i18 = i16;
            context2 = context;
            view = null;
        }
        if (i18 == 1) {
            view = (X2CFrameLayout) h(context2, "com.tencent.mm.view.x2c.X2CFrameLayout", 1);
            if (view != null) {
                context3 = context2;
                i0Var2 = i0Var;
                str3 = str2;
                i0Var2.F(context3, view, "com.tencent.mm.view.x2c.X2CFrameLayout", q(context, view, "com.tencent.mm.view.x2c.X2CFrameLayout", 1, 42.0f, 0));
                i0Var2.H(context3, view, "com.tencent.mm.view.x2c.X2CFrameLayout", 1);
            } else {
                context3 = context2;
                i0Var2 = i0Var;
                str3 = str2;
            }
            g(context3, view, "com.tencent.mm.view.x2c.X2CFrameLayout", 1);
        } else {
            context3 = context2;
            i0Var2 = i0Var;
            str3 = str2;
        }
        if (i16 == 2) {
            TagImageView tagImageView2 = (TagImageView) h(context3, "com.tencent.mm.plugin.sns.ui.TagImageView", 2);
            if (tagImageView2 != null) {
                i0Var2.p(context3, tagImageView2, "com.tencent.mm.plugin.sns.ui.TagImageView", R.id.h9t);
                tagImageView = tagImageView2;
                i0Var2.C(context3, tagImageView, "com.tencent.mm.plugin.sns.ui.TagImageView", q(context, tagImageView2, "com.tencent.mm.plugin.sns.ui.TagImageView", 1, 350.0f, 0));
                i0Var2.I(context3, tagImageView, "com.tencent.mm.plugin.sns.ui.TagImageView", ImageView.ScaleType.CENTER_CROP);
                tagImageView.setContentDescription(t(context, tagImageView, "com.tencent.mm.plugin.sns.ui.TagImageView", "@string/sns_img", R.string.jar));
            } else {
                tagImageView = tagImageView2;
            }
            g(context3, tagImageView, "com.tencent.mm.plugin.sns.ui.TagImageView", 2);
            view = tagImageView;
        }
        if (i16 == 3) {
            X2CImageView x2CImageView2 = (X2CImageView) h(context3, "com.tencent.mm.view.x2c.X2CImageView", 3);
            if (x2CImageView2 != null) {
                i0Var2.p(context3, x2CImageView2, "com.tencent.mm.view.x2c.X2CImageView", R.id.nh7);
                x2CImageView = x2CImageView2;
                i0Var2.C(context3, x2CImageView, "com.tencent.mm.view.x2c.X2CImageView", q(context, x2CImageView2, "com.tencent.mm.view.x2c.X2CImageView", 1, 350.0f, 0));
                x2CImageView.setImportantForAccessibility(2);
            } else {
                x2CImageView = x2CImageView2;
            }
            g(context3, x2CImageView, "com.tencent.mm.view.x2c.X2CImageView", 3);
            view = x2CImageView;
        }
        if (i16 == 4) {
            view = (X2CTextView) h(context3, "com.tencent.mm.view.x2c.X2CTextView", 4);
            if (view != null) {
                i0Var2.p(context3, view, "com.tencent.mm.view.x2c.X2CTextView", R.id.chh);
                i0Var2.D(context3, view, "com.tencent.mm.view.x2c.X2CTextView", s(context, view, "com.tencent.mm.view.x2c.X2CTextView", 3, 0));
                i0Var2.l(context3, view, "com.tencent.mm.view.x2c.X2CTextView", TextUtils.TruncateAt.END);
                i0Var2.o(context3, view, "com.tencent.mm.view.x2c.X2CTextView", 17);
                i0Var2.f(context3, view, "com.tencent.mm.view.x2c.X2CTextView", r(context, view, "com.tencent.mm.view.x2c.X2CTextView", "@color/BG_0", R.color.f35330a));
                i0Var2.P(context3, view, "com.tencent.mm.view.x2c.X2CTextView", 8);
            }
            g(context3, view, "com.tencent.mm.view.x2c.X2CTextView", 4);
        }
        if (i16 == 5) {
            view = (X2CLinearLayout) h(context3, str3, 5);
            if (view != null) {
                i0Var2.o(context3, view, str3, 16);
                i0Var2.H(context3, view, str3, 1);
            }
            g(context3, view, str3, 5);
        }
        if (i16 == 6) {
            view = (MMTextView) h(context3, "com.tencent.mm.ui.widget.MMTextView", 6);
            if (view != null) {
                i0Var2.p(context3, view, "com.tencent.mm.ui.widget.MMTextView", R.id.odj);
                i0Var2.J(context3, view, "com.tencent.mm.ui.widget.MMTextView", false);
                i0Var2.l(context3, view, "com.tencent.mm.ui.widget.MMTextView", TextUtils.TruncateAt.END);
                i0Var2.N(context3, view, "com.tencent.mm.ui.widget.MMTextView", p(context, view, "com.tencent.mm.ui.widget.MMTextView", "@color/normal_text_color", R.color.a0c));
                i0Var2.O(context3, view, "com.tencent.mm.ui.widget.MMTextView", u(context, view, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36665h2));
            }
            g(context3, view, "com.tencent.mm.ui.widget.MMTextView", 6);
        }
        if (i16 == 7) {
            view = (MMTextView) h(context3, "com.tencent.mm.ui.widget.MMTextView", 7);
            if (view != null) {
                i0Var2.p(context3, view, "com.tencent.mm.ui.widget.MMTextView", R.id.m4o);
                i0Var2.J(context3, view, "com.tencent.mm.ui.widget.MMTextView", true);
                i0Var2.N(context3, view, "com.tencent.mm.ui.widget.MMTextView", p(context, view, "com.tencent.mm.ui.widget.MMTextView", "@color/sns_word_color", R.color.a6q));
                i0Var2.O(context3, view, "com.tencent.mm.ui.widget.MMTextView", u(context, view, "com.tencent.mm.ui.widget.MMTextView", 1, 12.0f, 0));
            }
            g(context3, view, "com.tencent.mm.ui.widget.MMTextView", 7);
        }
        if (i16 == 7) {
            n();
        }
        return view;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.csy;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Sns_Other_Time_Line_Item_X2c_X2C";
    }
}
