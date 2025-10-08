package el;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.view.x2c.X2CImageView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CProgressBar;
import com.tencent.mm.view.x2c.X2CRelativeLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import r75.i0;
import r75.j0;

/* loaded from: classes15.dex */
public class h extends r75.g {
    @Override // r75.e0
    public String a() {
        return "chatting_item_to_appmsg_x2c";
    }

    @Override // r75.g
    public View c(Context context) {
        o();
        ViewGroup x2CLinearLayout = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        if (x2CLinearLayout == null) {
            x2CLinearLayout = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup = x2CLinearLayout;
        ViewGroup.LayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(context, i());
        i0 i0Var = j0.f343046a;
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        i0Var.h(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", false);
        i0Var.i(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", false);
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.x(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", 5);
        i0Var.o(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 5);
        i0Var.d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", q(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), 0, q(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), 0);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        ViewGroup x2CLinearLayout2 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        if (x2CLinearLayout2 == null) {
            x2CLinearLayout2 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup2 = x2CLinearLayout2;
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.bjy);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.c(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), 0, q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0));
        viewGroup2.setLayoutParams(layoutParams);
        viewGroup.addView(viewGroup2);
        X2CLinearLayout x2CLinearLayout3 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 2);
        if (x2CLinearLayout3 == null) {
            x2CLinearLayout3 = new X2CLinearLayout(context, i());
        }
        X2CLinearLayout x2CLinearLayout4 = x2CLinearLayout3;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams2, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 30.0f, 0));
        i0Var.y(context, layoutParams2, "X2CLinearLayout.LayoutParams", -1);
        i0Var.o(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
        i0Var.H(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.c(context, layoutParams2, "X2CLinearLayout.LayoutParams", 0, 0, 0, q(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.i_));
        x2CLinearLayout4.setLayoutParams(layoutParams2);
        viewGroup2.addView(x2CLinearLayout4);
        View x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 3);
        if (x2CImageView == null) {
            x2CImageView = new X2CImageView(context, i());
        }
        View view = x2CImageView;
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view, "com.tencent.mm.view.x2c.X2CImageView", R.id.bqz);
        i0Var.B(context, layoutParams3, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams3, "X2CLinearLayout.LayoutParams", -1);
        i0Var.x(context, layoutParams3, "X2CLinearLayout.LayoutParams", 21);
        i0Var.o(context, view, "com.tencent.mm.view.x2c.X2CImageView", 16);
        i0Var.K(context, view, "com.tencent.mm.view.x2c.X2CImageView", r(context, view, "com.tencent.mm.view.x2c.X2CImageView", "@raw/chatting_status_tick", R.raw.chatting_status_tick));
        i0Var.P(context, view, "com.tencent.mm.view.x2c.X2CImageView", 8);
        i0Var.d(context, view, "com.tencent.mm.view.x2c.X2CImageView", 0, 0, q(context, view, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36735j3), 0);
        view.setLayoutParams(layoutParams3);
        x2CLinearLayout4.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CImageView", false, 3);
        View x2CImageView2 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 4);
        if (x2CImageView2 == null) {
            x2CImageView2 = new X2CImageView(context, i());
        }
        View view2 = x2CImageView2;
        ViewGroup.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view2, "com.tencent.mm.view.x2c.X2CImageView", R.id.bqx);
        i0Var.B(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.w(context, layoutParams4, "X2CLinearLayout.LayoutParams", -1);
        i0Var.c(context, layoutParams4, "X2CLinearLayout.LayoutParams", 0, 0, q(context, view2, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36735j3), 0);
        view2.setLayoutParams(layoutParams4);
        x2CLinearLayout4.addView(view2);
        d(context, view2, "com.tencent.mm.view.x2c.X2CImageView", false, 4);
        View x2CProgressBar = (X2CProgressBar) h(context, "com.tencent.mm.view.x2c.X2CProgressBar", 5);
        if (x2CProgressBar == null) {
            x2CProgressBar = new X2CProgressBar(context, i());
        }
        View view3 = x2CProgressBar;
        ViewGroup.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", R.id.ott);
        i0Var.B(context, layoutParams5, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams5, "X2CLinearLayout.LayoutParams", -2);
        i0Var.x(context, layoutParams5, "X2CLinearLayout.LayoutParams", 21);
        i0Var.P(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", 8);
        i0Var.c(context, layoutParams5, "X2CLinearLayout.LayoutParams", 0, 0, q(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", 0, 0.0f, R.dimen.f36490c9), 0);
        view3.setLayoutParams(layoutParams5);
        x2CLinearLayout4.addView(view3);
        d(context, view3, "com.tencent.mm.view.x2c.X2CProgressBar", false, 5);
        d(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 2);
        ViewGroup x2CLinearLayout5 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 6);
        if (x2CLinearLayout5 == null) {
            x2CLinearLayout5 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup3 = x2CLinearLayout5;
        ViewGroup.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams6, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams6, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup3, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.p(context, viewGroup3, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.a1l);
        viewGroup3.setLayoutParams(layoutParams6);
        viewGroup2.addView(viewGroup3);
        X2CLinearLayout x2CLinearLayout6 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 7);
        if (x2CLinearLayout6 == null) {
            x2CLinearLayout6 = new X2CLinearLayout(context, i());
        }
        X2CLinearLayout x2CLinearLayout7 = x2CLinearLayout6;
        ViewGroup.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams7, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams7, "X2CLinearLayout.LayoutParams", -1);
        i0Var.o(context, x2CLinearLayout7, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
        i0Var.H(context, x2CLinearLayout7, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        x2CLinearLayout7.setLayoutParams(layoutParams7);
        viewGroup3.addView(x2CLinearLayout7);
        View x2CImageView3 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 8);
        if (x2CImageView3 == null) {
            x2CImageView3 = new X2CImageView(context, i());
        }
        View view4 = x2CImageView3;
        ViewGroup.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view4, "com.tencent.mm.view.x2c.X2CImageView", R.id.f40374br0);
        i0Var.B(context, layoutParams8, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams8, "X2CLinearLayout.LayoutParams", -2);
        i0Var.K(context, view4, "com.tencent.mm.view.x2c.X2CImageView", r(context, view4, "com.tencent.mm.view.x2c.X2CImageView", "@drawable/attach_send_state_stop", R.drawable.f37672ee));
        i0Var.P(context, view4, "com.tencent.mm.view.x2c.X2CImageView", 8);
        i0Var.c(context, layoutParams8, "X2CLinearLayout.LayoutParams", 0, q(context, view4, "com.tencent.mm.view.x2c.X2CImageView", 1, 6.0f, 0), q(context, view4, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36735j3), 0);
        view4.setLayoutParams(layoutParams8);
        x2CLinearLayout7.addView(view4);
        d(context, view4, "com.tencent.mm.view.x2c.X2CImageView", false, 8);
        View x2CImageView4 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 9);
        if (x2CImageView4 == null) {
            x2CImageView4 = new X2CImageView(context, i());
        }
        View view5 = x2CImageView4;
        ViewGroup.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view5, "com.tencent.mm.view.x2c.X2CImageView", R.id.bkq);
        i0Var.B(context, layoutParams9, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams9, "X2CLinearLayout.LayoutParams", -2);
        i0Var.K(context, view5, "com.tencent.mm.view.x2c.X2CImageView", r(context, view5, "com.tencent.mm.view.x2c.X2CImageView", "@drawable/state_failed", R.drawable.b3i));
        i0Var.P(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 8);
        i0Var.c(context, layoutParams9, "X2CLinearLayout.LayoutParams", 0, q(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 1, 6.0f, 0), q(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36735j3), 0);
        view5.setLayoutParams(layoutParams9);
        x2CLinearLayout7.addView(view5);
        d(context, view5, "com.tencent.mm.view.x2c.X2CImageView", false, 9);
        d(context, x2CLinearLayout7, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 7);
        ViewGroup x2CLinearLayout8 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 10);
        if (x2CLinearLayout8 == null) {
            x2CLinearLayout8 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup4 = x2CLinearLayout8;
        ViewGroup.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams10, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams10, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup4, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        viewGroup4.setLayoutParams(layoutParams10);
        viewGroup3.addView(viewGroup4);
        ViewGroup x2CLinearLayout9 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 11);
        if (x2CLinearLayout9 == null) {
            x2CLinearLayout9 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup5 = x2CLinearLayout9;
        ViewGroup.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, viewGroup5, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.bkg);
        i0Var.B(context, layoutParams11, "X2CLinearLayout.LayoutParams", q(context, viewGroup5, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f37058sa));
        i0Var.y(context, layoutParams11, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup5, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.f(context, viewGroup5, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, viewGroup5, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/chatto_bg_app", R.drawable.f38048ob));
        i0Var.n(context, viewGroup5, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, viewGroup5, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/chat_to_mask_bg", R.drawable.f37973me));
        viewGroup5.setLayoutParams(layoutParams11);
        viewGroup4.addView(viewGroup5);
        View viewStub = (ViewStub) h(context, "ViewStub", 12);
        if (viewStub == null) {
            viewStub = new ViewStub(context, i());
        }
        View view6 = viewStub;
        ViewGroup.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams12, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams12, "X2CLinearLayout.LayoutParams", -2);
        i0Var.E(context, view6, "ViewStub", q(context, view6, "ViewStub", 1, 240.0f, 0));
        i0Var.p(context, view6, "ViewStub", R.id.pui);
        i0Var.s(context, view6, "ViewStub", R.id.bif);
        i0Var.u(context, view6, "ViewStub", R.layout.dbl);
        i0Var.H(context, view6, "ViewStub", 1);
        view6.setLayoutParams(layoutParams12);
        viewGroup5.addView(view6);
        d(context, view6, "ViewStub", false, 12);
        View viewStub2 = (ViewStub) h(context, "ViewStub", 13);
        if (viewStub2 == null) {
            viewStub2 = new ViewStub(context, i());
        }
        View view7 = viewStub2;
        ViewGroup.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams13, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams13, "X2CLinearLayout.LayoutParams", -2);
        i0Var.E(context, view7, "ViewStub", q(context, view7, "ViewStub", 1, 240.0f, 0));
        i0Var.s(context, view7, "ViewStub", R.id.bie);
        i0Var.H(context, view7, "ViewStub", 1);
        i0Var.p(context, view7, "ViewStub", R.id.puo);
        i0Var.u(context, view7, "ViewStub", R.layout.dbk);
        view7.setLayoutParams(layoutParams13);
        viewGroup5.addView(view7);
        d(context, view7, "ViewStub", false, 13);
        ViewGroup x2CLinearLayout10 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 14);
        if (x2CLinearLayout10 == null) {
            x2CLinearLayout10 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup6 = x2CLinearLayout10;
        ViewGroup.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, viewGroup6, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.biy);
        i0Var.B(context, layoutParams14, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams14, "X2CLinearLayout.LayoutParams", -2);
        i0Var.k(context, viewGroup6, "com.tencent.mm.view.x2c.X2CLinearLayout", true);
        i0Var.H(context, viewGroup6, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.d(context, viewGroup6, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, q(context, viewGroup6, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36695hx), 0, 0);
        viewGroup6.setLayoutParams(layoutParams14);
        viewGroup5.addView(viewGroup6);
        View mMTextView = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 15);
        if (mMTextView == null) {
            mMTextView = new MMTextView(context, i());
        }
        View view8 = mMTextView;
        ViewGroup.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view8, "com.tencent.mm.ui.widget.MMTextView", R.id.bjx);
        i0Var.J(context, view8, "com.tencent.mm.ui.widget.MMTextView", false);
        i0Var.l(context, view8, "com.tencent.mm.ui.widget.MMTextView", TextUtils.TruncateAt.END);
        i0Var.o(context, view8, "com.tencent.mm.ui.widget.MMTextView", 16);
        i0Var.B(context, layoutParams15, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams15, "X2CLinearLayout.LayoutParams", -2);
        i0Var.N(context, view8, "com.tencent.mm.ui.widget.MMTextView", p(context, view8, "com.tencent.mm.ui.widget.MMTextView", "@color/normal_text_color", R.color.a0c));
        i0Var.O(context, view8, "com.tencent.mm.ui.widget.MMTextView", u(context, view8, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36392r));
        i0Var.q(context, view8, "com.tencent.mm.ui.widget.MMTextView", false);
        i0Var.c(context, layoutParams15, "X2CLinearLayout.LayoutParams", q(context, view8, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.i_), 0, q(context, view8, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f37020rc), q(context, view8, "com.tencent.mm.ui.widget.MMTextView", 1, 4.0f, 0));
        view8.setLayoutParams(layoutParams15);
        viewGroup6.addView(view8);
        d(context, view8, "com.tencent.mm.ui.widget.MMTextView", false, 15);
        View x2CImageView5 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 16);
        if (x2CImageView5 == null) {
            x2CImageView5 = new X2CImageView(context, i());
        }
        View view9 = x2CImageView5;
        ViewGroup.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view9, "com.tencent.mm.view.x2c.X2CImageView", R.id.bkt);
        i0Var.B(context, layoutParams16, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams16, "X2CLinearLayout.LayoutParams", q(context, view9, "com.tencent.mm.view.x2c.X2CImageView", 0, 2.0f, 0));
        i0Var.x(context, layoutParams16, "X2CLinearLayout.LayoutParams", 16);
        i0Var.f(context, view9, "com.tencent.mm.view.x2c.X2CImageView", r(context, view9, "com.tencent.mm.view.x2c.X2CImageView", "@drawable/chatting_item_dividing_line", R.drawable.f38010n6));
        i0Var.t(context, view9, "com.tencent.mm.view.x2c.X2CImageView", 1);
        i0Var.P(context, view9, "com.tencent.mm.view.x2c.X2CImageView", 8);
        i0Var.c(context, layoutParams16, "X2CLinearLayout.LayoutParams", q(context, view9, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.i_), 0, q(context, view9, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f37020rc), q(context, view9, "com.tencent.mm.view.x2c.X2CImageView", 1, 5.0f, 0));
        view9.setLayoutParams(layoutParams16);
        viewGroup6.addView(view9);
        d(context, view9, "com.tencent.mm.view.x2c.X2CImageView", false, 16);
        X2CLinearLayout x2CLinearLayout11 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 17);
        if (x2CLinearLayout11 == null) {
            x2CLinearLayout11 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup7 = x2CLinearLayout11;
        ViewGroup.LayoutParams layoutParams17 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams17, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams17, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup7, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.c(context, layoutParams17, "X2CLinearLayout.LayoutParams", q(context, viewGroup7, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.i_), 0, q(context, viewGroup7, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f37020rc), 0);
        viewGroup7.setLayoutParams(layoutParams17);
        viewGroup6.addView(viewGroup7);
        X2CLinearLayout x2CLinearLayout12 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 18);
        if (x2CLinearLayout12 == null) {
            x2CLinearLayout12 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup8 = x2CLinearLayout12;
        ViewGroup.LayoutParams layoutParams18 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams18, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams18, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup8, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        viewGroup8.setLayoutParams(layoutParams18);
        viewGroup7.addView(viewGroup8);
        X2CLinearLayout x2CLinearLayout13 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 19);
        if (x2CLinearLayout13 == null) {
            x2CLinearLayout13 = new X2CLinearLayout(context, i());
        }
        X2CLinearLayout x2CLinearLayout14 = x2CLinearLayout13;
        ViewGroup.LayoutParams layoutParams19 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams19, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout14, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 0.0f, 0));
        i0Var.y(context, layoutParams19, "X2CLinearLayout.LayoutParams", -2);
        i0Var.A(context, layoutParams19, "X2CLinearLayout.LayoutParams", 1.0f);
        i0Var.H(context, x2CLinearLayout14, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        x2CLinearLayout14.setLayoutParams(layoutParams19);
        viewGroup8.addView(x2CLinearLayout14);
        View mMNeat7extView = (MMNeat7extView) h(context, "com.tencent.mm.ui.widget.MMNeat7extView", 20);
        if (mMNeat7extView == null) {
            mMNeat7extView = new MMNeat7extView(context, i());
        }
        View view10 = mMNeat7extView;
        ViewGroup.LayoutParams layoutParams20 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view10, "com.tencent.mm.ui.widget.MMNeat7extView", R.id.bju);
        i0Var.O(context, view10, "com.tencent.mm.ui.widget.MMNeat7extView", u(context, view10, "com.tencent.mm.ui.widget.MMNeat7extView", 0, 0.0f, R.dimen.f36708ia));
        i0Var.N(context, view10, "com.tencent.mm.ui.widget.MMNeat7extView", p(context, view10, "com.tencent.mm.ui.widget.MMNeat7extView", "@color/BW_0_Alpha_0_9", R.color.BW_0_Alpha_0_9));
        i0Var.B(context, layoutParams20, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams20, "X2CLinearLayout.LayoutParams", -2);
        i0Var.J(context, view10, "com.tencent.mm.ui.widget.MMNeat7extView", false);
        i0Var.l(context, view10, "com.tencent.mm.ui.widget.MMNeat7extView", TextUtils.TruncateAt.END);
        i0Var.o(context, view10, "com.tencent.mm.ui.widget.MMNeat7extView", 16);
        i0Var.D(context, view10, "com.tencent.mm.ui.widget.MMNeat7extView", s(context, view10, "com.tencent.mm.ui.widget.MMNeat7extView", 2, 0));
        i0Var.c(context, layoutParams20, "X2CLinearLayout.LayoutParams", 0, 0, 0, q(context, view10, "com.tencent.mm.ui.widget.MMNeat7extView", 1, 3.0f, 0));
        view10.setLayoutParams(layoutParams20);
        x2CLinearLayout14.addView(view10);
        d(context, view10, "com.tencent.mm.ui.widget.MMNeat7extView", false, 20);
        View mMTextView2 = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 21);
        if (mMTextView2 == null) {
            mMTextView2 = new MMTextView(context, i());
        }
        View view11 = mMTextView2;
        ViewGroup.LayoutParams layoutParams21 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view11, "com.tencent.mm.ui.widget.MMTextView", R.id.f40323bj2);
        i0Var.O(context, view11, "com.tencent.mm.ui.widget.MMTextView", u(context, view11, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36665h2));
        i0Var.N(context, view11, "com.tencent.mm.ui.widget.MMTextView", p(context, view11, "com.tencent.mm.ui.widget.MMTextView", "@color/half_alpha_black", R.color.t_));
        i0Var.B(context, layoutParams21, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams21, "X2CLinearLayout.LayoutParams", -2);
        i0Var.D(context, view11, "com.tencent.mm.ui.widget.MMTextView", s(context, view11, "com.tencent.mm.ui.widget.MMTextView", 3, 0));
        i0Var.l(context, view11, "com.tencent.mm.ui.widget.MMTextView", TextUtils.TruncateAt.END);
        i0Var.o(context, view11, "com.tencent.mm.ui.widget.MMTextView", 16);
        i0Var.q(context, view11, "com.tencent.mm.ui.widget.MMTextView", false);
        i0Var.J(context, view11, "com.tencent.mm.ui.widget.MMTextView", false);
        i0Var.b(context, view11, "com.tencent.mm.ui.widget.MMTextView", q(context, view11, "com.tencent.mm.ui.widget.MMTextView", 1, 2.0f, 0), 1.0f);
        i0Var.c(context, layoutParams21, "X2CLinearLayout.LayoutParams", 0, 0, 0, q(context, view11, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36550dv));
        view11.setLayoutParams(layoutParams21);
        x2CLinearLayout14.addView(view11);
        d(context, view11, "com.tencent.mm.ui.widget.MMTextView", false, 21);
        d(context, x2CLinearLayout14, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 19);
        X2CRelativeLayout x2CRelativeLayout = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 22);
        if (x2CRelativeLayout == null) {
            x2CRelativeLayout = new X2CRelativeLayout(context, i());
        }
        X2CRelativeLayout x2CRelativeLayout2 = x2CRelativeLayout;
        ViewGroup.LayoutParams layoutParams22 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", R.id.bjr);
        i0Var.B(context, layoutParams22, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams22, "X2CLinearLayout.LayoutParams", -2);
        i0Var.c(context, layoutParams22, "X2CLinearLayout.LayoutParams", q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.i_), q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 1, 3.0f, 0), 0, q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36550dv));
        x2CRelativeLayout2.setLayoutParams(layoutParams22);
        viewGroup8.addView(x2CRelativeLayout2);
        View mMImageView = (MMImageView) h(context, "com.tencent.mm.ui.MMImageView", 23);
        if (mMImageView == null) {
            mMImageView = new MMImageView(context, i());
        }
        View view12 = mMImageView;
        ViewGroup.LayoutParams layoutParams23 = new RelativeLayout.LayoutParams(context, i());
        i0Var.p(context, view12, "com.tencent.mm.ui.MMImageView", R.id.bjs);
        i0Var.B(context, layoutParams23, "X2CRelativeLayout.LayoutParams", q(context, view12, "com.tencent.mm.ui.MMImageView", 0, 0.0f, R.dimen.f37050s5));
        i0Var.y(context, layoutParams23, "X2CRelativeLayout.LayoutParams", q(context, view12, "com.tencent.mm.ui.MMImageView", 0, 0.0f, R.dimen.f37050s5));
        i0Var.I(context, view12, "com.tencent.mm.ui.MMImageView", ImageView.ScaleType.CENTER_CROP);
        view12.setLayoutParams(layoutParams23);
        x2CRelativeLayout2.addView(view12);
        d(context, view12, "com.tencent.mm.ui.MMImageView", false, 23);
        View x2CImageView6 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 24);
        if (x2CImageView6 == null) {
            x2CImageView6 = new X2CImageView(context, i());
        }
        View view13 = x2CImageView6;
        ViewGroup.LayoutParams layoutParams24 = new RelativeLayout.LayoutParams(context, i());
        i0Var.p(context, view13, "com.tencent.mm.view.x2c.X2CImageView", R.id.bj_);
        i0Var.B(context, layoutParams24, "X2CRelativeLayout.LayoutParams", q(context, view13, "com.tencent.mm.view.x2c.X2CImageView", 1, 24.0f, 0));
        i0Var.y(context, layoutParams24, "X2CRelativeLayout.LayoutParams", q(context, view13, "com.tencent.mm.view.x2c.X2CImageView", 1, 24.0f, 0));
        i0Var.v(context, layoutParams24, "X2CRelativeLayout.LayoutParams", -1);
        view13.setLayoutParams(layoutParams24);
        x2CRelativeLayout2.addView(view13);
        d(context, view13, "com.tencent.mm.view.x2c.X2CImageView", false, 24);
        d(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", false, 22);
        d(context, viewGroup8, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 18);
        View x2CImageView7 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 25);
        if (x2CImageView7 == null) {
            x2CImageView7 = new X2CImageView(context, i());
        }
        View view14 = x2CImageView7;
        ViewGroup.LayoutParams layoutParams25 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view14, "com.tencent.mm.view.x2c.X2CImageView", R.id.js9);
        i0Var.B(context, layoutParams25, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams25, "X2CLinearLayout.LayoutParams", q(context, view14, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.5f, 0));
        i0Var.x(context, layoutParams25, "X2CLinearLayout.LayoutParams", 16);
        i0Var.f(context, view14, "com.tencent.mm.view.x2c.X2CImageView", r(context, view14, "com.tencent.mm.view.x2c.X2CImageView", "@color/chat_card_seperator_color", R.color.f35640hn));
        i0Var.c(context, layoutParams25, "X2CLinearLayout.LayoutParams", 0, q(context, view14, "com.tencent.mm.view.x2c.X2CImageView", 1, 0.0f, 0), 0, 0);
        view14.setLayoutParams(layoutParams25);
        viewGroup7.addView(view14);
        d(context, view14, "com.tencent.mm.view.x2c.X2CImageView", false, 25);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dbb, viewGroup7, true);
        ViewGroup.LayoutParams layoutParams26 = new LinearLayout.LayoutParams(context, i());
        i0Var.a(viewInflate.getLayoutParams(), layoutParams26);
        i0Var.p(context, viewInflate, "include", R.id.js8);
        i0Var.B(context, layoutParams26, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams26, "X2CLinearLayout.LayoutParams", -2);
        i0Var.P(context, viewInflate, "include", 8);
        i0Var.c(context, layoutParams26, "X2CLinearLayout.LayoutParams", 0, q(context, viewInflate, "include", 0, 0.0f, R.dimen.f36380f), 0, q(context, viewInflate, "include", 0, 0.0f, R.dimen.f36380f));
        viewInflate.setLayoutParams(layoutParams26);
        View viewStub3 = (ViewStub) h(context, "ViewStub", 27);
        if (viewStub3 == null) {
            viewStub3 = new ViewStub(context, i());
        }
        View view15 = viewStub3;
        ViewGroup.LayoutParams layoutParams27 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view15, "ViewStub", R.id.ken);
        i0Var.B(context, layoutParams27, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams27, "X2CLinearLayout.LayoutParams", -2);
        view15.setLayoutParams(layoutParams27);
        viewGroup7.addView(view15);
        d(context, view15, "ViewStub", false, 27);
        d(context, viewGroup7, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 17);
        X2CLinearLayout x2CLinearLayout15 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 28);
        if (x2CLinearLayout15 == null) {
            x2CLinearLayout15 = new X2CLinearLayout(context, i());
        }
        X2CLinearLayout x2CLinearLayout16 = x2CLinearLayout15;
        ViewGroup.LayoutParams layoutParams28 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, x2CLinearLayout16, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.bjl);
        i0Var.B(context, layoutParams28, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams28, "X2CLinearLayout.LayoutParams", -2);
        i0Var.c(context, layoutParams28, "X2CLinearLayout.LayoutParams", 0, 0, q(context, x2CLinearLayout16, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 4.9f, 0), 0);
        x2CLinearLayout16.setLayoutParams(layoutParams28);
        viewGroup6.addView(x2CLinearLayout16);
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.dbc, (ViewGroup) x2CLinearLayout16, true);
        ViewGroup.LayoutParams layoutParams29 = new LinearLayout.LayoutParams(context, i());
        i0Var.a(viewInflate2.getLayoutParams(), layoutParams29);
        i0Var.B(context, layoutParams29, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams29, "X2CLinearLayout.LayoutParams", -2);
        i0Var.c(context, layoutParams29, "X2CLinearLayout.LayoutParams", q(context, viewInflate2, "include", 1, 12.0f, 0), 0, q(context, viewInflate2, "include", 1, 10.0f, 0), 0);
        viewInflate2.setLayoutParams(layoutParams29);
        d(context, x2CLinearLayout16, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 28);
        d(context, viewGroup6, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 14);
        View viewStub4 = (ViewStub) h(context, "ViewStub", 30);
        if (viewStub4 == null) {
            viewStub4 = new ViewStub(context, i());
        }
        View view16 = viewStub4;
        ViewGroup.LayoutParams layoutParams30 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view16, "ViewStub", R.id.pun);
        i0Var.s(context, view16, "ViewStub", R.id.bjb);
        i0Var.B(context, layoutParams30, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams30, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, view16, "ViewStub", 1);
        i0Var.u(context, view16, "ViewStub", R.layout.f44562ts);
        i0Var.d(context, view16, "ViewStub", 0, q(context, view16, "ViewStub", 0, 0.0f, R.dimen.f36695hx), 0, q(context, view16, "ViewStub", 1, 7.0f, 0));
        i0Var.c(context, layoutParams30, "X2CLinearLayout.LayoutParams", 0, 0, q(context, view16, "ViewStub", 1, 5.0f, 0), 0);
        view16.setLayoutParams(layoutParams30);
        viewGroup5.addView(view16);
        d(context, view16, "ViewStub", false, 30);
        View viewStub5 = (ViewStub) h(context, "ViewStub", 31);
        if (viewStub5 == null) {
            viewStub5 = new ViewStub(context, i());
        }
        View view17 = viewStub5;
        ViewGroup.LayoutParams layoutParams31 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view17, "ViewStub", R.id.puj);
        i0Var.s(context, view17, "ViewStub", R.id.bij);
        i0Var.u(context, view17, "ViewStub", R.layout.dbm);
        i0Var.B(context, layoutParams31, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams31, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, view17, "ViewStub", 1);
        view17.setLayoutParams(layoutParams31);
        viewGroup5.addView(view17);
        d(context, view17, "ViewStub", false, 31);
        View viewStub6 = (ViewStub) h(context, "ViewStub", 32);
        if (viewStub6 == null) {
            viewStub6 = new ViewStub(context, i());
        }
        View view18 = viewStub6;
        ViewGroup.LayoutParams layoutParams32 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view18, "ViewStub", R.id.sj7);
        i0Var.s(context, view18, "ViewStub", R.id.sj_);
        i0Var.u(context, view18, "ViewStub", R.layout.dzv);
        i0Var.B(context, layoutParams32, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams32, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, view18, "ViewStub", 1);
        i0Var.c(context, layoutParams32, "X2CLinearLayout.LayoutParams", 0, 0, q(context, view18, "ViewStub", 1, 4.0f, 0), 0);
        view18.setLayoutParams(layoutParams32);
        viewGroup5.addView(view18);
        d(context, view18, "ViewStub", false, 32);
        d(context, viewGroup5, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 11);
        X2CLinearLayout x2CLinearLayout17 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 33);
        if (x2CLinearLayout17 == null) {
            x2CLinearLayout17 = new X2CLinearLayout(context, i());
        }
        X2CLinearLayout x2CLinearLayout18 = x2CLinearLayout17;
        ViewGroup.LayoutParams layoutParams33 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, x2CLinearLayout18, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.bjv);
        i0Var.B(context, layoutParams33, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams33, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout18, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36518cz));
        i0Var.f(context, x2CLinearLayout18, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, x2CLinearLayout18, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/chatting_appmsg_todo_normal_bg", R.drawable.f37996mr));
        i0Var.H(context, x2CLinearLayout18, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.P(context, x2CLinearLayout18, "com.tencent.mm.view.x2c.X2CLinearLayout", 8);
        i0Var.c(context, layoutParams33, "X2CLinearLayout.LayoutParams", 0, q(context, x2CLinearLayout18, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36462bl), 0, 0);
        x2CLinearLayout18.setLayoutParams(layoutParams33);
        viewGroup4.addView(x2CLinearLayout18);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 34);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, i());
        }
        View view19 = x2CTextView;
        ViewGroup.LayoutParams layoutParams34 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view19, "com.tencent.mm.view.x2c.X2CTextView", R.id.bjw);
        i0Var.B(context, layoutParams34, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams34, "X2CLinearLayout.LayoutParams", -2);
        i0Var.N(context, view19, "com.tencent.mm.view.x2c.X2CTextView", p(context, view19, "com.tencent.mm.view.x2c.X2CTextView", "@color/BW_100_Alpha_0_8", R.color.BW_100_Alpha_0_8));
        i0Var.O(context, view19, "com.tencent.mm.view.x2c.X2CTextView", u(context, view19, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36742ja));
        i0Var.q(context, view19, "com.tencent.mm.view.x2c.X2CTextView", false);
        i0Var.x(context, layoutParams34, "X2CLinearLayout.LayoutParams", 17);
        i0Var.J(context, view19, "com.tencent.mm.view.x2c.X2CTextView", true);
        i0Var.L(context, view19, "com.tencent.mm.view.x2c.X2CTextView", t(context, view19, "com.tencent.mm.view.x2c.X2CTextView", "@string/group_todo_message", R.string.ft9));
        i0Var.c(context, layoutParams34, "X2CLinearLayout.LayoutParams", q(context, view19, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36550dv), 0, q(context, view19, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36550dv), 0);
        view19.setLayoutParams(layoutParams34);
        x2CLinearLayout18.addView(view19);
        d(context, view19, "com.tencent.mm.view.x2c.X2CTextView", false, 34);
        d(context, x2CLinearLayout18, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 33);
        d(context, viewGroup4, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 10);
        d(context, viewGroup3, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 6);
        d(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 1);
        View viewInflate3 = LayoutInflater.from(context).inflate(R.layout.dbe, viewGroup, true);
        ViewGroup.LayoutParams layoutParams35 = new LinearLayout.LayoutParams(context, i());
        i0Var.a(viewInflate3.getLayoutParams(), layoutParams35);
        viewInflate3.setLayoutParams(layoutParams35);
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
    public android.view.View f(android.content.Context r29, android.util.AttributeSet r30, java.lang.String r31, int r32) {
        /*
            Method dump skipped, instructions count: 2027
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: el.h.f(android.content.Context, android.util.AttributeSet, java.lang.String, int):android.view.View");
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.f44671e02;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Chatting_Item_To_Appmsg_X2c_X2C";
    }
}
