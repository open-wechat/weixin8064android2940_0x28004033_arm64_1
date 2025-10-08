package el;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.view.x2c.X2CTextView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class j extends r75.g {
    @Override // r75.e0
    public String a() {
        return "chatting_no_more_msg_tip_layout_x2c";
    }

    @Override // r75.g
    public View c(Context context) {
        o();
        View x2CTextView = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 0);
        if (x2CTextView == null) {
            x2CTextView = new X2CTextView(context, q0.f343066d);
        }
        View view = x2CTextView;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(context, q0.f343066d);
        i0 i0Var = j0.f343046a;
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -1);
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", -2);
        i0Var.O(context, view, "com.tencent.mm.view.x2c.X2CTextView", u(context, view, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36742ja));
        i0Var.o(context, view, "com.tencent.mm.view.x2c.X2CTextView", 17);
        i0Var.N(context, view, "com.tencent.mm.view.x2c.X2CTextView", p(context, view, "com.tencent.mm.view.x2c.X2CTextView", "@color/hint_text_color", R.color.f36062tk));
        i0Var.L(context, view, "com.tencent.mm.view.x2c.X2CTextView", t(context, view, "com.tencent.mm.view.x2c.X2CTextView", "@string/chatting_no_more_msg_tip", R.string.b4v));
        i0Var.d(context, view, "com.tencent.mm.view.x2c.X2CTextView", q(context, view, "com.tencent.mm.view.x2c.X2CTextView", 1, 7.0f, 0), q(context, view, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36506cn), q(context, view, "com.tencent.mm.view.x2c.X2CTextView", 1, 7.0f, 0), q(context, view, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36506cn));
        view.setTag(R.id.psd, marginLayoutParams);
        d(context, view, "com.tencent.mm.view.x2c.X2CTextView", true, 0);
        n();
        return view;
    }

    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        X2CTextView x2CTextView;
        X2CTextView x2CTextView2;
        int i17;
        String str2;
        Context context2;
        if (i16 == 0) {
            o();
        }
        if (i16 == 0) {
            X2CTextView x2CTextView3 = (X2CTextView) h(context, "com.tencent.mm.view.x2c.X2CTextView", 0);
            if (x2CTextView3 != null) {
                i0 i0Var = j0.f343046a;
                i0Var.O(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", u(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36742ja));
                i0Var.o(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", 17);
                i0Var.N(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", p(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", "@color/hint_text_color", R.color.f36062tk));
                i0Var.L(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", t(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", "@string/chatting_no_more_msg_tip", R.string.b4v));
                x2CTextView2 = x2CTextView3;
                i17 = 0;
                str2 = "com.tencent.mm.view.x2c.X2CTextView";
                context2 = context;
                i0Var.d(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", q(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", 1, 7.0f, 0), q(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36506cn), q(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", 1, 7.0f, 0), q(context, x2CTextView3, "com.tencent.mm.view.x2c.X2CTextView", 0, 0.0f, R.dimen.f36506cn));
            } else {
                x2CTextView2 = x2CTextView3;
                i17 = 0;
                str2 = "com.tencent.mm.view.x2c.X2CTextView";
                context2 = context;
            }
            g(context2, x2CTextView2, str2, i17);
            x2CTextView = x2CTextView2;
        } else {
            x2CTextView = null;
        }
        if (i16 == 0) {
            n();
        }
        return x2CTextView;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.dbp;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Chatting_No_More_Msg_Tip_Layout_X2c_X2C";
    }
}
