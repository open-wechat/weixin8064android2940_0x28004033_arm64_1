package el;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.AnimImageView;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.view.x2c.X2CImageView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CProgressBar;
import com.tencent.mm.view.x2c.X2CRelativeLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import com.tencent.mm.view.x2c.X2CView;
import r75.i0;
import r75.j0;
import r75.j1;
import r75.q0;

/* loaded from: classes15.dex */
public class g extends r75.g {
    @Override // r75.e0
    public String a() {
        return "chatting_item_from_x2c";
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
        i0Var.h(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", false);
        i0Var.i(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", false);
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        i0Var.d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", q(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), 0, q(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), 0);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dbd, viewGroup, true);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.a(viewInflate.getLayoutParams(), layoutParams);
        viewInflate.setLayoutParams(layoutParams);
        ViewGroup x2CLinearLayout2 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 2);
        if (x2CLinearLayout2 == null) {
            x2CLinearLayout2 = new X2CLinearLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup2 = x2CLinearLayout2;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.c(context, layoutParams2, "X2CLinearLayout.LayoutParams", 0, q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0));
        viewGroup2.setLayoutParams(layoutParams2);
        viewGroup.addView(viewGroup2);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 3);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view = x2CTextView;
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view, "com.tencent.mm.view.x2c.X2CTextView", R.id.brc);
        i0Var.B(context, layoutParams3, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams3, "X2CLinearLayout.LayoutParams", -2);
        i0Var.o(context, view, "com.tencent.mm.view.x2c.X2CTextView", 19);
        i0Var.N(context, view, "com.tencent.mm.view.x2c.X2CTextView", p(context, view, "com.tencent.mm.view.x2c.X2CTextView", "@color/hint_text_color", R.color.f36062tk));
        i0Var.O(context, view, "com.tencent.mm.view.x2c.X2CTextView", u(context, view, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36742ja));
        i0Var.E(context, view, "com.tencent.mm.view.x2c.X2CTextView", q(context, view, "com.tencent.mm.view.x2c.X2CTextView", 1, 240.0f, 0));
        i0Var.J(context, view, "com.tencent.mm.view.x2c.X2CTextView", true);
        i0Var.P(context, view, "com.tencent.mm.view.x2c.X2CTextView", 8);
        i0Var.d(context, view, "com.tencent.mm.view.x2c.X2CTextView", q(context, view, "com.tencent.mm.view.x2c.X2CTextView", 1, 7.0f, 0), 0, q(context, view, "com.tencent.mm.view.x2c.X2CTextView", 1, 7.0f, 0), 0);
        i0Var.b(context, view, "com.tencent.mm.view.x2c.X2CTextView", q(context, view, "com.tencent.mm.view.x2c.X2CTextView", 1, 0.0f, 0), 1.0f);
        i0Var.c(context, layoutParams3, "X2CLinearLayout.LayoutParams", 0, 0, 0, q(context, view, "com.tencent.mm.view.x2c.X2CTextView", 1, 1.5f, 0));
        view.setLayoutParams(layoutParams3);
        viewGroup2.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CTextView", false, 3);
        X2CRelativeLayout x2CRelativeLayout = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 4);
        if (x2CRelativeLayout == null) {
            x2CRelativeLayout = new X2CRelativeLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup3 = x2CRelativeLayout;
        ViewGroup.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        viewGroup3.setLayoutParams(layoutParams4);
        viewGroup2.addView(viewGroup3);
        View mMNeat7extView = (MMNeat7extView) h(context, "com.tencent.mm.ui.widget.MMNeat7extView", 5);
        if (mMNeat7extView == null) {
            mMNeat7extView = new MMNeat7extView(context, q0.f343066d);
        }
        View view2 = mMNeat7extView;
        ViewGroup.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", R.id.bkl);
        i0Var.B(context, layoutParams5, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams5, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.o(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", 16);
        i0Var.N(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", p(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", "@color/FG_0", R.color.FG_0));
        i0Var.O(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", u(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", 0, 0.0f, R.dimen.f36708ia));
        i0Var.E(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", q(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", 0, 0.0f, R.dimen.f37058sa));
        i0Var.F(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", q(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", 0, 0.0f, R.dimen.a_));
        i0Var.f(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", r(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", "@drawable/chatfrom_bg", R.drawable.f37983mh));
        i0Var.l(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", TextUtils.TruncateAt.END);
        i0Var.b(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", q(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", 1, 2.0f, 0), 1.0f);
        view2.setLayoutParams(layoutParams5);
        viewGroup3.addView(view2);
        d(context, view2, "com.tencent.mm.ui.widget.MMNeat7extView", false, 5);
        View animImageView = (AnimImageView) h(context, "com.tencent.mm.ui.base.AnimImageView", 6);
        if (animImageView == null) {
            animImageView = new AnimImageView(context, q0.f343066d);
        }
        View view3 = animImageView;
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view3, "com.tencent.mm.ui.base.AnimImageView", R.id.bqu);
        layoutParams6.addRule(6, R.id.bkl);
        i0Var.z(context, layoutParams6, "X2CRelativeLayout.LayoutParams", R.id.bkl);
        i0Var.B(context, layoutParams6, "X2CRelativeLayout.LayoutParams", q(context, view3, "com.tencent.mm.ui.base.AnimImageView", 0, 0.0f, R.dimen.f36518cz));
        i0Var.y(context, layoutParams6, "X2CRelativeLayout.LayoutParams", q(context, view3, "com.tencent.mm.ui.base.AnimImageView", 0, 0.0f, R.dimen.f36518cz));
        i0Var.P(context, view3, "com.tencent.mm.ui.base.AnimImageView", 8);
        i0Var.c(context, layoutParams6, "X2CRelativeLayout.LayoutParams", q(context, view3, "com.tencent.mm.ui.base.AnimImageView", 0, 0.0f, R.dimen.f36462bl), q(context, view3, "com.tencent.mm.ui.base.AnimImageView", 0, 0.0f, R.dimen.f36550dv), 0, 0);
        view3.setLayoutParams(layoutParams6);
        viewGroup3.addView(view3);
        d(context, view3, "com.tencent.mm.ui.base.AnimImageView", false, 6);
        View x2CProgressBar = (X2CProgressBar) h(context, "com.tencent.mm.view.x2c.X2CProgressBar", 7);
        if (x2CProgressBar == null) {
            x2CProgressBar = new X2CProgressBar(context, q0.f343066d);
        }
        View view4 = x2CProgressBar;
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", R.id.neo);
        i0Var.r(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", r(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", "@drawable/progress_small_holo", R.drawable.avm));
        i0Var.G(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", q(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", 1, 16.0f, 0));
        i0Var.E(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", q(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", 1, 16.0f, 0));
        i0Var.F(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", q(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", 1, 16.0f, 0));
        i0Var.C(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", q(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", 1, 16.0f, 0));
        i0Var.M(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", j1.a(context, android.R.attr.textAppearance));
        layoutParams7.addRule(6, R.id.bkl);
        i0Var.z(context, layoutParams7, "X2CRelativeLayout.LayoutParams", R.id.bkl);
        i0Var.B(context, layoutParams7, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams7, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams7, "X2CRelativeLayout.LayoutParams", 48);
        i0Var.P(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", 8);
        i0Var.c(context, layoutParams7, "X2CRelativeLayout.LayoutParams", q(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", 0, 0.0f, R.dimen.f36550dv), q(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", 0, 0.0f, R.dimen.f36490c9), 0, 0);
        view4.setLayoutParams(layoutParams7);
        viewGroup3.addView(view4);
        d(context, view4, "com.tencent.mm.view.x2c.X2CProgressBar", false, 7);
        d(context, viewGroup3, "com.tencent.mm.view.x2c.X2CRelativeLayout", false, 4);
        X2CRelativeLayout x2CRelativeLayout2 = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 8);
        if (x2CRelativeLayout2 == null) {
            x2CRelativeLayout2 = new X2CRelativeLayout(context, q0.f343066d);
        }
        X2CRelativeLayout x2CRelativeLayout3 = x2CRelativeLayout2;
        ViewGroup.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams8, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams8, "X2CLinearLayout.LayoutParams", -2);
        i0Var.c(context, layoutParams8, "X2CLinearLayout.LayoutParams", q(context, x2CRelativeLayout3, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36740j8), 0, 0, 0);
        x2CRelativeLayout3.setLayoutParams(layoutParams8);
        viewGroup2.addView(x2CRelativeLayout3);
        View x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 9);
        if (x2CImageView == null) {
            x2CImageView = new X2CImageView(context, q0.f343066d);
        }
        View view5 = x2CImageView;
        ViewGroup.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view5, "com.tencent.mm.view.x2c.X2CImageView", R.id.f40332bk5);
        i0Var.K(context, view5, "com.tencent.mm.view.x2c.X2CImageView", r(context, view5, "com.tencent.mm.view.x2c.X2CImageView", "@drawable/bad_msg_icon", R.drawable.bws));
        i0Var.w(context, layoutParams9, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.P(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 8);
        i0Var.B(context, layoutParams9, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams9, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.c(context, layoutParams9, "X2CRelativeLayout.LayoutParams", 0, q(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.j_), q(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36740j8), 0);
        view5.setLayoutParams(layoutParams9);
        x2CRelativeLayout3.addView(view5);
        d(context, view5, "com.tencent.mm.view.x2c.X2CImageView", false, 9);
        View x2CTextView2 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 10);
        if (x2CTextView2 == null) {
            x2CTextView2 = new X2CTextView(context, q0.f343066d);
        }
        View view6 = x2CTextView2;
        ViewGroup.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view6, "com.tencent.mm.view.x2c.X2CTextView", R.id.brk);
        i0Var.z(context, layoutParams10, "X2CRelativeLayout.LayoutParams", R.id.f40332bk5);
        i0Var.L(context, view6, "com.tencent.mm.view.x2c.X2CTextView", t(context, view6, "com.tencent.mm.view.x2c.X2CTextView", "@string/chatting_view_full_text", R.string.b6p));
        i0Var.N(context, view6, "com.tencent.mm.view.x2c.X2CTextView", lk.c(context, R.attr.f34896d));
        i0Var.O(context, view6, "com.tencent.mm.view.x2c.X2CTextView", u(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36665h2));
        i0Var.P(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 8);
        i0Var.w(context, layoutParams10, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.B(context, layoutParams10, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams10, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.c(context, layoutParams10, "X2CRelativeLayout.LayoutParams", 0, q(context, view6, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.j_), 0, 0);
        view6.setLayoutParams(layoutParams10);
        x2CRelativeLayout3.addView(view6);
        d(context, view6, "com.tencent.mm.view.x2c.X2CTextView", false, 10);
        d(context, x2CRelativeLayout3, "com.tencent.mm.view.x2c.X2CRelativeLayout", false, 8);
        X2CLinearLayout x2CLinearLayout3 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 11);
        if (x2CLinearLayout3 == null) {
            x2CLinearLayout3 = new X2CLinearLayout(context, q0.f343066d);
        }
        X2CLinearLayout x2CLinearLayout4 = x2CLinearLayout3;
        ViewGroup.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams11, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams11, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        x2CLinearLayout4.setLayoutParams(layoutParams11);
        viewGroup2.addView(x2CLinearLayout4);
        View x2CTextView3 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 12);
        if (x2CTextView3 == null) {
            x2CTextView3 = new X2CTextView(context, q0.f343066d);
        }
        View view7 = x2CTextView3;
        ViewGroup.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view7, "com.tencent.mm.view.x2c.X2CTextView", R.id.bjp);
        i0Var.B(context, layoutParams12, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams12, "X2CLinearLayout.LayoutParams", -2);
        i0Var.N(context, view7, "com.tencent.mm.view.x2c.X2CTextView", p(context, view7, "com.tencent.mm.view.x2c.X2CTextView", "@color/white_text_color", R.color.f36366ab0));
        i0Var.g(context, view7, "com.tencent.mm.view.x2c.X2CTextView", true);
        i0Var.O(context, view7, "com.tencent.mm.view.x2c.X2CTextView", u(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36600f9));
        i0Var.f(context, view7, "com.tencent.mm.view.x2c.X2CTextView", r(context, view7, "com.tencent.mm.view.x2c.X2CTextView", "@drawable/chat_source_bg", R.drawable.f37969mb));
        i0Var.j(context, view7, "com.tencent.mm.view.x2c.X2CTextView", q(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 1, 3.0f, 0));
        i0Var.L(context, view7, "com.tencent.mm.view.x2c.X2CTextView", t(context, view7, "com.tencent.mm.view.x2c.X2CTextView", "{source}", 0));
        i0Var.d(context, view7, "com.tencent.mm.view.x2c.X2CTextView", q(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36464bn), q(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 1, 1.0f, 0), q(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36464bn), q(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 1, 2.0f, 0));
        i0Var.c(context, layoutParams12, "X2CLinearLayout.LayoutParams", q(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36735j3), q(context, view7, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36735j3), 0, 0);
        view7.setLayoutParams(layoutParams12);
        x2CLinearLayout4.addView(view7);
        d(context, view7, "com.tencent.mm.view.x2c.X2CTextView", false, 12);
        View x2CView = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 13);
        if (x2CView == null) {
            x2CView = new X2CView(context, q0.f343066d);
        }
        View view8 = x2CView;
        ViewGroup.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams13, "X2CLinearLayout.LayoutParams", q(context, view8, "com.tencent.mm.view.x2c.X2CView", 1, 0.0f, 0));
        i0Var.y(context, layoutParams13, "X2CLinearLayout.LayoutParams", q(context, view8, "com.tencent.mm.view.x2c.X2CView", 1, 0.0f, 0));
        i0Var.A(context, layoutParams13, "X2CLinearLayout.LayoutParams", 1.0f);
        view8.setLayoutParams(layoutParams13);
        x2CLinearLayout4.addView(view8);
        d(context, view8, "com.tencent.mm.view.x2c.X2CView", false, 13);
        d(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 11);
        X2CLinearLayout x2CLinearLayout5 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 14);
        if (x2CLinearLayout5 == null) {
            x2CLinearLayout5 = new X2CLinearLayout(context, q0.f343066d);
        }
        X2CLinearLayout x2CLinearLayout6 = x2CLinearLayout5;
        ViewGroup.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.bjv);
        i0Var.B(context, layoutParams14, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams14, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36518cz));
        i0Var.f(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/chatting_appmsg_todo_normal_bg", R.drawable.f37996mr));
        i0Var.H(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.P(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", 8);
        i0Var.c(context, layoutParams14, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36735j3), q(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36462bl), 0, 0);
        x2CLinearLayout6.setLayoutParams(layoutParams14);
        viewGroup2.addView(x2CLinearLayout6);
        View x2CTextView4 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 15);
        if (x2CTextView4 == null) {
            x2CTextView4 = new X2CTextView(context, q0.f343066d);
        }
        View view9 = x2CTextView4;
        ViewGroup.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view9, "com.tencent.mm.view.x2c.X2CTextView", R.id.bjw);
        i0Var.B(context, layoutParams15, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams15, "X2CLinearLayout.LayoutParams", -2);
        i0Var.N(context, view9, "com.tencent.mm.view.x2c.X2CTextView", p(context, view9, "com.tencent.mm.view.x2c.X2CTextView", "@color/BW_100_Alpha_0_8", R.color.BW_100_Alpha_0_8));
        i0Var.O(context, view9, "com.tencent.mm.view.x2c.X2CTextView", u(context, view9, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36742ja));
        i0Var.q(context, view9, "com.tencent.mm.view.x2c.X2CTextView", false);
        i0Var.x(context, layoutParams15, "X2CLinearLayout.LayoutParams", 17);
        i0Var.J(context, view9, "com.tencent.mm.view.x2c.X2CTextView", true);
        i0Var.L(context, view9, "com.tencent.mm.view.x2c.X2CTextView", t(context, view9, "com.tencent.mm.view.x2c.X2CTextView", "@string/group_todo_message", R.string.ft9));
        i0Var.c(context, layoutParams15, "X2CLinearLayout.LayoutParams", q(context, view9, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36550dv), 0, q(context, view9, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36550dv), 0);
        view9.setLayoutParams(layoutParams15);
        x2CLinearLayout6.addView(view9);
        d(context, view9, "com.tencent.mm.view.x2c.X2CTextView", false, 15);
        d(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 14);
        View viewStub = (ViewStub) h(context, "ViewStub", 16);
        if (viewStub == null) {
            viewStub = new ViewStub(context, q0.f343066d);
        }
        View view10 = viewStub;
        ViewGroup.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view10, "ViewStub", R.id.ojd);
        i0Var.B(context, layoutParams16, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams16, "X2CLinearLayout.LayoutParams", -2);
        i0Var.u(context, view10, "ViewStub", R.layout.f44685xi);
        i0Var.c(context, layoutParams16, "X2CLinearLayout.LayoutParams", q(context, view10, "ViewStub", 1, 5.0f, 0), q(context, view10, "ViewStub", 0, 0.0f, R.dimen.ais), 0, 0);
        view10.setLayoutParams(layoutParams16);
        viewGroup2.addView(view10);
        d(context, view10, "ViewStub", false, 16);
        View viewStub2 = (ViewStub) h(context, "ViewStub", 17);
        if (viewStub2 == null) {
            viewStub2 = new ViewStub(context, q0.f343066d);
        }
        View view11 = viewStub2;
        ViewGroup.LayoutParams layoutParams17 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view11, "ViewStub", R.id.sjh);
        i0Var.B(context, layoutParams17, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams17, "X2CLinearLayout.LayoutParams", -2);
        i0Var.u(context, view11, "ViewStub", R.layout.dzb);
        i0Var.c(context, layoutParams17, "X2CLinearLayout.LayoutParams", q(context, view11, "ViewStub", 1, 5.0f, 0), q(context, view11, "ViewStub", 1, 5.5f, 0), 0, 0);
        view11.setLayoutParams(layoutParams17);
        viewGroup2.addView(view11);
        d(context, view11, "ViewStub", false, 17);
        d(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 2);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", true, 0);
        n();
        return viewGroup;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // r75.g
    public android.view.View f(android.content.Context r25, android.util.AttributeSet r26, java.lang.String r27, int r28) {
        /*
            Method dump skipped, instructions count: 1288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: el.g.f(android.content.Context, android.util.AttributeSet, java.lang.String, int):android.view.View");
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.dbj;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Chatting_Item_From_X2c_X2C";
    }
}
