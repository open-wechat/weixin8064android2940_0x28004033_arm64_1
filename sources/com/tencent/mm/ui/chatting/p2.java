package com.tencent.mm.ui.chatting;

import android.view.View;
import android.view.animation.AlphaAnimation;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class p2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChattingAnimFrame f189828d;

    public p2(ChattingAnimFrame chattingAnimFrame) {
        this.f189828d = chattingAnimFrame;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingAnimFrame$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingAnimFrame", "lucky bag click!!!", null);
        ht1.k.f264782a.a(4, ht1.k.f264789h, "");
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(500L);
        alphaAnimation.setFillAfter(false);
        alphaAnimation.setAnimationListener(new o2(this));
        this.f189828d.f186577u.startAnimation(alphaAnimation);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingAnimFrame$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
