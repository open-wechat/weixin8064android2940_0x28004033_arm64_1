package el;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.StoryAvatarDotsView;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CRelativeLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import com.tencent.mm.view.x2c.X2CView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class w extends r75.g {
    @Override // r75.e0
    public String a() {
        return "sns_unread_tip_layout_x2c";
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
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 1);
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        X2CRelativeLayout x2CRelativeLayout = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 1);
        if (x2CRelativeLayout == null) {
            x2CRelativeLayout = new X2CRelativeLayout(context, q0.f343066d);
        }
        X2CRelativeLayout x2CRelativeLayout2 = x2CRelativeLayout;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", R.id.ncf);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", -2);
        i0Var.f(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", r(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", "@drawable/sns_unread_tip_item_bg", R.drawable.b2z));
        i0Var.x(context, layoutParams, "X2CLinearLayout.LayoutParams", 17);
        i0Var.d(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36518cz), q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36550dv), q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36518cz), q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36550dv));
        i0Var.c(context, layoutParams, "X2CLinearLayout.LayoutParams", 0, q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36535df), 0, q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36535df));
        x2CRelativeLayout2.setLayoutParams(layoutParams);
        viewGroup.addView(x2CRelativeLayout2);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 2);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view = x2CTextView;
        ViewGroup.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view, "com.tencent.mm.view.x2c.X2CTextView", R.id.nch);
        i0Var.B(context, layoutParams2, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams2, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.w(context, layoutParams2, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.N(context, view, "com.tencent.mm.view.x2c.X2CTextView", p(context, view, "com.tencent.mm.view.x2c.X2CTextView", "@color/Brand", R.color.f35342m));
        i0Var.O(context, view, "com.tencent.mm.view.x2c.X2CTextView", u(context, view, "com.tencent.mm.view.x2c.X2CTextView", 1, 15.0f, 0));
        i0Var.L(context, view, "com.tencent.mm.view.x2c.X2CTextView", t(context, view, "com.tencent.mm.view.x2c.X2CTextView", "@string/sns_unread_tip_text", R.string.jgr));
        i0Var.e(context, view, "com.tencent.mm.view.x2c.X2CTextView", v(context, view, "com.tencent.mm.view.x2c.X2CTextView", "bold", "", ""));
        view.setLayoutParams(layoutParams2);
        x2CRelativeLayout2.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CTextView", false, 2);
        View storyAvatarDotsView = (StoryAvatarDotsView) h(context, "com.tencent.mm.ui.widget.StoryAvatarDotsView", 3);
        if (storyAvatarDotsView == null) {
            storyAvatarDotsView = new StoryAvatarDotsView(context, q0.f343066d);
        }
        View view2 = storyAvatarDotsView;
        ViewGroup.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.ui.widget.StoryAvatarDotsView", R.id.nce);
        i0Var.B(context, layoutParams3, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams3, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.w(context, layoutParams3, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.z(context, layoutParams3, "X2CRelativeLayout.LayoutParams", R.id.nch);
        i0Var.c(context, layoutParams3, "X2CRelativeLayout.LayoutParams", q(context, view2, "com.tencent.mm.ui.widget.StoryAvatarDotsView", 0, 0.0f, R.dimen.f36490c9), 0, 0, 0);
        view2.setLayoutParams(layoutParams3);
        x2CRelativeLayout2.addView(view2);
        d(context, view2, "com.tencent.mm.ui.widget.StoryAvatarDotsView", false, 3);
        d(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", false, 1);
        View x2CView = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 4);
        if (x2CView == null) {
            x2CView = new X2CView(context, q0.f343066d);
        }
        View view3 = x2CView;
        ViewGroup.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams4, "X2CLinearLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams4, "X2CLinearLayout.LayoutParams", q(context, view3, "com.tencent.mm.view.x2c.X2CView", 1, 0.5f, 0));
        i0Var.f(context, view3, "com.tencent.mm.view.x2c.X2CView", r(context, view3, "com.tencent.mm.view.x2c.X2CView", "@drawable/grey_divider", R.drawable.afv));
        view3.setLayoutParams(layoutParams4);
        viewGroup.addView(view3);
        d(context, view3, "com.tencent.mm.view.x2c.X2CView", false, 4);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", true, 0);
        n();
        return viewGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [el.w, r75.g] */
    /* JADX WARN: Type inference failed for: r1v28, types: [android.view.View, android.widget.LinearLayout, com.tencent.mm.view.x2c.X2CLinearLayout] */
    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        X2CRelativeLayout x2CRelativeLayout;
        if (i16 == 0) {
            o();
        }
        if (i16 == 0) {
            ?? r16 = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            if (r16 != 0) {
                r16.setOrientation(1);
            }
            g(context, r16, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            x2CRelativeLayout = r16;
        } else {
            x2CRelativeLayout = null;
        }
        if (i16 == 1) {
            X2CRelativeLayout x2CRelativeLayout2 = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 1);
            if (x2CRelativeLayout2 != null) {
                x2CRelativeLayout2.setId(R.id.ncf);
                x2CRelativeLayout2.setBackground(r(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", "@drawable/sns_unread_tip_item_bg", R.drawable.b2z));
                x2CRelativeLayout2.setPadding(q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36518cz), q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36550dv), q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36518cz), q(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0, 0.0f, R.dimen.f36550dv));
            }
            g(context, x2CRelativeLayout2, "com.tencent.mm.view.x2c.X2CRelativeLayout", 1);
            x2CRelativeLayout = x2CRelativeLayout2;
        }
        View view = x2CRelativeLayout;
        if (i16 == 2) {
            X2CTextView x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 2);
            if (x2CTextView != null) {
                i0 i0Var = j0.f343046a;
                i0Var.p(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", R.id.nch);
                i0Var.N(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", p(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", "@color/Brand", R.color.f35342m));
                i0Var.O(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", u(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", 1, 15.0f, 0));
                i0Var.L(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", t(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", "@string/sns_unread_tip_text", R.string.jgr));
                i0Var.e(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", v(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", "bold", "", ""));
            }
            g(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", 2);
            view = x2CTextView;
        }
        View view2 = view;
        if (i16 == 3) {
            StoryAvatarDotsView storyAvatarDotsView = (StoryAvatarDotsView) h(context, "com.tencent.mm.ui.widget.StoryAvatarDotsView", 3);
            if (storyAvatarDotsView != null) {
                storyAvatarDotsView.setId(R.id.nce);
            }
            g(context, storyAvatarDotsView, "com.tencent.mm.ui.widget.StoryAvatarDotsView", 3);
            view2 = storyAvatarDotsView;
        }
        View view3 = view2;
        if (i16 == 4) {
            X2CView x2CView = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 4);
            if (x2CView != null) {
                x2CView.setBackground(r(context, x2CView, "com.tencent.mm.view.x2c.X2CView", "@drawable/grey_divider", R.drawable.afv));
            }
            g(context, x2CView, "com.tencent.mm.view.x2c.X2CView", 4);
            view3 = x2CView;
        }
        if (i16 == 4) {
            n();
        }
        return view3;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.cul;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Sns_Unread_Tip_Layout_X2c_X2C";
    }
}
