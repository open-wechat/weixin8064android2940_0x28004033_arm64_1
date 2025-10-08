package el;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MaskLayout;
import com.tencent.mm.ui.chatting.view.ChattingAvatarImageView;
import r75.i0;
import r75.j0;
import r75.q0;

/* loaded from: classes15.dex */
public class d extends r75.g {
    @Override // r75.e0
    public String a() {
        return "chatting_item_avatar_from_x2c";
    }

    @Override // r75.g
    public View c(Context context) {
        o();
        MaskLayout maskLayout = (MaskLayout) h(context, "com.tencent.mm.ui.base.MaskLayout", 0);
        if (maskLayout == null) {
            maskLayout = new MaskLayout(context, q0.f343066d);
        }
        ViewGroup viewGroup = maskLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(context, q0.f343066d);
        i0 i0Var = j0.f343046a;
        i0Var.p(context, viewGroup, "com.tencent.mm.ui.base.MaskLayout", R.id.f40331bk4);
        i0Var.B(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", q(context, viewGroup, "com.tencent.mm.ui.base.MaskLayout", 0, 0.0f, R.dimen.f36404a2));
        i0Var.y(context, marginLayoutParams, "ViewGroup.MarginLayoutParams", q(context, viewGroup, "com.tencent.mm.ui.base.MaskLayout", 0, 0.0f, R.dimen.f36404a2));
        i0Var.h(context, viewGroup, "com.tencent.mm.ui.base.MaskLayout", false);
        i0Var.m(context, viewGroup, "com.tencent.mm.ui.base.MaskLayout", "false");
        viewGroup.setTag(R.id.psd, marginLayoutParams);
        View chattingAvatarImageView = (ChattingAvatarImageView) h(context, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1);
        if (chattingAvatarImageView == null) {
            chattingAvatarImageView = new ChattingAvatarImageView(context, q0.f343066d);
        }
        View view = chattingAvatarImageView;
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(context, q0.f343066d);
        i0Var.p(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", R.id.f40328bk1);
        i0Var.B(context, layoutParams, "MaskLayout.LayoutParams", q(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1, 52.0f, 0));
        i0Var.y(context, layoutParams, "MaskLayout.LayoutParams", q(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1, 52.0f, 0));
        i0Var.F(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", q(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1, 52.0f, 0));
        i0Var.K(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", r(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", "@raw/default_avatar", R.raw.default_avatar));
        i0Var.m(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", "false");
        i0Var.d(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", q(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1, 6.0f, 0), q(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1, 6.0f, 0), q(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1, 6.0f, 0), q(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1, 6.0f, 0));
        view.setLayoutParams(layoutParams);
        viewGroup.addView(view);
        d(context, view, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", false, 1);
        d(context, viewGroup, "com.tencent.mm.ui.base.MaskLayout", true, 0);
        n();
        return viewGroup;
    }

    @Override // r75.g
    public View f(Context context, AttributeSet attributeSet, String str, int i16) {
        View view;
        int i17;
        int i18;
        ChattingAvatarImageView chattingAvatarImageView;
        String str2;
        Context context2;
        if (i16 == 0) {
            o();
        }
        i0 i0Var = j0.f343046a;
        if (i16 == 0) {
            view = (MaskLayout) h(context, "com.tencent.mm.ui.base.MaskLayout", 0);
            if (view != null) {
                i0Var.p(context, view, "com.tencent.mm.ui.base.MaskLayout", R.id.f40331bk4);
                i0Var.h(context, view, "com.tencent.mm.ui.base.MaskLayout", false);
                i0Var.m(context, view, "com.tencent.mm.ui.base.MaskLayout", "false");
            }
            g(context, view, "com.tencent.mm.ui.base.MaskLayout", 0);
        } else {
            view = null;
        }
        if (i16 == 1) {
            ChattingAvatarImageView chattingAvatarImageView2 = (ChattingAvatarImageView) h(context, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1);
            if (chattingAvatarImageView2 != null) {
                i0Var.p(context, chattingAvatarImageView2, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", R.id.f40328bk1);
                i0Var.F(context, chattingAvatarImageView2, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", q(context, chattingAvatarImageView2, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1, 52.0f, 0));
                i0Var.K(context, chattingAvatarImageView2, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", r(context, chattingAvatarImageView2, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", "@raw/default_avatar", R.raw.default_avatar));
                i0Var.m(context, chattingAvatarImageView2, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", "false");
                chattingAvatarImageView = chattingAvatarImageView2;
                str2 = "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView";
                i17 = 1;
                i18 = i16;
                context2 = context;
                i0Var.d(context, chattingAvatarImageView2, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", q(context, chattingAvatarImageView2, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1, 6.0f, 0), q(context, chattingAvatarImageView2, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1, 6.0f, 0), q(context, chattingAvatarImageView2, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1, 6.0f, 0), q(context, chattingAvatarImageView2, "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView", 1, 6.0f, 0));
            } else {
                chattingAvatarImageView = chattingAvatarImageView2;
                str2 = "com.tencent.mm.ui.chatting.view.ChattingAvatarImageView";
                i17 = 1;
                i18 = i16;
                context2 = context;
            }
            g(context2, chattingAvatarImageView, str2, i17);
            view = chattingAvatarImageView;
        } else {
            i17 = 1;
            i18 = i16;
        }
        if (i18 == i17) {
            n();
        }
        return view;
    }

    @Override // r75.e0
    public int getLayoutId() {
        return R.layout.dbd;
    }

    @Override // r75.g
    public String j() {
        return "MicroMsg.X2C.Chatting_Item_Avatar_From_X2c_X2C";
    }
}
