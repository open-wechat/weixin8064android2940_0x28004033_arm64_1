package el;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.view.x2c.X2CImageView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CRelativeLayout;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class b extends r75.g {
    @Override // r75.e0
    public String a() {
        return "chatting_item_appmsg_mp_foot_x2c";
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
        i0Var.o(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 16);
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        X2CRelativeLayout x2CRelativeLayout = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 1);
        if (x2CRelativeLayout == null) {
            x2CRelativeLayout = new X2CRelativeLayout(context, q0.f343066d);
        }
        X2CRelativeLayout x2CRelativeLayout2 = x2CRelativeLayout;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", -2);
        i0Var.o(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 16);
        i0Var.A(context, layoutParams, "X2CLinearLayout.LayoutParams", 1.0f);
        x2CRelativeLayout2.setLayoutParams(layoutParams);
        viewGroup.addView(x2CRelativeLayout2);
        View x2CImageView = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 2);
        if (x2CImageView == null) {
            x2CImageView = new X2CImageView(context, q0.f343066d);
        }
        View view = x2CImageView;
        ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view, "com.tencent.mm.view.x2c.X2CImageView", R.id.bj9);
        i0Var.B(context, layoutParams2, "X2CRelativeLayout.LayoutParams", q(context, view, "com.tencent.mm.view.x2c.X2CImageView", 1, 12.0f, 0));
        i0Var.y(context, layoutParams2, "X2CRelativeLayout.LayoutParams", q(context, view, "com.tencent.mm.view.x2c.X2CImageView", 1, 12.0f, 0));
        i0Var.w(context, layoutParams2, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.o(context, view, "com.tencent.mm.view.x2c.X2CImageView", 16);
        i0Var.I(context, view, "com.tencent.mm.view.x2c.X2CImageView", ImageView.ScaleType.CENTER_CROP);
        i0Var.K(context, view, "com.tencent.mm.view.x2c.X2CImageView", r(context, view, "com.tencent.mm.view.x2c.X2CImageView", "@drawable/default_avatar", R.drawable.bhm));
        i0Var.c(context, layoutParams2, "X2CRelativeLayout.LayoutParams", 0, 0, q(context, view, "com.tencent.mm.view.x2c.X2CImageView", 1, 4.0f, 0), 0);
        view.setLayoutParams(layoutParams2);
        x2CRelativeLayout2.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CImageView", false, 2);
        View mMTextView = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 3);
        if (mMTextView == null) {
            mMTextView = new MMTextView(context, q0.f343066d);
        }
        View view2 = mMTextView;
        ViewGroup.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.ui.widget.MMTextView", R.id.bja);
        i0Var.B(context, layoutParams3, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams3, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.z(context, layoutParams3, "X2CRelativeLayout.LayoutParams", R.id.bj9);
        i0Var.N(context, view2, "com.tencent.mm.ui.widget.MMTextView", p(context, view2, "com.tencent.mm.ui.widget.MMTextView", "@color/half_alpha_black", R.color.t_));
        i0Var.D(context, view2, "com.tencent.mm.ui.widget.MMTextView", s(context, view2, "com.tencent.mm.ui.widget.MMTextView", 1, 0));
        i0Var.l(context, view2, "com.tencent.mm.ui.widget.MMTextView", TextUtils.TruncateAt.END);
        i0Var.O(context, view2, "com.tencent.mm.ui.widget.MMTextView", u(context, view2, "com.tencent.mm.ui.widget.MMTextView", 1, 12.0f, 0));
        view2.setLayoutParams(layoutParams3);
        x2CRelativeLayout2.addView(view2);
        d(context, view2, "com.tencent.mm.ui.widget.MMTextView", false, 3);
        d(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", false, 1);
        View mMTextView2 = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 4);
        if (mMTextView2 == null) {
            mMTextView2 = new MMTextView(context, q0.f343066d);
        }
        View view3 = mMTextView2;
        ViewGroup.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view3, "com.tencent.mm.ui.widget.MMTextView", R.id.bjj);
        i0Var.B(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams4, "X2CLinearLayout.LayoutParams", -2);
        i0Var.N(context, view3, "com.tencent.mm.ui.widget.MMTextView", p(context, view3, "com.tencent.mm.ui.widget.MMTextView", "@color/half_alpha_black", R.color.t_));
        i0Var.D(context, view3, "com.tencent.mm.ui.widget.MMTextView", s(context, view3, "com.tencent.mm.ui.widget.MMTextView", 1, 0));
        i0Var.O(context, view3, "com.tencent.mm.ui.widget.MMTextView", u(context, view3, "com.tencent.mm.ui.widget.MMTextView", 1, 12.0f, 0));
        i0Var.c(context, layoutParams4, "X2CLinearLayout.LayoutParams", q(context, view3, "com.tencent.mm.ui.widget.MMTextView", 0, 0.0f, R.dimen.f36490c9), 0, 0, 0);
        view3.setLayoutParams(layoutParams4);
        viewGroup.addView(view3);
        d(context, view3, "com.tencent.mm.ui.widget.MMTextView", false, 4);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", true, 0);
        n();
        return viewGroup;
    }

    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        View view;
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
            view = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 1);
            if (view != null) {
                i0Var.o(context, view, "com.tencent.mm.view.x2c.X2CRelativeLayout", 16);
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CRelativeLayout", 1);
        }
        if (i16 == 2) {
            view = (X2CImageView) h(context, "com.tencent.mm.view.x2c.X2CImageView", 2);
            if (view != null) {
                i0Var.p(context, view, "com.tencent.mm.view.x2c.X2CImageView", R.id.bj9);
                i0Var.o(context, view, "com.tencent.mm.view.x2c.X2CImageView", 16);
                i0Var.I(context, view, "com.tencent.mm.view.x2c.X2CImageView", ImageView.ScaleType.CENTER_CROP);
                i0Var.K(context, view, "com.tencent.mm.view.x2c.X2CImageView", r(context, view, "com.tencent.mm.view.x2c.X2CImageView", "@drawable/default_avatar", R.drawable.bhm));
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CImageView", 2);
        }
        if (i16 == 3) {
            MMTextView mMTextView = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 3);
            if (mMTextView != null) {
                i0Var.p(context, mMTextView, "com.tencent.mm.ui.widget.MMTextView", R.id.bja);
                i0Var.N(context, mMTextView, "com.tencent.mm.ui.widget.MMTextView", p(context, mMTextView, "com.tencent.mm.ui.widget.MMTextView", "@color/half_alpha_black", R.color.t_));
                i0Var.D(context, mMTextView, "com.tencent.mm.ui.widget.MMTextView", s(context, mMTextView, "com.tencent.mm.ui.widget.MMTextView", 1, 0));
                i0Var.l(context, mMTextView, "com.tencent.mm.ui.widget.MMTextView", TextUtils.TruncateAt.END);
                i0Var.O(context, mMTextView, "com.tencent.mm.ui.widget.MMTextView", u(context, mMTextView, "com.tencent.mm.ui.widget.MMTextView", 1, 12.0f, 0));
            }
            g(context, mMTextView, "com.tencent.mm.ui.widget.MMTextView", 3);
            view = mMTextView;
        }
        if (i16 == 4) {
            MMTextView mMTextView2 = (MMTextView) h(context, "com.tencent.mm.ui.widget.MMTextView", 4);
            if (mMTextView2 != null) {
                i0Var.p(context, mMTextView2, "com.tencent.mm.ui.widget.MMTextView", R.id.bjj);
                i0Var.N(context, mMTextView2, "com.tencent.mm.ui.widget.MMTextView", p(context, mMTextView2, "com.tencent.mm.ui.widget.MMTextView", "@color/half_alpha_black", R.color.t_));
                i0Var.D(context, mMTextView2, "com.tencent.mm.ui.widget.MMTextView", s(context, mMTextView2, "com.tencent.mm.ui.widget.MMTextView", 1, 0));
                i0Var.O(context, mMTextView2, "com.tencent.mm.ui.widget.MMTextView", u(context, mMTextView2, "com.tencent.mm.ui.widget.MMTextView", 1, 12.0f, 0));
            }
            g(context, mMTextView2, "com.tencent.mm.ui.widget.MMTextView", 4);
            view = mMTextView2;
        }
        if (i16 == 4) {
            n();
        }
        return view;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.dbb;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Chatting_Item_Appmsg_Mp_Foot_X2c_X2C";
    }
}
