package h23;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import vj.w9;
import vj.x9;
import vj.y9;

/* loaded from: classes7.dex */
public abstract class j {
    public static boolean a(Context context, ChatFooterPanel chatFooterPanel) throws Resources.NotFoundException {
        if (chatFooterPanel == null) {
            return false;
        }
        chatFooterPanel.h();
        if (chatFooterPanel.getVisibility() != 0) {
            return false;
        }
        chatFooterPanel.setVisibility(8);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.f34702dd);
        animationLoadAnimation.setAnimationListener(new i(chatFooterPanel));
        chatFooterPanel.startAnimation(animationLoadAnimation);
        return true;
    }

    public static void b(ChatFooterPanel chatFooterPanel) {
        chatFooterPanel.setShowSmiley(false);
        chatFooterPanel.setShowClose(true);
        chatFooterPanel.setSmileyPanelExpandableOnSimpleMode(true);
        chatFooterPanel.p(true, true);
        chatFooterPanel.setShowSearch(true);
    }

    public static void c(String str, ViewGroup viewGroup, ChatFooterPanel chatFooterPanel, int i16, w9 w9Var) {
        chatFooterPanel.setToSendText(str);
        chatFooterPanel.setEntranceScene(i16);
        chatFooterPanel.setVisibility(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, y9.a(viewGroup.getContext()));
        layoutParams.gravity = 80;
        viewGroup.removeAllViews();
        viewGroup.addView(chatFooterPanel, layoutParams);
        x9 x9VarD = y9.d();
        x9VarD.f383329a = w9Var;
        chatFooterPanel.setCallback(x9VarD);
    }
}
