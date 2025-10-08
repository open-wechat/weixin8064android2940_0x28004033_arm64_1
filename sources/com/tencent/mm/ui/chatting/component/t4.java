package com.tencent.mm.ui.chatting.component;

import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import com.tencent.mm.pluginsdk.ui.chat.ChatFooter;

/* loaded from: classes7.dex */
public class t4 implements com.tencent.mm.ui.widget.snackbar.h {

    /* renamed from: a */
    public final /* synthetic */ c5 f188099a;

    public t4(c5 c5Var) {
        this.f188099a = c5Var;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.h
    public void a() {
        n8 n8Var = (n8) ((hx4.k0) this.f188099a.f187160d.f186947d.f315255c.a(hx4.k0.class));
        n8Var.getClass();
        n8Var.f187822n = new AnimationSet(false);
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 1, 1.0f, 1, 0.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        n8Var.f187822n.setInterpolator(new DecelerateInterpolator(1.5f));
        n8Var.f187822n.addAnimation(translateAnimation);
        n8Var.f187822n.addAnimation(alphaAnimation);
        n8Var.f187822n.setDuration(300L);
        n8Var.f187822n.setFillBefore(true);
        ChatFooter chatFooter = n8Var.f187816e;
        if (chatFooter != null) {
            chatFooter.startAnimation(n8Var.f187822n);
        }
    }

    @Override // com.tencent.mm.ui.widget.snackbar.h
    public void onHide() {
        this.f188099a.f187160d.j0();
    }

    @Override // com.tencent.mm.ui.widget.snackbar.h
    public void onShow() {
        c5 c5Var = this.f188099a;
        c5Var.f187160d.j0();
        c5Var.f187160d.f187305e.setVisibility(4);
    }
}
