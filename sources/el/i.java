package el;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.AnimImageView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.view.x2c.X2CImageView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CProgressBar;
import com.tencent.mm.view.x2c.X2CTextView;
import com.tencent.mm.view.x2c.X2CView;
import r75.i0;
import r75.j0;
import r75.j1;
import r75.q0;

/* loaded from: classes15.dex */
public class i extends r75.g {
    @Override // r75.e0
    public String a() {
        return "chatting_item_to_x2c";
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
        View x2CView = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 1);
        if (x2CView == null) {
            x2CView = new X2CView(context, q0.f343066d);
        }
        View view = x2CView;
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, view, "com.tencent.mm.view.x2c.X2CView", 1, 0.0f, 0));
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", -2);
        i0Var.A(context, layoutParams, "X2CLinearLayout.LayoutParams", 1.0f);
        view.setLayoutParams(layoutParams);
        viewGroup.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CView", false, 1);
        View animImageView = (AnimImageView) h(context, "com.tencent.mm.ui.base.AnimImageView", 2);
        if (animImageView == null) {
            animImageView = new AnimImageView(context, q0.f343066d);
        }
        View view2 = animImageView;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.ui.base.AnimImageView", R.id.bqu);
        i0Var.B(context, layoutParams2, "X2CLinearLayout.LayoutParams", q(context, view2, "com.tencent.mm.ui.base.AnimImageView", 0, 0.0f, R.dimen.f36518cz));
        i0Var.y(context, layoutParams2, "X2CLinearLayout.LayoutParams", q(context, view2, "com.tencent.mm.ui.base.AnimImageView", 0, 0.0f, R.dimen.f36518cz));
        i0Var.P(context, view2, "com.tencent.mm.ui.base.AnimImageView", 8);
        i0Var.c(context, layoutParams2, "X2CLinearLayout.LayoutParams", 0, q(context, view2, "com.tencent.mm.ui.base.AnimImageView", 0, 0.0f, R.dimen.f36550dv), q(context, view2, "com.tencent.mm.ui.base.AnimImageView", 0, 0.0f, R.dimen.f36462bl), 0);
        view2.setLayoutParams(layoutParams2);
        viewGroup.addView(view2);
        d(context, view2, "com.tencent.mm.ui.base.AnimImageView", false, 2);
        View x2CProgressBar = (X2CProgressBar) h(context, "com.tencent.mm.view.x2c.X2CProgressBar", 3);
        if (x2CProgressBar == null) {
            x2CProgressBar = new X2CProgressBar(context, q0.f343066d);
        }
        View view3 = x2CProgressBar;
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", R.id.neo);
        i0Var.r(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", r(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", "@drawable/progress_small_holo", R.drawable.avm));
        i0Var.G(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", q(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", 1, 16.0f, 0));
        i0Var.E(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", q(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", 1, 16.0f, 0));
        i0Var.F(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", q(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", 1, 16.0f, 0));
        i0Var.C(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", q(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", 1, 16.0f, 0));
        i0Var.M(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", j1.a(context, android.R.attr.textAppearance));
        i0Var.B(context, layoutParams3, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams3, "X2CLinearLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams3, "X2CLinearLayout.LayoutParams", 48);
        i0Var.P(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", 8);
        i0Var.c(context, layoutParams3, "X2CLinearLayout.LayoutParams", 0, q(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", 0, 0.0f, R.dimen.f36490c9), q(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", 0, 0.0f, R.dimen.f36550dv), 0);
        view3.setLayoutParams(layoutParams3);
        viewGroup.addView(view3);
        d(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", false, 3);
        ViewGroup x2CLinearLayout2 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 4);
        if (x2CLinearLayout2 == null) {
            x2CLinearLayout2 = new X2CLinearLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup2 = x2CLinearLayout2;
        ViewGroup.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.c(context, layoutParams4, "X2CLinearLayout.LayoutParams", q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), 0, q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0));
        viewGroup2.setLayoutParams(layoutParams4);
        viewGroup.addView(viewGroup2);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 5);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view4 = x2CTextView;
        ViewGroup.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view4, "com.tencent.mm.view.x2c.X2CTextView", R.id.brc);
        i0Var.B(context, layoutParams5, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams5, "X2CLinearLayout.LayoutParams", -2);
        i0Var.o(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 19);
        i0Var.N(context, view4, "com.tencent.mm.view.x2c.X2CTextView", p(context, view4, "com.tencent.mm.view.x2c.X2CTextView", "@color/hint_text_color", R.color.f36062tk));
        i0Var.O(context, view4, "com.tencent.mm.view.x2c.X2CTextView", u(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36742ja));
        i0Var.E(context, view4, "com.tencent.mm.view.x2c.X2CTextView", q(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 1, 240.0f, 0));
        i0Var.J(context, view4, "com.tencent.mm.view.x2c.X2CTextView", true);
        i0Var.x(context, layoutParams5, "X2CLinearLayout.LayoutParams", 5);
        i0Var.P(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 8);
        i0Var.d(context, view4, "com.tencent.mm.view.x2c.X2CTextView", q(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 1, 7.0f, 0), 0, q(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 1, 7.0f, 0), 0);
        i0Var.b(context, view4, "com.tencent.mm.view.x2c.X2CTextView", q(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 1, 0.0f, 0), 1.0f);
        i0Var.c(context, layoutParams5, "X2CLinearLayout.LayoutParams", 0, 0, 0, q(context, view4, "com.tencent.mm.view.x2c.X2CTextView", 1, 1.5f, 0));
        view4.setLayoutParams(layoutParams5);
        viewGroup2.addView(view4);
        d(context, view4, "com.tencent.mm.view.x2c.X2CTextView", false, 5);
        ViewGroup x2CLinearLayout3 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 6);
        if (x2CLinearLayout3 == null) {
            x2CLinearLayout3 = new X2CLinearLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup3 = x2CLinearLayout3;
        ViewGroup.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams6, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams6, "X2CLinearLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams6, "X2CLinearLayout.LayoutParams", 5);
        i0Var.H(context, viewGroup3, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        viewGroup3.setLayoutParams(layoutParams6);
        viewGroup2.addView(viewGroup3);
        View x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 7);
        if (x2CImageView == null) {
            x2CImageView = new X2CImageView(context, q0.f343066d);
        }
        View view5 = x2CImageView;
        ViewGroup.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view5, "com.tencent.mm.view.x2c.X2CImageView", R.id.bqx);
        i0Var.B(context, layoutParams7, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams7, "X2CLinearLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams7, "X2CLinearLayout.LayoutParams", 16);
        i0Var.c(context, layoutParams7, "X2CLinearLayout.LayoutParams", 0, 0, q(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36735j3), 0);
        view5.setLayoutParams(layoutParams7);
        viewGroup3.addView(view5);
        d(context, view5, "com.tencent.mm.view.x2c.X2CImageView", false, 7);
        View x2CProgressBar2 = (X2CProgressBar) h(context, "com.tencent.mm.view.x2c.X2CProgressBar", 8);
        if (x2CProgressBar2 == null) {
            x2CProgressBar2 = new X2CProgressBar(context, q0.f343066d);
        }
        View view6 = x2CProgressBar2;
        ViewGroup.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", R.id.ott);
        i0Var.r(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", r(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", "@drawable/progress_small_holo", R.drawable.avm));
        i0Var.G(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", q(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", 1, 16.0f, 0));
        i0Var.E(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", q(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", 1, 16.0f, 0));
        i0Var.F(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", q(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", 1, 16.0f, 0));
        i0Var.C(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", q(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", 1, 16.0f, 0));
        i0Var.M(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", j1.a(context, android.R.attr.textAppearance));
        i0Var.B(context, layoutParams8, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams8, "X2CLinearLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams8, "X2CLinearLayout.LayoutParams", 16);
        i0Var.c(context, layoutParams8, "X2CLinearLayout.LayoutParams", 0, 0, q(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", 0, 0.0f, R.dimen.f36490c9), 0);
        view6.setLayoutParams(layoutParams8);
        viewGroup3.addView(view6);
        d(context, view6, "com.tencent.mm.view.x2c.X2CProgressBar", false, 8);
        View x2CImageView2 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 9);
        if (x2CImageView2 == null) {
            x2CImageView2 = new X2CImageView(context, q0.f343066d);
        }
        View view7 = x2CImageView2;
        ViewGroup.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view7, "com.tencent.mm.view.x2c.X2CImageView", R.id.bqz);
        i0Var.B(context, layoutParams9, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams9, "X2CLinearLayout.LayoutParams", -2);
        i0Var.K(context, view7, "com.tencent.mm.view.x2c.X2CImageView", r(context, view7, "com.tencent.mm.view.x2c.X2CImageView", "@raw/chatting_status_tick", R.raw.chatting_status_tick));
        i0Var.x(context, layoutParams9, "X2CLinearLayout.LayoutParams", 16);
        i0Var.P(context, view7, "com.tencent.mm.view.x2c.X2CImageView", 8);
        i0Var.d(context, view7, "com.tencent.mm.view.x2c.X2CImageView", 0, 0, q(context, view7, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36735j3), 0);
        view7.setLayoutParams(layoutParams9);
        viewGroup3.addView(view7);
        d(context, view7, "com.tencent.mm.view.x2c.X2CImageView", false, 9);
        X2CLinearLayout x2CLinearLayout4 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 10);
        if (x2CLinearLayout4 == null) {
            x2CLinearLayout4 = new X2CLinearLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup4 = x2CLinearLayout4;
        ViewGroup.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams10, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams10, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup4, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        viewGroup4.setLayoutParams(layoutParams10);
        viewGroup3.addView(viewGroup4);
        View mMNeat7extView = (MMNeat7extView) h(context, "com.tencent.mm.ui.widget.MMNeat7extView", 11);
        if (mMNeat7extView == null) {
            mMNeat7extView = new MMNeat7extView(context, q0.f343066d);
        }
        View view8 = mMNeat7extView;
        ViewGroup.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", R.id.bkl);
        i0Var.B(context, layoutParams11, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams11, "X2CLinearLayout.LayoutParams", -2);
        i0Var.o(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", 16);
        i0Var.N(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", p(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", "@color/chatting_to_text_color", R.color.i_));
        i0Var.O(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", u(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", 0, 0.0f, R.dimen.f36708ia));
        i0Var.E(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", q(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", 0, 0.0f, R.dimen.f37058sa));
        i0Var.F(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", q(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", 0, 0.0f, R.dimen.a_));
        i0Var.f(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", r(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", "@drawable/chatto_bg", R.drawable.o_));
        i0Var.b(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", q(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", 1, 2.0f, 0), 1.0f);
        view8.setLayoutParams(layoutParams11);
        viewGroup4.addView(view8);
        d(context, view8, "com.tencent.mm.ui.widget.MMNeat7extView", false, 11);
        View x2CTextView2 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 12);
        if (x2CTextView2 == null) {
            x2CTextView2 = new X2CTextView(context, q0.f343066d);
        }
        View view9 = x2CTextView2;
        ViewGroup.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view9, "com.tencent.mm.view.x2c.X2CTextView", R.id.bjp);
        i0Var.B(context, layoutParams12, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams12, "X2CLinearLayout.LayoutParams", -2);
        i0Var.N(context, view9, "com.tencent.mm.view.x2c.X2CTextView", p(context, view9, "com.tencent.mm.view.x2c.X2CTextView", "@color/white_text_color", R.color.f36366ab0));
        i0Var.g(context, view9, "com.tencent.mm.view.x2c.X2CTextView", true);
        i0Var.O(context, view9, "com.tencent.mm.view.x2c.X2CTextView", u(context, view9, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36600f9));
        i0Var.f(context, view9, "com.tencent.mm.view.x2c.X2CTextView", r(context, view9, "com.tencent.mm.view.x2c.X2CTextView", "@drawable/chat_source_bg", R.drawable.f37969mb));
        i0Var.j(context, view9, "com.tencent.mm.view.x2c.X2CTextView", q(context, view9, "com.tencent.mm.view.x2c.X2CTextView", 1, 3.0f, 0));
        i0Var.d(context, view9, "com.tencent.mm.view.x2c.X2CTextView", q(context, view9, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36464bn), q(context, view9, "com.tencent.mm.view.x2c.X2CTextView", 1, 1.0f, 0), q(context, view9, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36464bn), q(context, view9, "com.tencent.mm.view.x2c.X2CTextView", 1, 2.0f, 0));
        i0Var.c(context, layoutParams12, "X2CLinearLayout.LayoutParams", q(context, view9, "com.tencent.mm.view.x2c.X2CTextView", 1, 0.0f, 0), q(context, view9, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36735j3), 0, 0);
        view9.setLayoutParams(layoutParams12);
        viewGroup4.addView(view9);
        d(context, view9, "com.tencent.mm.view.x2c.X2CTextView", false, 12);
        X2CLinearLayout x2CLinearLayout5 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 13);
        if (x2CLinearLayout5 == null) {
            x2CLinearLayout5 = new X2CLinearLayout(context, q0.f343066d);
        }
        X2CLinearLayout x2CLinearLayout6 = x2CLinearLayout5;
        ViewGroup.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.bjv);
        i0Var.B(context, layoutParams13, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams13, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36518cz));
        i0Var.f(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/chatting_appmsg_todo_normal_bg", R.drawable.f37996mr));
        i0Var.H(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.P(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", 8);
        i0Var.c(context, layoutParams13, "X2CLinearLayout.LayoutParams", 0, q(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36462bl), 0, 0);
        x2CLinearLayout6.setLayoutParams(layoutParams13);
        viewGroup4.addView(x2CLinearLayout6);
        View x2CTextView3 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 14);
        if (x2CTextView3 == null) {
            x2CTextView3 = new X2CTextView(context, q0.f343066d);
        }
        View view10 = x2CTextView3;
        ViewGroup.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view10, "com.tencent.mm.view.x2c.X2CTextView", R.id.bjw);
        i0Var.B(context, layoutParams14, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams14, "X2CLinearLayout.LayoutParams", -2);
        i0Var.N(context, view10, "com.tencent.mm.view.x2c.X2CTextView", p(context, view10, "com.tencent.mm.view.x2c.X2CTextView", "@color/BW_100_Alpha_0_8", R.color.BW_100_Alpha_0_8));
        i0Var.O(context, view10, "com.tencent.mm.view.x2c.X2CTextView", u(context, view10, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36742ja));
        i0Var.q(context, view10, "com.tencent.mm.view.x2c.X2CTextView", false);
        i0Var.x(context, layoutParams14, "X2CLinearLayout.LayoutParams", 17);
        i0Var.J(context, view10, "com.tencent.mm.view.x2c.X2CTextView", true);
        i0Var.L(context, view10, "com.tencent.mm.view.x2c.X2CTextView", t(context, view10, "com.tencent.mm.view.x2c.X2CTextView", "@string/group_todo_message", R.string.ft9));
        i0Var.c(context, layoutParams14, "X2CLinearLayout.LayoutParams", q(context, view10, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36550dv), 0, q(context, view10, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36550dv), 0);
        view10.setLayoutParams(layoutParams14);
        x2CLinearLayout6.addView(view10);
        d(context, view10, "com.tencent.mm.view.x2c.X2CTextView", false, 14);
        d(context, x2CLinearLayout6, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 13);
        d(context, viewGroup4, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 10);
        d(context, viewGroup3, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 6);
        View viewStub = (ViewStub) h(context, "ViewStub", 15);
        if (viewStub == null) {
            viewStub = new ViewStub(context, q0.f343066d);
        }
        View view11 = viewStub;
        ViewGroup.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view11, "ViewStub", R.id.ojd);
        i0Var.B(context, layoutParams15, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams15, "X2CLinearLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams15, "X2CLinearLayout.LayoutParams", 5);
        i0Var.u(context, view11, "ViewStub", R.layout.f44685xi);
        i0Var.c(context, layoutParams15, "X2CLinearLayout.LayoutParams", 0, q(context, view11, "ViewStub", 0, 0.0f, R.dimen.ais), q(context, view11, "ViewStub", 1, 5.0f, 0), 0);
        view11.setLayoutParams(layoutParams15);
        viewGroup2.addView(view11);
        d(context, view11, "ViewStub", false, 15);
        d(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 4);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dbe, viewGroup, true);
        ViewGroup.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.a(viewInflate.getLayoutParams(), layoutParams16);
        viewInflate.setLayoutParams(layoutParams16);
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
    public android.view.View f(android.content.Context r30, android.util.AttributeSet r31, java.lang.String r32, int r33) {
        /*
            Method dump skipped, instructions count: 1407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: el.i.f(android.content.Context, android.util.AttributeSet, java.lang.String, int):android.view.View");
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.dbo;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Chatting_Item_To_X2c_X2C";
    }
}
