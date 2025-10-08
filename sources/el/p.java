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
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.x2c.X2CFrameLayout;
import com.tencent.mm.view.x2c.X2CImageView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import com.tencent.mm.view.x2c.X2CView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class p extends r75.g {
    @Override // r75.e0
    public String a() {
        return "sns_media_music_item_x2c";
    }

    @Override // r75.g
    public View c(Context context) {
        o();
        ViewGroup x2CLinearLayout = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        if (x2CLinearLayout == null) {
            x2CLinearLayout = new X2CLinearLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup = x2CLinearLayout;
        ViewGroup.LayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(context, q0.f343066d);
        i0 i0Var = j0.f343046a;
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        i0Var.o(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        ViewGroup roundCornerRelativeLayout = (RoundCornerRelativeLayout) h(context, "com.tencent.mm.ui.widget.RoundCornerRelativeLayout", 1);
        if (roundCornerRelativeLayout == null) {
            roundCornerRelativeLayout = new RoundCornerRelativeLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup2 = roundCornerRelativeLayout;
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, viewGroup2, "com.tencent.mm.ui.widget.RoundCornerRelativeLayout", R.id.m7z);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, viewGroup2, "com.tencent.mm.ui.widget.RoundCornerRelativeLayout", 1, 268.0f, 0));
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, viewGroup2, "com.tencent.mm.ui.widget.RoundCornerRelativeLayout", 0, 0.0f, R.dimen.f36466bo));
        viewGroup2.setLayoutParams(layoutParams);
        viewGroup.addView(viewGroup2);
        View x2CView = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 2);
        if (x2CView == null) {
            x2CView = new X2CView(context, q0.f343066d);
        }
        View view = x2CView;
        ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view, "com.tencent.mm.view.x2c.X2CView", R.id.asz);
        i0Var.B(context, layoutParams2, "RoundCornerRelativeLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams2, "RoundCornerRelativeLayout.LayoutParams", -1);
        view.setLayoutParams(layoutParams2);
        viewGroup2.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CView", false, 2);
        ViewGroup x2CFrameLayout = (X2CFrameLayout) h(context, "com.tencent.mm.view.x2c.X2CFrameLayout", 3);
        if (x2CFrameLayout == null) {
            x2CFrameLayout = new X2CFrameLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup3 = x2CFrameLayout;
        ViewGroup.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams3, "RoundCornerRelativeLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams3, "RoundCornerRelativeLayout.LayoutParams", -1);
        viewGroup3.setLayoutParams(layoutParams3);
        viewGroup2.addView(viewGroup3);
        X2CLinearLayout x2CLinearLayout2 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 4);
        if (x2CLinearLayout2 == null) {
            x2CLinearLayout2 = new X2CLinearLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup4 = x2CLinearLayout2;
        ViewGroup.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, viewGroup4, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.jyc);
        i0Var.f(context, viewGroup4, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, viewGroup4, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/sns_music_mv_light_gradient_bg", R.drawable.b29));
        i0Var.B(context, layoutParams4, "X2CFrameLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams4, "X2CFrameLayout.LayoutParams", -1);
        i0Var.o(context, viewGroup4, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
        i0Var.H(context, viewGroup4, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        viewGroup4.setLayoutParams(layoutParams4);
        viewGroup3.addView(viewGroup4);
        View x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 5);
        if (x2CImageView == null) {
            x2CImageView = new X2CImageView(context, q0.f343066d);
        }
        View view2 = x2CImageView;
        ViewGroup.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.view.x2c.X2CImageView", R.id.bpn);
        i0Var.B(context, layoutParams5, "X2CLinearLayout.LayoutParams", q(context, view2, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36466bo));
        i0Var.y(context, layoutParams5, "X2CLinearLayout.LayoutParams", q(context, view2, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36466bo));
        i0Var.I(context, view2, "com.tencent.mm.view.x2c.X2CImageView", ImageView.ScaleType.CENTER_CROP);
        i0Var.K(context, view2, "com.tencent.mm.view.x2c.X2CImageView", r(context, view2, "com.tencent.mm.view.x2c.X2CImageView", "@drawable/music_mv_cover_empty_lightmode", R.drawable.ar7));
        view2.setLayoutParams(layoutParams5);
        viewGroup4.addView(view2);
        d(context, view2, "com.tencent.mm.view.x2c.X2CImageView", false, 5);
        X2CLinearLayout x2CLinearLayout3 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 6);
        if (x2CLinearLayout3 == null) {
            x2CLinearLayout3 = new X2CLinearLayout(context, q0.f343066d);
        }
        X2CLinearLayout x2CLinearLayout4 = x2CLinearLayout3;
        ViewGroup.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams6, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 0.0f, 0));
        i0Var.y(context, layoutParams6, "X2CLinearLayout.LayoutParams", -1);
        i0Var.A(context, layoutParams6, "X2CLinearLayout.LayoutParams", 1.0f);
        i0Var.o(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
        i0Var.H(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.c(context, layoutParams6, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36550dv), 0, 0, 0);
        x2CLinearLayout4.setLayoutParams(layoutParams6);
        viewGroup4.addView(x2CLinearLayout4);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 7);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view3 = x2CTextView;
        ViewGroup.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view3, "com.tencent.mm.view.x2c.X2CTextView", R.id.bpr);
        i0Var.B(context, layoutParams7, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams7, "X2CLinearLayout.LayoutParams", -2);
        i0Var.l(context, view3, "com.tencent.mm.view.x2c.X2CTextView", TextUtils.TruncateAt.END);
        i0Var.J(context, view3, "com.tencent.mm.view.x2c.X2CTextView", true);
        i0Var.N(context, view3, "com.tencent.mm.view.x2c.X2CTextView", p(context, view3, "com.tencent.mm.view.x2c.X2CTextView", "@color/normal_text_color", R.color.a0c));
        i0Var.O(context, view3, "com.tencent.mm.view.x2c.X2CTextView", u(context, view3, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36662gz));
        view3.setLayoutParams(layoutParams7);
        x2CLinearLayout4.addView(view3);
        d(context, view3, "com.tencent.mm.view.x2c.X2CTextView", false, 7);
        View x2CTextView2 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 8);
        if (x2CTextView2 == null) {
            x2CTextView2 = new X2CTextView(context, q0.f343066d);
        }
        View view4 = x2CTextView2;
        ViewGroup.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view4, "com.tencent.mm.view.x2c.X2CTextView", R.id.bpq);
        i0Var.B(context, layoutParams8, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams8, "X2CLinearLayout.LayoutParams", -2);
        i0Var.l(context, view4, "com.tencent.mm.view.x2c.X2CTextView", TextUtils.TruncateAt.END);
        i0Var.D(context, view4, "com.tencent.mm.view.x2c.X2CTextView", s(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 1, 0));
        i0Var.L(context, view4, "com.tencent.mm.view.x2c.X2CTextView", t(context, view4, "com.tencent.mm.view.x2c.X2CTextView", "BTS\u9632\u5f39\u5c11\u5e74\u56e2BTS\u9632\u5f39\u5c11\u5e74\u56e2", 0));
        i0Var.N(context, view4, "com.tencent.mm.view.x2c.X2CTextView", p(context, view4, "com.tencent.mm.view.x2c.X2CTextView", "@color/desc_text_color", R.color.f35705jj));
        i0Var.O(context, view4, "com.tencent.mm.view.x2c.X2CTextView", u(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36742ja));
        i0Var.P(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 8);
        i0Var.c(context, layoutParams8, "X2CLinearLayout.LayoutParams", 0, q(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 1, 4.0f, 0), 0, 0);
        view4.setLayoutParams(layoutParams8);
        x2CLinearLayout4.addView(view4);
        d(context, view4, "com.tencent.mm.view.x2c.X2CTextView", false, 8);
        View x2CView2 = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 9);
        if (x2CView2 == null) {
            x2CView2 = new X2CView(context, q0.f343066d);
        }
        View view5 = x2CView2;
        ViewGroup.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view5, "com.tencent.mm.view.x2c.X2CView", R.id.knz);
        i0Var.B(context, layoutParams9, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams9, "X2CLinearLayout.LayoutParams", q(context, view5, "com.tencent.mm.view.x2c.X2CView", 1, 0.0f, 0));
        i0Var.A(context, layoutParams9, "X2CLinearLayout.LayoutParams", 1.0f);
        i0Var.P(context, view5, "com.tencent.mm.view.x2c.X2CView", 8);
        view5.setLayoutParams(layoutParams9);
        x2CLinearLayout4.addView(view5);
        d(context, view5, "com.tencent.mm.view.x2c.X2CView", false, 9);
        View x2CTextView3 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 10);
        if (x2CTextView3 == null) {
            x2CTextView3 = new X2CTextView(context, q0.f343066d);
        }
        View view6 = x2CTextView3;
        ViewGroup.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view6, "com.tencent.mm.view.x2c.X2CTextView", R.id.bpp);
        i0Var.B(context, layoutParams10, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams10, "X2CLinearLayout.LayoutParams", -2);
        i0Var.l(context, view6, "com.tencent.mm.view.x2c.X2CTextView", TextUtils.TruncateAt.MIDDLE);
        i0Var.J(context, view6, "com.tencent.mm.view.x2c.X2CTextView", true);
        i0Var.N(context, view6, "com.tencent.mm.view.x2c.X2CTextView", p(context, view6, "com.tencent.mm.view.x2c.X2CTextView", "@color/hint_text_color", R.color.f36062tk));
        i0Var.O(context, view6, "com.tencent.mm.view.x2c.X2CTextView", u(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36397w));
        i0Var.P(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 8);
        i0Var.c(context, layoutParams10, "X2CLinearLayout.LayoutParams", 0, 0, 0, q(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 1, 6.0f, 0));
        view6.setLayoutParams(layoutParams10);
        x2CLinearLayout4.addView(view6);
        d(context, view6, "com.tencent.mm.view.x2c.X2CTextView", false, 10);
        d(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 6);
        View weImageView = (WeImageView) h(context, "com.tencent.mm.ui.widget.imageview.WeImageView", 11);
        if (weImageView == null) {
            weImageView = new WeImageView(context, q0.f343066d);
        }
        View view7 = weImageView;
        ViewGroup.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", R.id.bpo);
        i0Var.B(context, layoutParams11, "X2CLinearLayout.LayoutParams", q(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 26.0f, 0));
        i0Var.y(context, layoutParams11, "X2CLinearLayout.LayoutParams", q(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 26.0f, 0));
        i0Var.I(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", ImageView.ScaleType.FIT_CENTER);
        i0Var.K(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", r(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", "@raw/icons_outlined_play2", R.raw.icons_outlined_play2));
        i0Var.d(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", q(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 1.0f, 0), q(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 1.0f, 0), q(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 1.0f, 0), q(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 1.0f, 0));
        i0Var.c(context, layoutParams11, "X2CLinearLayout.LayoutParams", q(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", 0, 0.0f, R.dimen.f36490c9), 0, q(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", 0, 0.0f, R.dimen.f36490c9), 0);
        view7.setLayoutParams(layoutParams11);
        viewGroup4.addView(view7);
        d(context, view7, "com.tencent.mm.ui.widget.imageview.WeImageView", false, 11);
        d(context, viewGroup4, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 4);
        d(context, viewGroup3, "com.tencent.mm.view.x2c.X2CFrameLayout", false, 3);
        d(context, viewGroup2, "com.tencent.mm.ui.widget.RoundCornerRelativeLayout", false, 1);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", true, 0);
        n();
        return viewGroup;
    }

    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        View view;
        int i17;
        int i18;
        WeImageView weImageView;
        String str2;
        Context context2;
        X2CLinearLayout x2CLinearLayout;
        if (i16 == 0) {
            o();
        }
        i0 i0Var = j0.f343046a;
        if (i16 == 0) {
            view = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            if (view != null) {
                i0Var.o(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
                i0Var.H(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        } else {
            view = null;
        }
        if (i16 == 1) {
            RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) h(context, "com.tencent.mm.ui.widget.RoundCornerRelativeLayout", 1);
            if (roundCornerRelativeLayout != null) {
                roundCornerRelativeLayout.setId(R.id.m7z);
            }
            g(context, roundCornerRelativeLayout, "com.tencent.mm.ui.widget.RoundCornerRelativeLayout", 1);
            view = roundCornerRelativeLayout;
        }
        if (i16 == 2) {
            view = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 2);
            if (view != null) {
                view.setId(R.id.asz);
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CView", 2);
        }
        if (i16 == 3) {
            view = (X2CFrameLayout) h(context, "com.tencent.mm.view.x2c.X2CFrameLayout", 3);
            g(context, view, "com.tencent.mm.view.x2c.X2CFrameLayout", 3);
        }
        if (i16 == 4) {
            X2CLinearLayout x2CLinearLayout2 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 4);
            if (x2CLinearLayout2 != null) {
                i0Var.p(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.jyc);
                x2CLinearLayout = x2CLinearLayout2;
                i0Var.f(context, x2CLinearLayout, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, x2CLinearLayout2, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/sns_music_mv_light_gradient_bg", R.drawable.b29));
                i0Var.o(context, x2CLinearLayout, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
                i0Var.H(context, x2CLinearLayout, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            } else {
                x2CLinearLayout = x2CLinearLayout2;
            }
            g(context, x2CLinearLayout, "com.tencent.mm.view.x2c.X2CLinearLayout", 4);
            view = x2CLinearLayout;
        }
        if (i16 == 5) {
            X2CImageView x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 5);
            if (x2CImageView != null) {
                i0Var.p(context, x2CImageView, "com.tencent.mm.view.x2c.X2CImageView", R.id.bpn);
                i0Var.I(context, x2CImageView, "com.tencent.mm.view.x2c.X2CImageView", ImageView.ScaleType.CENTER_CROP);
                i0Var.K(context, x2CImageView, "com.tencent.mm.view.x2c.X2CImageView", r(context, x2CImageView, "com.tencent.mm.view.x2c.X2CImageView", "@drawable/music_mv_cover_empty_lightmode", R.drawable.ar7));
            }
            g(context, x2CImageView, "com.tencent.mm.view.x2c.X2CImageView", 5);
            view = x2CImageView;
        }
        if (i16 == 6) {
            view = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 6);
            if (view != null) {
                i0Var.o(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
                i0Var.H(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 6);
        }
        if (i16 == 7) {
            X2CTextView x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 7);
            if (x2CTextView != null) {
                i0Var.p(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", R.id.bpr);
                i0Var.l(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", TextUtils.TruncateAt.END);
                i0Var.J(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", true);
                i0Var.N(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", p(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", "@color/normal_text_color", R.color.a0c));
                i0Var.O(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", u(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36662gz));
            }
            g(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", 7);
            view = x2CTextView;
        }
        if (i16 == 8) {
            X2CTextView x2CTextView2 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 8);
            if (x2CTextView2 != null) {
                i0Var.p(context, x2CTextView2, "com.tencent.mm.view.x2c.X2CTextView", R.id.bpq);
                i0Var.l(context, x2CTextView2, "com.tencent.mm.view.x2c.X2CTextView", TextUtils.TruncateAt.END);
                i0Var.D(context, x2CTextView2, "com.tencent.mm.view.x2c.X2CTextView", s(context, x2CTextView2, "com.tencent.mm.view.x2c.X2CTextView", 1, 0));
                i0Var.L(context, x2CTextView2, "com.tencent.mm.view.x2c.X2CTextView", t(context, x2CTextView2, "com.tencent.mm.view.x2c.X2CTextView", "BTS\u9632\u5f39\u5c11\u5e74\u56e2BTS\u9632\u5f39\u5c11\u5e74\u56e2", 0));
                i0Var.N(context, x2CTextView2, "com.tencent.mm.view.x2c.X2CTextView", p(context, x2CTextView2, "com.tencent.mm.view.x2c.X2CTextView", "@color/desc_text_color", R.color.f35705jj));
                i0Var.O(context, x2CTextView2, "com.tencent.mm.view.x2c.X2CTextView", u(context, x2CTextView2, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36742ja));
                i0Var.P(context, x2CTextView2, "com.tencent.mm.view.x2c.X2CTextView", 8);
            }
            g(context, x2CTextView2, "com.tencent.mm.view.x2c.X2CTextView", 8);
            view = x2CTextView2;
        }
        if (i16 == 9) {
            view = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 9);
            if (view != null) {
                i0Var.p(context, view, "com.tencent.mm.view.x2c.X2CView", R.id.knz);
                i0Var.P(context, view, "com.tencent.mm.view.x2c.X2CView", 8);
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CView", 9);
        }
        if (i16 == 10) {
            X2CTextView x2CTextView3 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 10);
            if (x2CTextView3 != null) {
                i0Var.p(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", R.id.bpp);
                i0Var.l(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", TextUtils.TruncateAt.MIDDLE);
                i0Var.J(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", true);
                i0Var.N(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", p(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", "@color/hint_text_color", R.color.f36062tk));
                i0Var.O(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", u(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36397w));
                i0Var.P(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", 8);
            }
            g(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", 10);
            view = x2CTextView3;
        }
        if (i16 == 11) {
            WeImageView weImageView2 = (WeImageView) h(context, "com.tencent.mm.ui.widget.imageview.WeImageView", 11);
            if (weImageView2 != null) {
                i0Var.p(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", R.id.bpo);
                i0Var.I(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", ImageView.ScaleType.FIT_CENTER);
                i0Var.K(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", r(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", "@raw/icons_outlined_play2", R.raw.icons_outlined_play2));
                weImageView = weImageView2;
                str2 = "com.tencent.mm.ui.widget.imageview.WeImageView";
                i17 = 11;
                i18 = i16;
                context2 = context;
                i0Var.d(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", q(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 1.0f, 0), q(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 1.0f, 0), q(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 1.0f, 0), q(context, weImageView2, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 1.0f, 0));
            } else {
                weImageView = weImageView2;
                str2 = "com.tencent.mm.ui.widget.imageview.WeImageView";
                i17 = 11;
                i18 = i16;
                context2 = context;
            }
            g(context2, weImageView, str2, i17);
            view = weImageView;
        } else {
            i17 = 11;
            i18 = i16;
        }
        if (i18 == i17) {
            n();
        }
        return view;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.csl;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Sns_Media_Music_Item_X2c_X2C";
    }
}
