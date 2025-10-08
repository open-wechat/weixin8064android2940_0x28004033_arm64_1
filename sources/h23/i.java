package h23;

import android.view.animation.Animation;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes7.dex */
public class i implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChatFooterPanel f258487a;

    public i(ChatFooterPanel chatFooterPanel) {
        this.f258487a = chatFooterPanel;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        ChatFooterPanel chatFooterPanel = this.f258487a;
        if (chatFooterPanel != null) {
            chatFooterPanel.h();
            chatFooterPanel.setVisibility(8);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        ChatFooterPanel chatFooterPanel = this.f258487a;
        if (chatFooterPanel != null) {
            chatFooterPanel.setVisibility(0);
        }
    }
}
