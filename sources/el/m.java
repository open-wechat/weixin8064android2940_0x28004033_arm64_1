package el;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.x2c.X2CFrameLayout;
import com.tencent.mm.view.x2c.X2CImageView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CRelativeLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class m extends r75.g {
    @Override // r75.e0
    public String a() {
        return "sns_finder_live_time_line_item_x2c";
    }

    @Override // r75.g
    public View c(Context context) {
        o();
        ViewGroup x2CRelativeLayout = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0);
        if (x2CRelativeLayout == null) {
            x2CRelativeLayout = new X2CRelativeLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup = x2CRelativeLayout;
        ViewGroup.LayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(context, q0.f343066d);
        i0 i0Var = j0.f343046a;
        i0Var.p(context, viewGroup, "com.tencent.mm.view.x2c.X2CRelativeLayout", R.id.n8j);
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        View x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 1);
        if (x2CImageView == null) {
            x2CImageView = new X2CImageView(context, q0.f343066d);
        }
        View view = x2CImageView;
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view, "com.tencent.mm.view.x2c.X2CImageView", R.id.n8n);
        i0Var.B(context, layoutParams, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.I(context, view, "com.tencent.mm.view.x2c.X2CImageView", ImageView.ScaleType.CENTER_CROP);
        i0Var.K(context, view, "com.tencent.mm.view.x2c.X2CImageView", r(context, view, "com.tencent.mm.view.x2c.X2CImageView", "@color/BG_3", R.color.f35333d));
        view.setLayoutParams(layoutParams);
        viewGroup.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CImageView", false, 1);
        View x2CFrameLayout = (X2CFrameLayout) h(context, "com.tencent.mm.view.x2c.X2CFrameLayout", 2);
        if (x2CFrameLayout == null) {
            x2CFrameLayout = new X2CFrameLayout(context, q0.f343066d);
        }
        View view2 = x2CFrameLayout;
        ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.view.x2c.X2CFrameLayout", R.id.icp);
        i0Var.B(context, layoutParams2, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams2, "X2CRelativeLayout.LayoutParams", -1);
        view2.setLayoutParams(layoutParams2);
        viewGroup.addView(view2);
        d(context, view2, "com.tencent.mm.view.x2c.X2CFrameLayout", false, 2);
        X2CLinearLayout x2CLinearLayout = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 3);
        if (x2CLinearLayout == null) {
            x2CLinearLayout = new X2CLinearLayout(context, q0.f343066d);
        }
        X2CLinearLayout x2CLinearLayout2 = x2CLinearLayout;
        ViewGroup.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.frm);
        i0Var.B(context, layoutParams3, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams3, "X2CRelativeLayout.LayoutParams", q(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 18.0f, 0));
        i0Var.o(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
        i0Var.f(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/finder_live_logo_bg", R.drawable.a4y));
        i0Var.G(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", q(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36537dh));
        i0Var.P(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 8);
        i0Var.c(context, layoutParams3, "X2CRelativeLayout.LayoutParams", q(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36462bl), q(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36462bl), q(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36462bl), q(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36462bl));
        x2CLinearLayout2.setLayoutParams(layoutParams3);
        viewGroup.addView(x2CLinearLayout2);
        View weImageView = (WeImageView) h(context, "com.tencent.mm.ui.widget.imageview.WeImageView", 4);
        if (weImageView == null) {
            weImageView = new WeImageView(context, q0.f343066d);
        }
        View view3 = weImageView;
        ViewGroup.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams4, "X2CLinearLayout.LayoutParams", q(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", 0, 0.0f, R.dimen.f36490c9));
        i0Var.y(context, layoutParams4, "X2CLinearLayout.LayoutParams", q(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", 0, 0.0f, R.dimen.f36490c9));
        i0Var.K(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", r(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", "@raw/finder_live_logo", R.raw.finder_live_logo));
        r75.j jVar = r75.k.f343047a;
        jVar.a(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", p(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", "@color/White", R.color.f35393an));
        i0Var.c(context, layoutParams4, "X2CLinearLayout.LayoutParams", q(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", 0, 0.0f, R.dimen.f36462bl), 0, 0, 0);
        view3.setLayoutParams(layoutParams4);
        x2CLinearLayout2.addView(view3);
        d(context, view3, "com.tencent.mm.ui.widget.imageview.WeImageView", false, 4);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 5);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view4 = x2CTextView;
        ViewGroup.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view4, "com.tencent.mm.view.x2c.X2CTextView", R.id.frn);
        i0Var.B(context, layoutParams5, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams5, "X2CLinearLayout.LayoutParams", -2);
        i0Var.L(context, view4, "com.tencent.mm.view.x2c.X2CTextView", t(context, view4, "com.tencent.mm.view.x2c.X2CTextView", "@string/finder_live_share_tag_text", R.string.ecz));
        i0Var.N(context, view4, "com.tencent.mm.view.x2c.X2CTextView", p(context, view4, "com.tencent.mm.view.x2c.X2CTextView", "@color/White", R.color.f35393an));
        i0Var.O(context, view4, "com.tencent.mm.view.x2c.X2CTextView", u(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36403a1));
        i0Var.c(context, layoutParams5, "X2CLinearLayout.LayoutParams", q(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36459bj), 0, q(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36550dv), 0);
        view4.setLayoutParams(layoutParams5);
        x2CLinearLayout2.addView(view4);
        d(context, view4, "com.tencent.mm.view.x2c.X2CTextView", false, 5);
        d(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 3);
        X2CLinearLayout x2CLinearLayout3 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 6);
        if (x2CLinearLayout3 == null) {
            x2CLinearLayout3 = new X2CLinearLayout(context, q0.f343066d);
        }
        X2CLinearLayout x2CLinearLayout4 = x2CLinearLayout3;
        ViewGroup.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.f7z);
        i0Var.B(context, layoutParams6, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams6, "X2CRelativeLayout.LayoutParams", q(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 18.0f, 0));
        i0Var.o(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
        i0Var.f(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/finder_live_logo_grey_bg", R.drawable.a4z));
        i0Var.G(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", q(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36537dh));
        i0Var.P(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 8);
        i0Var.c(context, layoutParams6, "X2CRelativeLayout.LayoutParams", q(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36462bl), q(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36462bl), q(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36462bl), q(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36462bl));
        x2CLinearLayout4.setLayoutParams(layoutParams6);
        viewGroup.addView(x2CLinearLayout4);
        View weImageView2 = (WeImageView) h(context, "com.tencent.mm.ui.widget.imageview.WeImageView", 7);
        if (weImageView2 == null) {
            weImageView2 = new WeImageView(context, q0.f343066d);
        }
        View view5 = weImageView2;
        ViewGroup.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams7, "X2CLinearLayout.LayoutParams", q(context, view5, "com.tencent.mm.ui.widget.imageview.WeImageView", 0, 0.0f, R.dimen.f36490c9));
        i0Var.y(context, layoutParams7, "X2CLinearLayout.LayoutParams", q(context, view5, "com.tencent.mm.ui.widget.imageview.WeImageView", 0, 0.0f, R.dimen.f36490c9));
        i0Var.K(context, view5, "com.tencent.mm.ui.widget.imageview.WeImageView", r(context, view5, "com.tencent.mm.ui.widget.imageview.WeImageView", "@raw/finder_live_logo", R.raw.finder_live_logo));
        jVar.a(context, view5, "com.tencent.mm.ui.widget.imageview.WeImageView", p(context, view5, "com.tencent.mm.ui.widget.imageview.WeImageView", "@color/White", R.color.f35393an));
        i0Var.c(context, layoutParams7, "X2CLinearLayout.LayoutParams", q(context, view5, "com.tencent.mm.ui.widget.imageview.WeImageView", 0, 0.0f, R.dimen.f36462bl), 0, 0, 0);
        view5.setLayoutParams(layoutParams7);
        x2CLinearLayout4.addView(view5);
        d(context, view5, "com.tencent.mm.ui.widget.imageview.WeImageView", false, 7);
        View x2CTextView2 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 8);
        if (x2CTextView2 == null) {
            x2CTextView2 = new X2CTextView(context, q0.f343066d);
        }
        View view6 = x2CTextView2;
        ViewGroup.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view6, "com.tencent.mm.view.x2c.X2CTextView", R.id.f41240f80);
        i0Var.B(context, layoutParams8, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams8, "X2CLinearLayout.LayoutParams", -2);
        i0Var.L(context, view6, "com.tencent.mm.view.x2c.X2CTextView", t(context, view6, "com.tencent.mm.view.x2c.X2CTextView", "@string/finder_live_end", R.string.dcj));
        i0Var.N(context, view6, "com.tencent.mm.view.x2c.X2CTextView", p(context, view6, "com.tencent.mm.view.x2c.X2CTextView", "@color/White", R.color.f35393an));
        i0Var.O(context, view6, "com.tencent.mm.view.x2c.X2CTextView", u(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36403a1));
        i0Var.c(context, layoutParams8, "X2CLinearLayout.LayoutParams", q(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36459bj), 0, q(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36550dv), 0);
        view6.setLayoutParams(layoutParams8);
        x2CLinearLayout4.addView(view6);
        d(context, view6, "com.tencent.mm.view.x2c.X2CTextView", false, 8);
        d(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 6);
        X2CFrameLayout x2CFrameLayout2 = (X2CFrameLayout) h(context, "com.tencent.mm.view.x2c.X2CFrameLayout", 9);
        if (x2CFrameLayout2 == null) {
            x2CFrameLayout2 = new X2CFrameLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup2 = x2CFrameLayout2;
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, viewGroup2, "com.tencent.mm.view.x2c.X2CFrameLayout", R.id.rll);
        i0Var.B(context, layoutParams9, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams9, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.F(context, viewGroup2, "com.tencent.mm.view.x2c.X2CFrameLayout", q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CFrameLayout", 0, 0.0f, R.dimen.f36539dj));
        layoutParams9.addRule(12, -1);
        i0Var.P(context, viewGroup2, "com.tencent.mm.view.x2c.X2CFrameLayout", 8);
        i0Var.f(context, viewGroup2, "com.tencent.mm.view.x2c.X2CFrameLayout", r(context, viewGroup2, "com.tencent.mm.view.x2c.X2CFrameLayout", "@drawable/finder_share_bottom_gradient_background", R.drawable.acg));
        i0Var.d(context, viewGroup2, "com.tencent.mm.view.x2c.X2CFrameLayout", 0, 0, 0, q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CFrameLayout", 0, 0.0f, R.dimen.f36550dv));
        viewGroup2.setLayoutParams(layoutParams9);
        viewGroup.addView(viewGroup2);
        View x2CTextView3 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 10);
        if (x2CTextView3 == null) {
            x2CTextView3 = new X2CTextView(context, q0.f343066d);
        }
        View view7 = x2CTextView3;
        ViewGroup.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view7, "com.tencent.mm.view.x2c.X2CTextView", R.id.f41170rm0);
        i0Var.B(context, layoutParams10, "X2CFrameLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams10, "X2CFrameLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams10, "X2CFrameLayout.LayoutParams", 80);
        i0Var.l(context, view7, "com.tencent.mm.view.x2c.X2CTextView", TextUtils.TruncateAt.END);
        i0Var.D(context, view7, "com.tencent.mm.view.x2c.X2CTextView", s(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 1, 0));
        i0Var.N(context, view7, "com.tencent.mm.view.x2c.X2CTextView", p(context, view7, "com.tencent.mm.view.x2c.X2CTextView", "@color/BW_100_Alpha_0_8", R.color.BW_100_Alpha_0_8));
        i0Var.O(context, view7, "com.tencent.mm.view.x2c.X2CTextView", u(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36600f9));
        i0Var.c(context, layoutParams10, "X2CFrameLayout.LayoutParams", q(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36550dv), 0, q(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36550dv), 0);
        view7.setLayoutParams(layoutParams10);
        viewGroup2.addView(view7);
        d(context, view7, "com.tencent.mm.view.x2c.X2CTextView", false, 10);
        d(context, viewGroup2, "com.tencent.mm.view.x2c.X2CFrameLayout", false, 9);
        View x2CTextView4 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 11);
        if (x2CTextView4 == null) {
            x2CTextView4 = new X2CTextView(context, q0.f343066d);
        }
        View view8 = x2CTextView4;
        ViewGroup.LayoutParams layoutParams11 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view8, "com.tencent.mm.view.x2c.X2CTextView", R.id.e_l);
        i0Var.B(context, layoutParams11, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams11, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams11, "X2CRelativeLayout.LayoutParams", 17);
        i0Var.o(context, view8, "com.tencent.mm.view.x2c.X2CTextView", 17);
        i0Var.N(context, view8, "com.tencent.mm.view.x2c.X2CTextView", p(context, view8, "com.tencent.mm.view.x2c.X2CTextView", "#b3ffffff", 0));
        i0Var.O(context, view8, "com.tencent.mm.view.x2c.X2CTextView", u(context, view8, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36662gz));
        i0Var.P(context, view8, "com.tencent.mm.view.x2c.X2CTextView", 8);
        i0Var.v(context, layoutParams11, "X2CRelativeLayout.LayoutParams", -1);
        view8.setLayoutParams(layoutParams11);
        viewGroup.addView(view8);
        d(context, view8, "com.tencent.mm.view.x2c.X2CTextView", false, 11);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CRelativeLayout", true, 0);
        n();
        return viewGroup;
    }

    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        View view;
        String str2;
        String str3;
        i0 i0Var;
        int i17;
        Context context2;
        Context context3;
        int i18;
        String str4;
        i0 i0Var2;
        int i19;
        int i26;
        String str5;
        View view2;
        View view3;
        if (i16 == 0) {
            o();
        }
        if (i16 == 0) {
            view = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0);
            if (view != null) {
                view.setId(R.id.n8j);
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0);
        } else {
            view = null;
        }
        i0 i0Var3 = j0.f343046a;
        if (i16 == 1) {
            View view4 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 1);
            if (view4 != null) {
                i0Var3.p(context, view4, "com.tencent.mm.view.x2c.X2CImageView", R.id.n8n);
                i0Var3.I(context, view4, "com.tencent.mm.view.x2c.X2CImageView", ImageView.ScaleType.CENTER_CROP);
                i0Var3.K(context, view4, "com.tencent.mm.view.x2c.X2CImageView", r(context, view4, "com.tencent.mm.view.x2c.X2CImageView", "@color/BG_3", R.color.f35333d));
            }
            g(context, view4, "com.tencent.mm.view.x2c.X2CImageView", 1);
            view = view4;
        }
        if (i16 == 2) {
            view = (X2CFrameLayout) h(context, "com.tencent.mm.view.x2c.X2CFrameLayout", 2);
            if (view != null) {
                view.setId(R.id.icp);
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CFrameLayout", 2);
        }
        if (i16 == 3) {
            View view5 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 3);
            if (view5 != null) {
                i0Var3.p(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.frm);
                i0Var3.o(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
                i0Var3.f(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/finder_live_logo_bg", R.drawable.a4y));
                i0Var3.G(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", q(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36537dh));
                i0Var3.P(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", 8);
            }
            g(context, view5, "com.tencent.mm.view.x2c.X2CLinearLayout", 3);
            view = view5;
        }
        if (i16 == 4) {
            WeImageView weImageView = (WeImageView) h(context, "com.tencent.mm.ui.widget.imageview.WeImageView", 4);
            if (weImageView != null) {
                weImageView.setImageDrawable(r(context, weImageView, "com.tencent.mm.ui.widget.imageview.WeImageView", "@raw/finder_live_logo", R.raw.finder_live_logo));
                weImageView.setIconColor(p(context, weImageView, "com.tencent.mm.ui.widget.imageview.WeImageView", "@color/White", R.color.f35393an));
            }
            g(context, weImageView, "com.tencent.mm.ui.widget.imageview.WeImageView", 4);
            view = weImageView;
        }
        if (i16 == 5) {
            View view6 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 5);
            if (view6 != null) {
                i0Var3.p(context, view6, "com.tencent.mm.view.x2c.X2CTextView", R.id.frn);
                view3 = view6;
                i0Var3.L(context, view3, "com.tencent.mm.view.x2c.X2CTextView", t(context, view6, "com.tencent.mm.view.x2c.X2CTextView", "@string/finder_live_share_tag_text", R.string.ecz));
                i0Var3.N(context, view3, "com.tencent.mm.view.x2c.X2CTextView", p(context, view3, "com.tencent.mm.view.x2c.X2CTextView", "@color/White", R.color.f35393an));
                str2 = "com.tencent.mm.view.x2c.X2CTextView";
                i0Var3.O(context, view3, str2, u(context, view3, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36403a1));
            } else {
                view3 = view6;
                str2 = "com.tencent.mm.view.x2c.X2CTextView";
            }
            g(context, view3, str2, 5);
            view = view3;
        } else {
            str2 = "com.tencent.mm.view.x2c.X2CTextView";
        }
        if (i16 == 6) {
            View view7 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 6);
            if (view7 != null) {
                i0Var3.p(context, view7, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.f7z);
                i0Var3.o(context, view7, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
                i0Var3.f(context, view7, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, view7, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/finder_live_logo_grey_bg", R.drawable.a4z));
                view2 = view7;
                i0Var3.G(context, view2, "com.tencent.mm.view.x2c.X2CLinearLayout", q(context, view7, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36537dh));
                i0Var3.P(context, view2, "com.tencent.mm.view.x2c.X2CLinearLayout", 8);
            } else {
                view2 = view7;
            }
            g(context, view2, "com.tencent.mm.view.x2c.X2CLinearLayout", 6);
            view = view2;
        }
        if (i16 == 7) {
            WeImageView weImageView2 = (WeImageView) h(context, "com.tencent.mm.ui.widget.imageview.WeImageView", 7);
            if (weImageView2 != null) {
                weImageView2.setImageDrawable(r(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", "@raw/finder_live_logo", R.raw.finder_live_logo));
                weImageView2.setIconColor(p(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", "@color/White", R.color.f35393an));
            }
            g(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", 7);
            view = weImageView2;
        }
        if (i16 == 8) {
            View view8 = (X2CTextView) h(context, str2, 8);
            if (view8 != null) {
                i0Var3.p(context, view8, str2, R.id.f41240f80);
                i0Var3.L(context, view8, str2, t(context, view8, "com.tencent.mm.view.x2c.X2CTextView", "@string/finder_live_end", R.string.dcj));
                i0Var3.N(context, view8, str2, p(context, view8, "com.tencent.mm.view.x2c.X2CTextView", "@color/White", R.color.f35393an));
                i0Var3.O(context, view8, str2, u(context, view8, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36403a1));
            }
            g(context, view8, str2, 8);
            view = view8;
        }
        if (i16 == 9) {
            View view9 = (X2CFrameLayout) h(context, "com.tencent.mm.view.x2c.X2CFrameLayout", 9);
            if (view9 != null) {
                i0Var3.p(context, view9, "com.tencent.mm.view.x2c.X2CFrameLayout", R.id.rll);
                view = view9;
                i0Var3.F(context, view9, "com.tencent.mm.view.x2c.X2CFrameLayout", q(context, view, "com.tencent.mm.view.x2c.X2CFrameLayout", 0, 0.0f, R.dimen.f36539dj));
                i0Var3.P(context, view9, "com.tencent.mm.view.x2c.X2CFrameLayout", 8);
                i0Var3.f(context, view9, "com.tencent.mm.view.x2c.X2CFrameLayout", r(context, view, "com.tencent.mm.view.x2c.X2CFrameLayout", "@drawable/finder_share_bottom_gradient_background", R.drawable.acg));
                str3 = str2;
                i26 = 9;
                str5 = "com.tencent.mm.view.x2c.X2CFrameLayout";
                i17 = i16;
                i0Var = i0Var3;
                context2 = context;
                i0Var3.d(context, view, "com.tencent.mm.view.x2c.X2CFrameLayout", 0, 0, 0, q(context, view, "com.tencent.mm.view.x2c.X2CFrameLayout", 0, 0.0f, R.dimen.f36550dv));
            } else {
                view = view9;
                str3 = str2;
                i26 = 9;
                str5 = "com.tencent.mm.view.x2c.X2CFrameLayout";
                i0Var = i0Var3;
                i17 = i16;
                context2 = context;
            }
            g(context2, view, str5, i26);
        } else {
            str3 = str2;
            i0Var = i0Var3;
            i17 = i16;
            context2 = context;
        }
        if (i17 == 10) {
            View view10 = (X2CTextView) h(context2, str3, 10);
            if (view10 != null) {
                i0 i0Var4 = i0Var;
                i0Var4.p(context2, view10, str3, R.id.f41170rm0);
                i0Var4.l(context2, view10, str3, TextUtils.TruncateAt.END);
                i0Var2 = i0Var4;
                context3 = context2;
                i18 = i17;
                i19 = 8;
                i0Var2.D(context3, view10, str3, s(context, view10, "com.tencent.mm.view.x2c.X2CTextView", 1, 0));
                i0Var2.N(context3, view10, str3, p(context, view10, "com.tencent.mm.view.x2c.X2CTextView", "@color/BW_100_Alpha_0_8", R.color.BW_100_Alpha_0_8));
                str4 = str3;
                i0Var2.O(context3, view10, str4, u(context, view10, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36600f9));
            } else {
                context3 = context2;
                i18 = i17;
                str4 = str3;
                i0Var2 = i0Var;
                i19 = 8;
            }
            g(context3, view10, str4, 10);
            view = view10;
        } else {
            context3 = context2;
            i18 = i17;
            str4 = str3;
            i0Var2 = i0Var;
            i19 = 8;
        }
        if (i18 == 11) {
            View view11 = (X2CTextView) h(context3, str4, 11);
            if (view11 != null) {
                i0Var2.p(context3, view11, str4, R.id.e_l);
                i0Var2.o(context3, view11, str4, 17);
                i0Var2.N(context3, view11, str4, p(context, view11, "com.tencent.mm.view.x2c.X2CTextView", "#b3ffffff", 0));
                i0Var2.O(context3, view11, str4, u(context, view11, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36662gz));
                i0Var2.P(context3, view11, str4, i19);
            }
            g(context3, view11, str4, 11);
            view = view11;
        }
        if (i18 == 11) {
            n();
        }
        return view;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.crn;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Sns_Finder_Live_Time_Line_Item_X2c_X2C";
    }
}
