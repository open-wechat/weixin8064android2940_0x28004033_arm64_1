package el;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.view.x2c.X2CLinearLayout;
import com.tencent.mm.view.x2c.X2CTextView;
import com.tencent.mm.view.x2c.X2CView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class a extends r75.g {
    @Override // r75.e0
    public String a() {
        return "chatting_history_msg_tip_layout_x2c";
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
        i0Var.o(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 17);
        i0Var.H(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        View x2CView = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 1);
        if (x2CView == null) {
            x2CView = new X2CView(context, q0.f343066d);
        }
        View view = x2CView;
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, view, "com.tencent.mm.view.x2c.X2CView", 1, 67.0f, 0));
        i0Var.y(context, layoutParams, "X2CLinearLayout.LayoutParams", q(context, view, "com.tencent.mm.view.x2c.X2CView", 1, 1.0f, 0));
        i0Var.f(context, view, "com.tencent.mm.view.x2c.X2CView", r(context, view, "com.tencent.mm.view.x2c.X2CView", "@color/small_line_color", R.color.a4m));
        view.setLayoutParams(layoutParams);
        viewGroup.addView(view);
        d(context, view, "com.tencent.mm.view.x2c.X2CView", false, 1);
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 2);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view2 = x2CTextView;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.y(context, layoutParams2, "X2CLinearLayout.LayoutParams", -2);
        i0Var.O(context, view2, "com.tencent.mm.view.x2c.X2CTextView", u(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36742ja));
        i0Var.N(context, view2, "com.tencent.mm.view.x2c.X2CTextView", p(context, view2, "com.tencent.mm.view.x2c.X2CTextView", "@color/hint_text_color", R.color.f36062tk));
        i0Var.L(context, view2, "com.tencent.mm.view.x2c.X2CTextView", t(context, view2, "com.tencent.mm.view.x2c.X2CTextView", "@string/chatting_history_msg_tip", R.string.b2a));
        i0Var.d(context, view2, "com.tencent.mm.view.x2c.X2CTextView", q(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 1, 7.0f, 0), 0, q(context, view2, "com.tencent.mm.view.x2c.X2CTextView", 1, 7.0f, 0), 0);
        view2.setLayoutParams(layoutParams2);
        viewGroup.addView(view2);
        d(context, view2, "com.tencent.mm.view.x2c.X2CTextView", false, 2);
        View x2CView2 = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 3);
        if (x2CView2 == null) {
            x2CView2 = new X2CView(context, q0.f343066d);
        }
        View view3 = x2CView2;
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(context, q0.f343066d);
        i0Var.B(context, layoutParams3, "X2CLinearLayout.LayoutParams", q(context, view3, "com.tencent.mm.view.x2c.X2CView", 1, 67.0f, 0));
        i0Var.y(context, layoutParams3, "X2CLinearLayout.LayoutParams", q(context, view3, "com.tencent.mm.view.x2c.X2CView", 1, 1.0f, 0));
        i0Var.f(context, view3, "com.tencent.mm.view.x2c.X2CView", r(context, view3, "com.tencent.mm.view.x2c.X2CView", "@color/small_line_color", R.color.a4m));
        view3.setLayoutParams(layoutParams3);
        viewGroup.addView(view3);
        d(context, view3, "com.tencent.mm.view.x2c.X2CView", false, 3);
        d(context, viewGroup, "com.tencent.mm.view.x2c.X2CLinearLayout", true, 0);
        n();
        return viewGroup;
    }

    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        View view;
        String str2;
        int i17;
        Context context2;
        int i18;
        Context context3;
        String str3;
        int i19;
        if (i16 == 0) {
            o();
        }
        i0 i0Var = j0.f343046a;
        if (i16 == 0) {
            view = (X2CLinearLayout) h(context, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            if (view != null) {
                i0Var.o(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 17);
                i0Var.H(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
            }
            g(context, view, "com.tencent.mm.view.x2c.X2CLinearLayout", 0);
        } else {
            view = null;
        }
        if (i16 == 1) {
            X2CView x2CView = (X2CView) h(context, "com.tencent.mm.view.x2c.X2CView", 1);
            if (x2CView != null) {
                x2CView.setBackground(r(context, x2CView, "com.tencent.mm.view.x2c.X2CView", "@color/small_line_color", R.color.a4m));
            }
            g(context, x2CView, "com.tencent.mm.view.x2c.X2CView", 1);
            view = x2CView;
        }
        if (i16 == 2) {
            X2CTextView x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 2);
            if (x2CTextView != null) {
                view = x2CTextView;
                i0Var.O(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", u(context, view, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36742ja));
                i0Var.N(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", p(context, view, "com.tencent.mm.view.x2c.X2CTextView", "@color/hint_text_color", R.color.f36062tk));
                i0Var.L(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", t(context, view, "com.tencent.mm.view.x2c.X2CTextView", "@string/chatting_history_msg_tip", R.string.b2a));
                str3 = "com.tencent.mm.view.x2c.X2CTextView";
                i19 = 2;
                str2 = "com.tencent.mm.view.x2c.X2CView";
                i17 = i16;
                context2 = context;
                i0Var.d(context, x2CTextView, "com.tencent.mm.view.x2c.X2CTextView", q(context, view, "com.tencent.mm.view.x2c.X2CTextView", 1, 7.0f, 0), 0, q(context, view, "com.tencent.mm.view.x2c.X2CTextView", 1, 7.0f, 0), 0);
            } else {
                view = x2CTextView;
                str3 = "com.tencent.mm.view.x2c.X2CTextView";
                i19 = 2;
                str2 = "com.tencent.mm.view.x2c.X2CView";
                i17 = i16;
                context2 = context;
            }
            g(context2, view, str3, i19);
        } else {
            str2 = "com.tencent.mm.view.x2c.X2CView";
            i17 = i16;
            context2 = context;
        }
        if (i17 == 3) {
            X2CView x2CView2 = (X2CView) h(context2, str2, 3);
            if (x2CView2 != null) {
                context3 = context2;
                i18 = i17;
                x2CView2.setBackground(r(context, x2CView2, "com.tencent.mm.view.x2c.X2CView", "@color/small_line_color", R.color.a4m));
            } else {
                context3 = context2;
                i18 = i17;
            }
            g(context3, x2CView2, str2, 3);
            view = x2CView2;
        } else {
            i18 = i17;
        }
        if (i18 == 3) {
            n();
        }
        return view;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.dba;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Chatting_History_Msg_Tip_Layout_X2c_X2C";
    }
}
