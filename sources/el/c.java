package el;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.x2c.X2CImageView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class c extends r75.g {
    @Override // r75.e0
    public String a() {
        return "chatting_item_appmsg_source_area_x2c";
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
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        View x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 1);
        if (x2CImageView == null) {
            x2CImageView = new X2CImageView(context, q0.f343066d);
        }
        View view = x2CImageView;
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, view, "com.tencent.mm.view.x2c.X2CImageView", 0, 0.5f, 0));
        i0Var.x(context, layoutParams, "X2CLinearLayout.LayoutParams", 16);
        i0Var.f(context, view, "com.tencent.mm.view.x2c.X2CImageView", r(context, view, "com.tencent.mm.view.x2c.X2CImageView", "@color/chat_card_seperator_color", R.color.f35640hn));
        view.setLayoutParams(layoutParams);
        viewGroup.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CImageView", false, 1);
        X2CLinearLayout x2CLinearLayout2 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 2);
        if (x2CLinearLayout2 == null) {
            x2CLinearLayout2 = new X2CLinearLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup2 = x2CLinearLayout2;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams2, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.o(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
        i0Var.H(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        i0Var.c(context, layoutParams2, "X2CLinearLayout.LayoutParams", 0, q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36380f), 0, q(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36380f));
        viewGroup2.setLayoutParams(layoutParams2);
        viewGroup.addView(viewGroup2);
        View weImageView = (WeImageView) h(context, "com.tencent.mm.ui.widget.imageview.WeImageView", 3);
        if (weImageView == null) {
            weImageView = new WeImageView(context, q0.f343066d);
        }
        View view2 = weImageView;
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.ui.widget.imageview.WeImageView", R.id.bjm);
        i0Var.B(context, layoutParams3, "X2CLinearLayout.LayoutParams", q(context, view2, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 12.0f, 0));
        i0Var.y(context, layoutParams3, "X2CLinearLayout.LayoutParams", q(context, view2, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 12.0f, 0));
        i0Var.o(context, view2, "com.tencent.mm.ui.widget.imageview.WeImageView", 16);
        i0Var.I(context, view2, "com.tencent.mm.ui.widget.imageview.WeImageView", ImageView.ScaleType.CENTER_CROP);
        i0Var.K(context, view2, "com.tencent.mm.ui.widget.imageview.WeImageView", r(context, view2, "com.tencent.mm.ui.widget.imageview.WeImageView", "@drawable/chatting_item_souce_iv_bg", R.drawable.f38032nu));
        i0Var.c(context, layoutParams3, "X2CLinearLayout.LayoutParams", 0, 0, q(context, view2, "com.tencent.mm.ui.widget.imageview.WeImageView", 1, 4.0f, 0), 0);
        view2.setLayoutParams(layoutParams3);
        viewGroup2.addView(view2);
        d(context, view2, "com.tencent.mm.ui.widget.imageview.WeImageView", false, 3);
        View mMTextView = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 4);
        if (mMTextView == null) {
            mMTextView = new MMTextView(context, q0.f343066d);
        }
        View view3 = mMTextView;
        ViewGroup.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view3, "com.tencent.mm.ui.widget.MMTextView", R.id.bjp);
        i0Var.B(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.z(context, layoutParams4, "X2CLinearLayout.LayoutParams", R.id.bjm);
        i0Var.N(context, view3, "com.tencent.mm.ui.widget.MMTextView", p(context, view3, "com.tencent.mm.ui.widget.MMTextView", "@color/half_alpha_black", R.color.t_));
        i0Var.O(context, view3, "com.tencent.mm.ui.widget.MMTextView", u(context, view3, "com.tencent.mm.ui.widget.MMTextView", 1, 12.0f, 0));
        view3.setLayoutParams(layoutParams4);
        viewGroup2.addView(view3);
        d(context, view3, "com.tencent.mm.ui.widget.MMTextView", false, 4);
        X2CLinearLayout x2CLinearLayout3 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 5);
        if (x2CLinearLayout3 == null) {
            x2CLinearLayout3 = new X2CLinearLayout(context, q0.f343066d);
        }
        X2CLinearLayout x2CLinearLayout4 = x2CLinearLayout3;
        ViewGroup.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams5, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams5, "X2CLinearLayout.LayoutParams", -2);
        i0Var.A(context, layoutParams5, "X2CLinearLayout.LayoutParams", 1.0f);
        i0Var.o(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 21);
        i0Var.c(context, layoutParams5, "X2CLinearLayout.LayoutParams", q(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", 0, 0.0f, R.dimen.f36695hx), 0, 0, 0);
        x2CLinearLayout4.setLayoutParams(layoutParams5);
        viewGroup2.addView(x2CLinearLayout4);
        View x2CImageView2 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 6);
        if (x2CImageView2 == null) {
            x2CImageView2 = new X2CImageView(context, q0.f343066d);
        }
        View view4 = x2CImageView2;
        ViewGroup.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view4, "com.tencent.mm.view.x2c.X2CImageView", R.id.bjn);
        i0Var.B(context, layoutParams6, "X2CLinearLayout.LayoutParams", q(context, view4, "com.tencent.mm.view.x2c.X2CImageView", 1, 10.0f, 0));
        i0Var.y(context, layoutParams6, "X2CLinearLayout.LayoutParams", q(context, view4, "com.tencent.mm.view.x2c.X2CImageView", 1, 10.0f, 0));
        i0Var.I(context, view4, "com.tencent.mm.view.x2c.X2CImageView", ImageView.ScaleType.CENTER_CROP);
        i0Var.K(context, view4, "com.tencent.mm.view.x2c.X2CImageView", r(context, view4, "com.tencent.mm.view.x2c.X2CImageView", "@raw/app_brand_we_app_logo_share", R.raw.app_brand_we_app_logo_share));
        i0Var.c(context, layoutParams6, "X2CLinearLayout.LayoutParams", 0, 0, q(context, view4, "com.tencent.mm.view.x2c.X2CImageView", 1, 3.0f, 0), 0);
        view4.setLayoutParams(layoutParams6);
        x2CLinearLayout4.addView(view4);
        d(context, view4, "com.tencent.mm.view.x2c.X2CImageView", false, 6);
        View mMTextView2 = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 7);
        if (mMTextView2 == null) {
            mMTextView2 = new MMTextView(context, q0.f343066d);
        }
        View view5 = mMTextView2;
        ViewGroup.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view5, "com.tencent.mm.ui.widget.MMTextView", R.id.bjo);
        i0Var.B(context, layoutParams7, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams7, "X2CLinearLayout.LayoutParams", -2);
        i0Var.N(context, view5, "com.tencent.mm.ui.widget.MMTextView", p(context, view5, "com.tencent.mm.ui.widget.MMTextView", "@color/FG_1", R.color.FG_1));
        i0Var.g(context, view5, "com.tencent.mm.ui.widget.MMTextView", true);
        i0Var.O(context, view5, "com.tencent.mm.ui.widget.MMTextView", u(context, view5, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36749jj));
        i0Var.j(context, view5, "com.tencent.mm.ui.widget.MMTextView", q(context, view5, "com.tencent.mm.ui.widget.MMTextView", 1, 3.0f, 0));
        i0Var.o(context, view5, "com.tencent.mm.ui.widget.MMTextView", 21);
        i0Var.d(context, view5, "com.tencent.mm.ui.widget.MMTextView", 0, 0, q(context, view5, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36695hx), 0);
        i0Var.c(context, layoutParams7, "X2CLinearLayout.LayoutParams", q(context, view5, "com.tencent.mm.ui.widget.MMTextView", 1, 0.0f, 0), q(context, view5, "com.tencent.mm.ui.widget.MMTextView", 1, 0.0f, 0), 0, 0);
        view5.setLayoutParams(layoutParams7);
        x2CLinearLayout4.addView(view5);
        d(context, view5, "com.tencent.mm.ui.widget.MMTextView", false, 7);
        d(context, x2CLinearLayout4, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 5);
        d(context, viewGroup2, "com.tencent.mm.view.x2c.X2CLinearLayout", false, 2);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", true, 0);
        n();
        return viewGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [android.view.View, com.tencent.mm.ui.widget.MMTextView] */
    /* JADX WARN: Type inference failed for: r11v0, types: [r75.i0] */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.view.View, com.tencent.mm.view.x2c.X2CImageView] */
    /* JADX WARN: Type inference failed for: r13v3, types: [android.view.View, com.tencent.mm.ui.widget.imageview.WeImageView] */
    /* JADX WARN: Type inference failed for: r19v0, types: [el.c, r75.g] */
    /* JADX WARN: Type inference failed for: r6v7, types: [android.view.View, com.tencent.mm.ui.widget.MMTextView] */
    /* JADX WARN: Type inference failed for: r9v3, types: [android.view.View, com.tencent.mm.view.x2c.X2CImageView] */
    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        X2CLinearLayout x2CLinearLayout;
        int i17;
        int i18;
        X2CLinearLayout x2CLinearLayout2;
        String str2;
        Context context2;
        X2CLinearLayout x2CLinearLayout3;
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
            ?? r112 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 1);
            if (r112 != 0) {
                r112.setBackground(r(context, r112, "com.tencent.mm.view.x2c.X2CImageView", "@color/chat_card_seperator_color", R.color.f35640hn));
            }
            g(context, r112, "com.tencent.mm.view.x2c.X2CImageView", 1);
            x2CLinearLayout = r112;
        }
        ?? r113 = j0.f343046a;
        if (i16 == 2) {
            x2CLinearLayout = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 2);
            if (x2CLinearLayout != null) {
                r113.o(context, x2CLinearLayout, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
                r113.H(context, x2CLinearLayout, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            }
            g(context, x2CLinearLayout, "com.tencent.mm.view.x2c.X2CLinearLayout", 2);
        }
        if (i16 == 3) {
            ?? r132 = (WeImageView) h(context, "com.tencent.mm.ui.widget.imageview.WeImageView", 3);
            if (r132 != 0) {
                r113.p(context, r132, "com.tencent.mm.ui.widget.imageview.WeImageView", R.id.bjm);
                r113.o(context, r132, "com.tencent.mm.ui.widget.imageview.WeImageView", 16);
                r113.I(context, r132, "com.tencent.mm.ui.widget.imageview.WeImageView", ImageView.ScaleType.CENTER_CROP);
                r113.K(context, r132, "com.tencent.mm.ui.widget.imageview.WeImageView", r(context, r132, "com.tencent.mm.ui.widget.imageview.WeImageView", "@drawable/chatting_item_souce_iv_bg", R.drawable.f38032nu));
            }
            g(context, r132, "com.tencent.mm.ui.widget.imageview.WeImageView", 3);
            x2CLinearLayout = r132;
        }
        if (i16 == 4) {
            ?? r66 = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 4);
            if (r66 != 0) {
                r113.p(context, r66, "com.tencent.mm.ui.widget.MMTextView", R.id.bjp);
                r113.N(context, r66, "com.tencent.mm.ui.widget.MMTextView", p(context, r66, "com.tencent.mm.ui.widget.MMTextView", "@color/half_alpha_black", R.color.t_));
                x2CLinearLayout3 = r66;
                r113.O(context, x2CLinearLayout3, "com.tencent.mm.ui.widget.MMTextView", u(context, r66, "com.tencent.mm.ui.widget.MMTextView", 1, 12.0f, 0));
            } else {
                x2CLinearLayout3 = r66;
            }
            g(context, x2CLinearLayout3, "com.tencent.mm.ui.widget.MMTextView", 4);
            x2CLinearLayout = x2CLinearLayout3;
        }
        if (i16 == 5) {
            x2CLinearLayout = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 5);
            if (x2CLinearLayout != null) {
                r113.o(context, x2CLinearLayout, "com.tencent.mm.view.x2c.X2CLinearLayout", 21);
            }
            g(context, x2CLinearLayout, "com.tencent.mm.view.x2c.X2CLinearLayout", 5);
        }
        if (i16 == 6) {
            ?? r96 = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 6);
            if (r96 != 0) {
                r113.p(context, r96, "com.tencent.mm.view.x2c.X2CImageView", R.id.bjn);
                r113.I(context, r96, "com.tencent.mm.view.x2c.X2CImageView", ImageView.ScaleType.CENTER_CROP);
                r113.K(context, r96, "com.tencent.mm.view.x2c.X2CImageView", r(context, r96, "com.tencent.mm.view.x2c.X2CImageView", "@raw/app_brand_we_app_logo_share", R.raw.app_brand_we_app_logo_share));
            }
            g(context, r96, "com.tencent.mm.view.x2c.X2CImageView", 6);
            x2CLinearLayout = r96;
        }
        if (i16 == 7) {
            ?? r102 = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 7);
            if (r102 != 0) {
                r113.p(context, r102, "com.tencent.mm.ui.widget.MMTextView", R.id.bjo);
                x2CLinearLayout2 = r102;
                r113.N(context, r102, "com.tencent.mm.ui.widget.MMTextView", p(context, x2CLinearLayout2, "com.tencent.mm.ui.widget.MMTextView", "@color/FG_1", R.color.FG_1));
                r113.g(context, r102, "com.tencent.mm.ui.widget.MMTextView", true);
                r113.O(context, r102, "com.tencent.mm.ui.widget.MMTextView", u(context, x2CLinearLayout2, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36749jj));
                r113.j(context, r102, "com.tencent.mm.ui.widget.MMTextView", q(context, x2CLinearLayout2, "com.tencent.mm.ui.widget.MMTextView", 1, 3.0f, 0));
                r113.o(context, r102, "com.tencent.mm.ui.widget.MMTextView", 21);
                i17 = 7;
                str2 = "com.tencent.mm.ui.widget.MMTextView";
                i18 = i16;
                context2 = context;
                r113.d(context, r102, "com.tencent.mm.ui.widget.MMTextView", 0, 0, q(context, x2CLinearLayout2, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36695hx), 0);
            } else {
                x2CLinearLayout2 = r102;
                i17 = 7;
                str2 = "com.tencent.mm.ui.widget.MMTextView";
                i18 = i16;
                context2 = context;
            }
            g(context2, x2CLinearLayout2, str2, i17);
            x2CLinearLayout = x2CLinearLayout2;
        } else {
            i17 = 7;
            i18 = i16;
        }
        if (i18 == i17) {
            n();
        }
        return x2CLinearLayout;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.dbc;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Chatting_Item_Appmsg_Source_Area_X2c_X2C";
    }
}
