package el;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.chatting.viewitems.ChattingItemFooter;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.view.x2c.X2CFrameLayout;
import com.tencent.mm.view.x2c.X2CImageView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CRelativeLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class f extends r75.g {
    @Override // r75.e0
    public String a() {
        return "chatting_item_from_appmsg_x2c";
    }

    @Override // r75.g
    public View c(Context context) {
        o();
        ViewGroup x2CLinearLayout = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        if (x2CLinearLayout == null) {
            x2CLinearLayout = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup = x2CLinearLayout;
        ViewGroup.LayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(context, q0.f343066d);
        i0 i0Var = j0.f343046a;
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        i0Var.h(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", false);
        i0Var.i(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", false);
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.o(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 3);
        i0Var.d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", q(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), 0, q(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), 0);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dbd, viewGroup, true);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, i());
        i0Var.a(viewInflate.getLayoutParams(), layoutParams);
        viewInflate.setLayoutParams(layoutParams);
        ViewGroup x2CLinearLayout2 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 2);
        if (x2CLinearLayout2 == null) {
            x2CLinearLayout2 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup2 = x2CLinearLayout2;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams2, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.p(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.bjy);
        i0Var.c(context, layoutParams2, "X2CLinearLayout.LayoutParams", 0, q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0), q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 6.0f, 0));
        viewGroup2.setLayoutParams(layoutParams2);
        viewGroup.addView(viewGroup2);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 3);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, i());
        }
        View view = x2CTextView;
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(context, i());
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
        ViewGroup x2CLinearLayout3 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 4);
        if (x2CLinearLayout3 == null) {
            x2CLinearLayout3 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup3 = x2CLinearLayout3;
        ViewGroup.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup3, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.p(context, viewGroup3, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.a1l);
        viewGroup3.setLayoutParams(layoutParams4);
        viewGroup2.addView(viewGroup3);
        ViewGroup x2CLinearLayout4 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 5);
        if (x2CLinearLayout4 == null) {
            x2CLinearLayout4 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup4 = x2CLinearLayout4;
        ViewGroup.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams5, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams5, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup4, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        viewGroup4.setLayoutParams(layoutParams5);
        viewGroup3.addView(viewGroup4);
        ViewGroup x2CFrameLayout = (X2CFrameLayout) h(context, "com.tencent.mm.view.x2c.X2CFrameLayout", 6);
        if (x2CFrameLayout == null) {
            x2CFrameLayout = new X2CFrameLayout(context, i());
        }
        ViewGroup viewGroup5 = x2CFrameLayout;
        ViewGroup.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, viewGroup5, "com.tencent.mm.view.x2c.X2CFrameLayout", R.id.bkg);
        i0Var.B(context, layoutParams6, "X2CLinearLayout.LayoutParams", q(context, viewGroup5, "com.tencent.mm.view.x2c.X2CFrameLayout", 0, 0.0f, R.dimen.f37058sa));
        i0Var.y(context, layoutParams6, "X2CLinearLayout.LayoutParams", -2);
        i0Var.f(context, viewGroup5, "com.tencent.mm.view.x2c.X2CFrameLayout", r(context, viewGroup5, "com.tencent.mm.view.x2c.X2CFrameLayout", "@drawable/chat_from_mask_bg", R.drawable.f37948lu));
        i0Var.n(context, viewGroup5, "com.tencent.mm.view.x2c.X2CFrameLayout", r(context, viewGroup5, "com.tencent.mm.view.x2c.X2CFrameLayout", "@drawable/chat_from_mask_bg", R.drawable.f37948lu));
        viewGroup5.setLayoutParams(layoutParams6);
        viewGroup4.addView(viewGroup5);
        ViewGroup x2CLinearLayout5 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 7);
        if (x2CLinearLayout5 == null) {
            x2CLinearLayout5 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup6 = x2CLinearLayout5;
        ViewGroup.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams7, "X2CFrameLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams7, "X2CFrameLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup6, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        viewGroup6.setLayoutParams(layoutParams7);
        viewGroup5.addView(viewGroup6);
        View viewStub = (ViewStub) h(context, "ViewStub", 8);
        if (viewStub == null) {
            viewStub = new ViewStub(context, i());
        }
        View view2 = viewStub;
        ViewGroup.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams8, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams8, "X2CLinearLayout.LayoutParams", -2);
        i0Var.E(context, view2, "ViewStub", q(context, view2, "ViewStub", 1, 240.0f, 0));
        i0Var.p(context, view2, "ViewStub", R.id.pui);
        i0Var.s(context, view2, "ViewStub", R.id.bif);
        i0Var.u(context, view2, "ViewStub", R.layout.dbg);
        i0Var.H(context, view2, "ViewStub", 1);
        view2.setLayoutParams(layoutParams8);
        viewGroup6.addView(view2);
        d(context, view2, "ViewStub", false, 8);
        View viewStub2 = (ViewStub) h(context, "ViewStub", 9);
        if (viewStub2 == null) {
            viewStub2 = new ViewStub(context, i());
        }
        View view3 = viewStub2;
        ViewGroup.LayoutParams layoutParams9 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams9, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams9, "X2CLinearLayout.LayoutParams", -2);
        i0Var.E(context, view3, "ViewStub", q(context, view3, "ViewStub", 1, 240.0f, 0));
        i0Var.s(context, view3, "ViewStub", R.id.bie);
        i0Var.H(context, view3, "ViewStub", 1);
        i0Var.p(context, view3, "ViewStub", R.id.puo);
        i0Var.u(context, view3, "ViewStub", R.layout.dbf);
        view3.setLayoutParams(layoutParams9);
        viewGroup6.addView(view3);
        d(context, view3, "ViewStub", false, 9);
        ViewGroup x2CLinearLayout6 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 10);
        if (x2CLinearLayout6 == null) {
            x2CLinearLayout6 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup7 = x2CLinearLayout6;
        ViewGroup.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, viewGroup7, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.biy);
        i0Var.B(context, layoutParams10, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams10, "X2CLinearLayout.LayoutParams", -2);
        i0Var.k(context, viewGroup7, "com.tencent.mm.view.x2c.X2CLinearLayout", true);
        i0Var.H(context, viewGroup7, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.d(context, viewGroup7, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, q(context, viewGroup7, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36695hx), 0, 0);
        viewGroup7.setLayoutParams(layoutParams10);
        viewGroup6.addView(viewGroup7);
        View mMTextView = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 11);
        if (mMTextView == null) {
            mMTextView = new MMTextView(context, i());
        }
        View view4 = mMTextView;
        ViewGroup.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view4, "com.tencent.mm.ui.widget.MMTextView", R.id.bjx);
        i0Var.J(context, view4, "com.tencent.mm.ui.widget.MMTextView", false);
        i0Var.l(context, view4, "com.tencent.mm.ui.widget.MMTextView", TextUtils.TruncateAt.END);
        i0Var.o(context, view4, "com.tencent.mm.ui.widget.MMTextView", 16);
        i0Var.B(context, layoutParams11, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams11, "X2CLinearLayout.LayoutParams", -2);
        i0Var.N(context, view4, "com.tencent.mm.ui.widget.MMTextView", p(context, view4, "com.tencent.mm.ui.widget.MMTextView", "@color/normal_text_color", R.color.a0c));
        i0Var.O(context, view4, "com.tencent.mm.ui.widget.MMTextView", u(context, view4, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36392r));
        i0Var.d(context, view4, "com.tencent.mm.ui.widget.MMTextView", q(context, view4, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f37020rc), 0, q(context, view4, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.i_), 0);
        i0Var.c(context, layoutParams11, "X2CLinearLayout.LayoutParams", 0, 0, 0, q(context, view4, "com.tencent.mm.ui.widget.MMTextView", 1, 4.0f, 0));
        view4.setLayoutParams(layoutParams11);
        viewGroup7.addView(view4);
        d(context, view4, "com.tencent.mm.ui.widget.MMTextView", false, 11);
        View x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 12);
        if (x2CImageView == null) {
            x2CImageView = new X2CImageView(context, i());
        }
        View view5 = x2CImageView;
        ViewGroup.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view5, "com.tencent.mm.view.x2c.X2CImageView", R.id.bkt);
        i0Var.B(context, layoutParams12, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams12, "X2CLinearLayout.LayoutParams", q(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 0, 2.0f, 0));
        i0Var.x(context, layoutParams12, "X2CLinearLayout.LayoutParams", 16);
        i0Var.f(context, view5, "com.tencent.mm.view.x2c.X2CImageView", r(context, view5, "com.tencent.mm.view.x2c.X2CImageView", "@drawable/chatting_item_dividing_line", R.drawable.f38010n6));
        i0Var.t(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 1);
        i0Var.P(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 8);
        i0Var.c(context, layoutParams12, "X2CLinearLayout.LayoutParams", q(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f37020rc), 0, q(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36695hx), q(context, view5, "com.tencent.mm.view.x2c.X2CImageView", 1, 5.0f, 0));
        view5.setLayoutParams(layoutParams12);
        viewGroup7.addView(view5);
        d(context, view5, "com.tencent.mm.view.x2c.X2CImageView", false, 12);
        X2CLinearLayout x2CLinearLayout7 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 13);
        if (x2CLinearLayout7 == null) {
            x2CLinearLayout7 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup8 = x2CLinearLayout7;
        ViewGroup.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams13, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams13, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup8, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.d(context, viewGroup8, "com.tencent.mm.view.x2c.X2CLinearLayout", q(context, viewGroup8, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f37020rc), 0, q(context, viewGroup8, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 12.0f, 0), 0);
        viewGroup8.setLayoutParams(layoutParams13);
        viewGroup7.addView(viewGroup8);
        X2CLinearLayout x2CLinearLayout8 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 14);
        if (x2CLinearLayout8 == null) {
            x2CLinearLayout8 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup9 = x2CLinearLayout8;
        ViewGroup.LayoutParams layoutParams14 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams14, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams14, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup9, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        viewGroup9.setLayoutParams(layoutParams14);
        viewGroup8.addView(viewGroup9);
        X2CLinearLayout x2CLinearLayout9 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 15);
        if (x2CLinearLayout9 == null) {
            x2CLinearLayout9 = new X2CLinearLayout(context, i());
        }
        X2CLinearLayout x2CLinearLayout10 = x2CLinearLayout9;
        ViewGroup.LayoutParams layoutParams15 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams15, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout10, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 0.0f, 0));
        i0Var.y(context, layoutParams15, "X2CLinearLayout.LayoutParams", -2);
        i0Var.A(context, layoutParams15, "X2CLinearLayout.LayoutParams", 1.0f);
        i0Var.H(context, x2CLinearLayout10, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        x2CLinearLayout10.setLayoutParams(layoutParams15);
        viewGroup9.addView(x2CLinearLayout10);
        View view6 = (MMNeat7extView) h(context, "com.tencent.mm.ui.widget.MMNeat7extView", 16);
        View mMNeat7extView = view6 == null ? new MMNeat7extView(context, i()) : view6;
        ViewGroup.LayoutParams layoutParams16 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, mMNeat7extView, "com.tencent.mm.ui.widget.MMNeat7extView", R.id.bju);
        View view7 = mMNeat7extView;
        i0Var.O(context, view7, "com.tencent.mm.ui.widget.MMNeat7extView", u(context, mMNeat7extView, "com.tencent.mm.ui.widget.MMNeat7extView", 0, 0.0f, R.dimen.f36708ia));
        i0Var.N(context, view7, "com.tencent.mm.ui.widget.MMNeat7extView", p(context, view7, "com.tencent.mm.ui.widget.MMNeat7extView", "@color/BW_0_Alpha_0_9", R.color.BW_0_Alpha_0_9));
        i0Var.B(context, layoutParams16, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams16, "X2CLinearLayout.LayoutParams", -2);
        i0Var.J(context, view7, "com.tencent.mm.ui.widget.MMNeat7extView", false);
        i0Var.l(context, view7, "com.tencent.mm.ui.widget.MMNeat7extView", TextUtils.TruncateAt.END);
        i0Var.o(context, view7, "com.tencent.mm.ui.widget.MMNeat7extView", 16);
        i0Var.D(context, view7, "com.tencent.mm.ui.widget.MMNeat7extView", s(context, view7, "com.tencent.mm.ui.widget.MMNeat7extView", 2, 0));
        view7.setLayoutParams(layoutParams16);
        x2CLinearLayout10.addView(view7);
        d(context, view7, "com.tencent.mm.ui.widget.MMNeat7extView", false, 16);
        View mMTextView2 = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 17);
        if (mMTextView2 == null) {
            mMTextView2 = new MMTextView(context, i());
        }
        View view8 = mMTextView2;
        ViewGroup.LayoutParams layoutParams17 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view8, "com.tencent.mm.ui.widget.MMTextView", R.id.f40323bj2);
        i0Var.O(context, view8, "com.tencent.mm.ui.widget.MMTextView", u(context, view8, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36665h2));
        i0Var.N(context, view8, "com.tencent.mm.ui.widget.MMTextView", p(context, view8, "com.tencent.mm.ui.widget.MMTextView", "@color/half_alpha_black", R.color.t_));
        i0Var.B(context, layoutParams17, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams17, "X2CLinearLayout.LayoutParams", -2);
        i0Var.D(context, view8, "com.tencent.mm.ui.widget.MMTextView", s(context, view8, "com.tencent.mm.ui.widget.MMTextView", 3, 0));
        i0Var.l(context, view8, "com.tencent.mm.ui.widget.MMTextView", TextUtils.TruncateAt.END);
        i0Var.o(context, view8, "com.tencent.mm.ui.widget.MMTextView", 16);
        i0Var.q(context, view8, "com.tencent.mm.ui.widget.MMTextView", false);
        i0Var.J(context, view8, "com.tencent.mm.ui.widget.MMTextView", false);
        i0Var.b(context, view8, "com.tencent.mm.ui.widget.MMTextView", q(context, view8, "com.tencent.mm.ui.widget.MMTextView", 1, 2.0f, 0), 1.0f);
        i0Var.c(context, layoutParams17, "X2CLinearLayout.LayoutParams", 0, 0, 0, q(context, view8, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36550dv));
        view8.setLayoutParams(layoutParams17);
        x2CLinearLayout10.addView(view8);
        d(context, view8, "com.tencent.mm.ui.widget.MMTextView", false, 17);
        d(context, x2CLinearLayout10, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 15);
        X2CRelativeLayout x2CRelativeLayout = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 18);
        if (x2CRelativeLayout == null) {
            x2CRelativeLayout = new X2CRelativeLayout(context, i());
        }
        X2CRelativeLayout x2CRelativeLayout2 = x2CRelativeLayout;
        ViewGroup.LayoutParams layoutParams18 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", R.id.bjr);
        i0Var.B(context, layoutParams18, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams18, "X2CLinearLayout.LayoutParams", -2);
        i0Var.c(context, layoutParams18, "X2CLinearLayout.LayoutParams", q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.i_), q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 1, 3.0f, 0), 0, q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36550dv));
        x2CRelativeLayout2.setLayoutParams(layoutParams18);
        viewGroup9.addView(x2CRelativeLayout2);
        View mMImageView = (MMImageView) h(context, "com.tencent.mm.ui.MMImageView", 19);
        if (mMImageView == null) {
            mMImageView = new MMImageView(context, i());
        }
        View view9 = mMImageView;
        ViewGroup.LayoutParams layoutParams19 = new RelativeLayout.LayoutParams(context, i());
        i0Var.p(context, view9, "com.tencent.mm.ui.MMImageView", R.id.bjs);
        i0Var.B(context, layoutParams19, "X2CRelativeLayout.LayoutParams", q(context, view9, "com.tencent.mm.ui.MMImageView", 0, 0.0f, R.dimen.f37050s5));
        i0Var.y(context, layoutParams19, "X2CRelativeLayout.LayoutParams", q(context, view9, "com.tencent.mm.ui.MMImageView", 0, 0.0f, R.dimen.f37050s5));
        i0Var.I(context, view9, "com.tencent.mm.ui.MMImageView", ImageView.ScaleType.CENTER_CROP);
        view9.setLayoutParams(layoutParams19);
        x2CRelativeLayout2.addView(view9);
        d(context, view9, "com.tencent.mm.ui.MMImageView", false, 19);
        View x2CImageView2 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 20);
        if (x2CImageView2 == null) {
            x2CImageView2 = new X2CImageView(context, i());
        }
        View view10 = x2CImageView2;
        ViewGroup.LayoutParams layoutParams20 = new RelativeLayout.LayoutParams(context, i());
        i0Var.p(context, view10, "com.tencent.mm.view.x2c.X2CImageView", R.id.bj_);
        i0Var.B(context, layoutParams20, "X2CRelativeLayout.LayoutParams", q(context, view10, "com.tencent.mm.view.x2c.X2CImageView", 1, 24.0f, 0));
        i0Var.y(context, layoutParams20, "X2CRelativeLayout.LayoutParams", q(context, view10, "com.tencent.mm.view.x2c.X2CImageView", 1, 24.0f, 0));
        i0Var.v(context, layoutParams20, "X2CRelativeLayout.LayoutParams", -1);
        view10.setLayoutParams(layoutParams20);
        x2CRelativeLayout2.addView(view10);
        d(context, view10, "com.tencent.mm.view.x2c.X2CImageView", false, 20);
        d(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", false, 18);
        d(context, viewGroup9, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 14);
        View x2CImageView3 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 21);
        if (x2CImageView3 == null) {
            x2CImageView3 = new X2CImageView(context, i());
        }
        View view11 = x2CImageView3;
        ViewGroup.LayoutParams layoutParams21 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view11, "com.tencent.mm.view.x2c.X2CImageView", R.id.js9);
        i0Var.B(context, layoutParams21, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams21, "X2CLinearLayout.LayoutParams", q(context, view11, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.5f, 0));
        i0Var.x(context, layoutParams21, "X2CLinearLayout.LayoutParams", 16);
        i0Var.f(context, view11, "com.tencent.mm.view.x2c.X2CImageView", r(context, view11, "com.tencent.mm.view.x2c.X2CImageView", "@color/chat_card_seperator_color", R.color.f35640hn));
        i0Var.c(context, layoutParams21, "X2CLinearLayout.LayoutParams", 0, q(context, view11, "com.tencent.mm.view.x2c.X2CImageView", 1, 0.0f, 0), 0, 0);
        view11.setLayoutParams(layoutParams21);
        viewGroup8.addView(view11);
        d(context, view11, "com.tencent.mm.view.x2c.X2CImageView", false, 21);
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.dbb, viewGroup8, true);
        ViewGroup.LayoutParams layoutParams22 = new LinearLayout.LayoutParams(context, i());
        i0Var.a(viewInflate2.getLayoutParams(), layoutParams22);
        i0Var.p(context, viewInflate2, "include", R.id.js8);
        i0Var.B(context, layoutParams22, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams22, "X2CLinearLayout.LayoutParams", -2);
        i0Var.P(context, viewInflate2, "include", 8);
        i0Var.c(context, layoutParams22, "X2CLinearLayout.LayoutParams", 0, q(context, viewInflate2, "include", 0, 0.0f, R.dimen.f36380f), 0, q(context, viewInflate2, "include", 0, 0.0f, R.dimen.f36380f));
        viewInflate2.setLayoutParams(layoutParams22);
        View viewStub3 = (ViewStub) h(context, "ViewStub", 23);
        if (viewStub3 == null) {
            viewStub3 = new ViewStub(context, i());
        }
        View view12 = viewStub3;
        ViewGroup.LayoutParams layoutParams23 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view12, "ViewStub", R.id.ken);
        i0Var.B(context, layoutParams23, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams23, "X2CLinearLayout.LayoutParams", -2);
        view12.setLayoutParams(layoutParams23);
        viewGroup8.addView(view12);
        d(context, view12, "ViewStub", false, 23);
        d(context, viewGroup8, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 13);
        X2CLinearLayout x2CLinearLayout11 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 24);
        if (x2CLinearLayout11 == null) {
            x2CLinearLayout11 = new X2CLinearLayout(context, i());
        }
        X2CLinearLayout x2CLinearLayout12 = x2CLinearLayout11;
        ViewGroup.LayoutParams layoutParams24 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, x2CLinearLayout12, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.bjl);
        i0Var.B(context, layoutParams24, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams24, "X2CLinearLayout.LayoutParams", -2);
        i0Var.c(context, layoutParams24, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout12, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 14.9f, 0), 0, q(context, x2CLinearLayout12, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 12.0f, 0), 0);
        x2CLinearLayout12.setLayoutParams(layoutParams24);
        viewGroup7.addView(x2CLinearLayout12);
        View viewInflate3 = LayoutInflater.from(context).inflate(R.layout.dbc, (ViewGroup) x2CLinearLayout12, true);
        ViewGroup.LayoutParams layoutParams25 = new LinearLayout.LayoutParams(context, i());
        i0Var.a(viewInflate3.getLayoutParams(), layoutParams25);
        i0Var.B(context, layoutParams25, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams25, "X2CLinearLayout.LayoutParams", -2);
        viewInflate3.setLayoutParams(layoutParams25);
        d(context, x2CLinearLayout12, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 24);
        d(context, viewGroup7, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 10);
        View viewStub4 = (ViewStub) h(context, "ViewStub", 26);
        if (viewStub4 == null) {
            viewStub4 = new ViewStub(context, i());
        }
        View view13 = viewStub4;
        ViewGroup.LayoutParams layoutParams26 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view13, "ViewStub", R.id.pun);
        i0Var.s(context, view13, "ViewStub", R.id.bjb);
        i0Var.B(context, layoutParams26, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams26, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, view13, "ViewStub", 1);
        i0Var.u(context, view13, "ViewStub", R.layout.f44562ts);
        i0Var.d(context, view13, "ViewStub", 0, q(context, view13, "ViewStub", 0, 0.0f, R.dimen.f36695hx), 0, q(context, view13, "ViewStub", 1, 7.0f, 0));
        i0Var.c(context, layoutParams26, "X2CLinearLayout.LayoutParams", q(context, view13, "ViewStub", 1, 5.0f, 0), 0, 0, 0);
        view13.setLayoutParams(layoutParams26);
        viewGroup6.addView(view13);
        d(context, view13, "ViewStub", false, 26);
        View viewStub5 = (ViewStub) h(context, "ViewStub", 27);
        if (viewStub5 == null) {
            viewStub5 = new ViewStub(context, i());
        }
        View view14 = viewStub5;
        ViewGroup.LayoutParams layoutParams27 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view14, "ViewStub", R.id.puj);
        i0Var.s(context, view14, "ViewStub", R.id.bij);
        i0Var.u(context, view14, "ViewStub", R.layout.dbh);
        i0Var.B(context, layoutParams27, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams27, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, view14, "ViewStub", 1);
        i0Var.c(context, layoutParams27, "X2CLinearLayout.LayoutParams", q(context, view14, "ViewStub", 1, 5.0f, 0), 0, 0, 0);
        view14.setLayoutParams(layoutParams27);
        viewGroup6.addView(view14);
        d(context, view14, "ViewStub", false, 27);
        View viewStub6 = (ViewStub) h(context, "ViewStub", 28);
        if (viewStub6 == null) {
            viewStub6 = new ViewStub(context, i());
        }
        View view15 = viewStub6;
        ViewGroup.LayoutParams layoutParams28 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view15, "ViewStub", R.id.sj7);
        i0Var.s(context, view15, "ViewStub", R.id.sj_);
        i0Var.u(context, view15, "ViewStub", R.layout.dzg);
        i0Var.B(context, layoutParams28, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams28, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, view15, "ViewStub", 1);
        i0Var.c(context, layoutParams28, "X2CLinearLayout.LayoutParams", q(context, view15, "ViewStub", 1, 4.0f, 0), 0, 0, 0);
        view15.setLayoutParams(layoutParams28);
        viewGroup6.addView(view15);
        d(context, view15, "ViewStub", false, 28);
        d(context, viewGroup6, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 7);
        d(context, viewGroup5, "com.tencent.mm.view.x2c.X2CFrameLayout", false, 6);
        View chattingItemFooter = (ChattingItemFooter) h(context, "com.tencent.mm.ui.chatting.viewitems.ChattingItemFooter", 29);
        if (chattingItemFooter == null) {
            chattingItemFooter = new ChattingItemFooter(context, i());
        }
        View view16 = chattingItemFooter;
        ViewGroup.LayoutParams layoutParams29 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view16, "com.tencent.mm.ui.chatting.viewitems.ChattingItemFooter", R.id.gbh);
        i0Var.B(context, layoutParams29, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams29, "X2CLinearLayout.LayoutParams", -2);
        i0Var.P(context, view16, "com.tencent.mm.ui.chatting.viewitems.ChattingItemFooter", 8);
        i0Var.c(context, layoutParams29, "X2CLinearLayout.LayoutParams", q(context, view16, "com.tencent.mm.ui.chatting.viewitems.ChattingItemFooter", 1, 0.0f, 0), 0, q(context, view16, "com.tencent.mm.ui.chatting.viewitems.ChattingItemFooter", 1, 0.0f, 0), q(context, view16, "com.tencent.mm.ui.chatting.viewitems.ChattingItemFooter", 1, 0.0f, 0));
        view16.setLayoutParams(layoutParams29);
        viewGroup4.addView(view16);
        d(context, view16, "com.tencent.mm.ui.chatting.viewitems.ChattingItemFooter", false, 29);
        ViewGroup x2CLinearLayout13 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 30);
        if (x2CLinearLayout13 == null) {
            x2CLinearLayout13 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup10 = x2CLinearLayout13;
        ViewGroup.LayoutParams layoutParams30 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams30, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams30, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup10, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.P(context, viewGroup10, "com.tencent.mm.view.x2c.X2CLinearLayout", 8);
        viewGroup10.setLayoutParams(layoutParams30);
        viewGroup4.addView(viewGroup10);
        X2CLinearLayout x2CLinearLayout14 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 31);
        if (x2CLinearLayout14 == null) {
            x2CLinearLayout14 = new X2CLinearLayout(context, i());
        }
        ViewGroup viewGroup11 = x2CLinearLayout14;
        ViewGroup.LayoutParams layoutParams31 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams31, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams31, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, viewGroup11, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.o(context, viewGroup11, "com.tencent.mm.view.x2c.X2CLinearLayout", 80);
        viewGroup11.setLayoutParams(layoutParams31);
        viewGroup10.addView(viewGroup11);
        View x2CLinearLayout15 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 32);
        if (x2CLinearLayout15 == null) {
            x2CLinearLayout15 = new X2CLinearLayout(context, i());
        }
        View view17 = x2CLinearLayout15;
        ViewGroup.LayoutParams layoutParams32 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams32, "X2CLinearLayout.LayoutParams", q(context, view17, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 0.0f, 0));
        i0Var.y(context, layoutParams32, "X2CLinearLayout.LayoutParams", -2);
        i0Var.A(context, layoutParams32, "X2CLinearLayout.LayoutParams", 1.0f);
        i0Var.d(context, view17, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0, q(context, view17, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36380f), 0);
        view17.setLayoutParams(layoutParams32);
        viewGroup11.addView(view17);
        d(context, view17, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 32);
        X2CLinearLayout x2CLinearLayout16 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 33);
        if (x2CLinearLayout16 == null) {
            x2CLinearLayout16 = new X2CLinearLayout(context, i());
        }
        X2CLinearLayout x2CLinearLayout17 = x2CLinearLayout16;
        ViewGroup.LayoutParams layoutParams33 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams33, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams33, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, x2CLinearLayout17, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        x2CLinearLayout17.setLayoutParams(layoutParams33);
        viewGroup11.addView(x2CLinearLayout17);
        View mMTextView3 = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 34);
        if (mMTextView3 == null) {
            mMTextView3 = new MMTextView(context, i());
        }
        View view18 = mMTextView3;
        ViewGroup.LayoutParams layoutParams34 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view18, "com.tencent.mm.ui.widget.MMTextView", R.id.bix);
        i0Var.B(context, layoutParams34, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams34, "X2CLinearLayout.LayoutParams", -2);
        i0Var.N(context, view18, "com.tencent.mm.ui.widget.MMTextView", p(context, view18, "com.tencent.mm.ui.widget.MMTextView", "@color/white_text_color", R.color.f36366ab0));
        i0Var.g(context, view18, "com.tencent.mm.ui.widget.MMTextView", true);
        i0Var.O(context, view18, "com.tencent.mm.ui.widget.MMTextView", u(context, view18, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36600f9));
        i0Var.f(context, view18, "com.tencent.mm.ui.widget.MMTextView", r(context, view18, "com.tencent.mm.ui.widget.MMTextView", "@drawable/chat_source_bg", R.drawable.f37969mb));
        i0Var.j(context, view18, "com.tencent.mm.ui.widget.MMTextView", q(context, view18, "com.tencent.mm.ui.widget.MMTextView", 1, 3.0f, 0));
        i0Var.J(context, view18, "com.tencent.mm.ui.widget.MMTextView", true);
        i0Var.L(context, view18, "com.tencent.mm.ui.widget.MMTextView", t(context, view18, "com.tencent.mm.ui.widget.MMTextView", "@string/chatting_comment", R.string.b1f));
        i0Var.d(context, view18, "com.tencent.mm.ui.widget.MMTextView", q(context, view18, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36464bn), q(context, view18, "com.tencent.mm.ui.widget.MMTextView", 1, 1.0f, 0), q(context, view18, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36464bn), q(context, view18, "com.tencent.mm.ui.widget.MMTextView", 1, 2.0f, 0));
        i0Var.c(context, layoutParams34, "X2CLinearLayout.LayoutParams", q(context, view18, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36735j3), q(context, view18, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36735j3), 0, 0);
        view18.setLayoutParams(layoutParams34);
        x2CLinearLayout17.addView(view18);
        d(context, view18, "com.tencent.mm.ui.widget.MMTextView", false, 34);
        d(context, x2CLinearLayout17, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 33);
        d(context, viewGroup11, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 31);
        d(context, viewGroup10, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 30);
        X2CLinearLayout x2CLinearLayout18 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 35);
        if (x2CLinearLayout18 == null) {
            x2CLinearLayout18 = new X2CLinearLayout(context, i());
        }
        X2CLinearLayout x2CLinearLayout19 = x2CLinearLayout18;
        ViewGroup.LayoutParams layoutParams35 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, x2CLinearLayout19, "com.tencent.mm.view.x2c.X2CLinearLayout", R.id.bjv);
        i0Var.B(context, layoutParams35, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams35, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout19, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36518cz));
        i0Var.f(context, x2CLinearLayout19, "com.tencent.mm.view.x2c.X2CLinearLayout", r(context, x2CLinearLayout19, "com.tencent.mm.view.x2c.X2CLinearLayout", "@drawable/chatting_appmsg_todo_normal_bg", R.drawable.f37996mr));
        i0Var.H(context, x2CLinearLayout19, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.P(context, x2CLinearLayout19, "com.tencent.mm.view.x2c.X2CLinearLayout", 8);
        i0Var.c(context, layoutParams35, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout19, "com.tencent.mm.view.x2c.X2CLinearLayout", 1, 5.0f, 0), q(context, x2CLinearLayout19, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36462bl), 0, 0);
        x2CLinearLayout19.setLayoutParams(layoutParams35);
        viewGroup4.addView(x2CLinearLayout19);
        View x2CTextView2 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 36);
        if (x2CTextView2 == null) {
            x2CTextView2 = new X2CTextView(context, i());
        }
        View view19 = x2CTextView2;
        ViewGroup.LayoutParams layoutParams36 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view19, "com.tencent.mm.view.x2c.X2CTextView", R.id.bjw);
        i0Var.B(context, layoutParams36, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams36, "X2CLinearLayout.LayoutParams", -2);
        i0Var.N(context, view19, "com.tencent.mm.view.x2c.X2CTextView", p(context, view19, "com.tencent.mm.view.x2c.X2CTextView", "@color/BW_100_Alpha_0_8", R.color.BW_100_Alpha_0_8));
        i0Var.O(context, view19, "com.tencent.mm.view.x2c.X2CTextView", u(context, view19, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36742ja));
        i0Var.q(context, view19, "com.tencent.mm.view.x2c.X2CTextView", false);
        i0Var.x(context, layoutParams36, "X2CLinearLayout.LayoutParams", 17);
        i0Var.J(context, view19, "com.tencent.mm.view.x2c.X2CTextView", true);
        i0Var.L(context, view19, "com.tencent.mm.view.x2c.X2CTextView", t(context, view19, "com.tencent.mm.view.x2c.X2CTextView", "@string/group_todo_message", R.string.ft9));
        i0Var.c(context, layoutParams36, "X2CLinearLayout.LayoutParams", q(context, view19, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36550dv), 0, q(context, view19, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36550dv), 0);
        view19.setLayoutParams(layoutParams36);
        x2CLinearLayout19.addView(view19);
        d(context, view19, "com.tencent.mm.view.x2c.X2CTextView", false, 36);
        d(context, x2CLinearLayout19, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 35);
        d(context, viewGroup4, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 5);
        X2CLinearLayout x2CLinearLayout20 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 37);
        if (x2CLinearLayout20 == null) {
            x2CLinearLayout20 = new X2CLinearLayout(context, i());
        }
        X2CLinearLayout x2CLinearLayout21 = x2CLinearLayout20;
        ViewGroup.LayoutParams layoutParams37 = new LinearLayout.LayoutParams(context, i());
        i0Var.B(context, layoutParams37, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams37, "X2CLinearLayout.LayoutParams", -2);
        i0Var.H(context, x2CLinearLayout21, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        x2CLinearLayout21.setLayoutParams(layoutParams37);
        viewGroup3.addView(x2CLinearLayout21);
        View x2CImageView4 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 38);
        if (x2CImageView4 == null) {
            x2CImageView4 = new X2CImageView(context, i());
        }
        View view20 = x2CImageView4;
        ViewGroup.LayoutParams layoutParams38 = new LinearLayout.LayoutParams(context, i());
        i0Var.p(context, view20, "com.tencent.mm.view.x2c.X2CImageView", R.id.bjk);
        i0Var.B(context, layoutParams38, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams38, "X2CLinearLayout.LayoutParams", -2);
        if (layoutParams38 instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams38).addRule(8, R.id.bkg);
        }
        i0Var.K(context, view20, "com.tencent.mm.view.x2c.X2CImageView", r(context, view20, "com.tencent.mm.view.x2c.X2CImageView", "@drawable/refuse_app_msg", R.drawable.awx));
        i0Var.g(context, view20, "com.tencent.mm.view.x2c.X2CImageView", true);
        i0Var.P(context, view20, "com.tencent.mm.view.x2c.X2CImageView", 8);
        i0Var.c(context, layoutParams38, "X2CLinearLayout.LayoutParams", q(context, view20, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36380f), q(context, view20, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.0f, R.dimen.f36380f), 0, 0);
        view20.setLayoutParams(layoutParams38);
        x2CLinearLayout21.addView(view20);
        d(context, view20, "com.tencent.mm.view.x2c.X2CImageView", false, 38);
        d(context, x2CLinearLayout21, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 37);
        d(context, viewGroup3, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 4);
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
    public android.view.View f(android.content.Context r32, android.util.AttributeSet r33, java.lang.String r34, int r35) {
        /*
            Method dump skipped, instructions count: 2535
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: el.f.f(android.content.Context, android.util.AttributeSet, java.lang.String, int):android.view.View");
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.dzp;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Chatting_Item_From_Appmsg_X2c_X2C";
    }
}
