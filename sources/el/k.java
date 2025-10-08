package el;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView;
import com.tencent.mm.view.x2c.X2CRelativeLayout;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class k extends r75.g {
    @Override // r75.e0
    public String a() {
        return "improve_comment_view_x2c";
    }

    @Override // r75.g
    public View c(Context context) {
        o();
        X2CRelativeLayout x2CRelativeLayout = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0);
        if (x2CRelativeLayout == null) {
            x2CRelativeLayout = new X2CRelativeLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup = x2CRelativeLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(context, q0.f343066d);
        i0 i0Var = j0.f343046a;
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        View improveTextView = (ImproveTextView) h(context, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 1);
        if (improveTextView == null) {
            improveTextView = new ImproveTextView(context, q0.f343066d);
        }
        View view = improveTextView;
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", R.id.c6p);
        i0Var.B(context, layoutParams, "X2CRelativeLayout.LayoutParams", -1);
        i0Var.y(context, layoutParams, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.N(context, view, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", p(context, view, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", "@color/FG_0_5", R.color.FG_0_5));
        i0Var.O(context, view, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", u(context, view, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 0, 0.0f, R.dimen.f36662gz));
        view.setLayoutParams(layoutParams);
        viewGroup.addView(view);
        d(context, view, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", false, 1);
        View improveTextView2 = (ImproveTextView) h(context, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 2);
        if (improveTextView2 == null) {
            improveTextView2 = new ImproveTextView(context, q0.f343066d);
        }
        View view2 = improveTextView2;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", R.id.c16);
        i0Var.B(context, layoutParams2, "X2CRelativeLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams2, "X2CRelativeLayout.LayoutParams", -2);
        layoutParams2.addRule(8, R.id.c6p);
        layoutParams2.addRule(21, -1);
        i0Var.f(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", r(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", "@drawable/sns_clickable_bg", R.drawable.b1h));
        i0Var.L(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", t(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", "@string/sns_comment_spread", R.string.f48970lo3));
        i0Var.N(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", p(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", "@color/link_color", R.color.f36137vo));
        i0Var.O(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", u(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 0, 0.0f, R.dimen.f36662gz));
        i0Var.P(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 8);
        i0Var.d(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", q(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 0, 0.0f, R.dimen.f36380f), 0, q(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 0, 0.0f, R.dimen.f36380f), 0);
        view2.setLayoutParams(layoutParams2);
        viewGroup.addView(view2);
        d(context, view2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", false, 2);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CRelativeLayout", true, 0);
        n();
        return viewGroup;
    }

    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        View view;
        int i17;
        int i18;
        String str2;
        Context context2;
        if (i16 == 0) {
            o();
        }
        if (i16 == 0) {
            view = (X2CRelativeLayout) h(context, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0);
            g(context, view, "com.tencent.mm.view.x2c.X2CRelativeLayout", 0);
        } else {
            view = null;
        }
        i0 i0Var = j0.f343046a;
        if (i16 == 1) {
            ImproveTextView improveTextView = (ImproveTextView) h(context, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 1);
            if (improveTextView != null) {
                i0Var.p(context, improveTextView, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", R.id.c6p);
                i0Var.N(context, improveTextView, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", p(context, improveTextView, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", "@color/FG_0_5", R.color.FG_0_5));
                i0Var.O(context, improveTextView, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", u(context, improveTextView, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 0, 0.0f, R.dimen.f36662gz));
            }
            g(context, improveTextView, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 1);
            view = improveTextView;
        }
        if (i16 == 2) {
            ImproveTextView improveTextView2 = (ImproveTextView) h(context, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 2);
            if (improveTextView2 != null) {
                i0Var.p(context, improveTextView2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", R.id.c16);
                view = improveTextView2;
                i0Var.f(context, improveTextView2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", r(context, view, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", "@drawable/sns_clickable_bg", R.drawable.b1h));
                i0Var.L(context, improveTextView2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", t(context, view, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", "@string/sns_comment_spread", R.string.f48970lo3));
                i0Var.N(context, improveTextView2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", p(context, view, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", "@color/link_color", R.color.f36137vo));
                i0Var.O(context, improveTextView2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", u(context, view, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 0, 0.0f, R.dimen.f36662gz));
                i0Var.P(context, improveTextView2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 8);
                i17 = 2;
                str2 = "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView";
                i18 = i16;
                context2 = context;
                i0Var.d(context, improveTextView2, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", q(context, view, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 0, 0.0f, R.dimen.f36380f), 0, q(context, view, "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView", 0, 0.0f, R.dimen.f36380f), 0);
            } else {
                view = improveTextView2;
                i17 = 2;
                str2 = "com.tencent.mm.plugin.sns.ui.improve.view.ImproveTextView";
                i18 = i16;
                context2 = context;
            }
            g(context2, view, str2, i17);
        } else {
            i17 = 2;
            i18 = i16;
        }
        if (i18 == i17) {
            n();
        }
        return view;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.bkp;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Improve_Comment_View_X2c_X2C";
    }
}
