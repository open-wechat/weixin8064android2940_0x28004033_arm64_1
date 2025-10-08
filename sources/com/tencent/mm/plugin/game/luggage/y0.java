package com.tencent.mm.plugin.game.luggage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class y0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMLuggageGameHalfWebViewUI f131608d;

    public y0(MMLuggageGameHalfWebViewUI mMLuggageGameHalfWebViewUI) {
        this.f131608d = mMLuggageGameHalfWebViewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/luggage/MMLuggageGameHalfWebViewUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMLuggageGameHalfWebViewUI mMLuggageGameHalfWebViewUI = this.f131608d;
        FrameLayout frameLayout = mMLuggageGameHalfWebViewUI.f131094e.f443458c;
        ObjectAnimator duration = ObjectAnimator.ofFloat(frameLayout, "translationY", frameLayout.getTranslationY(), mMLuggageGameHalfWebViewUI.f131094e.f443458c.getTranslationY() + mMLuggageGameHalfWebViewUI.f131090m).setDuration(200L);
        duration.addListener(new x0());
        duration.start();
        mMLuggageGameHalfWebViewUI.finish();
        mMLuggageGameHalfWebViewUI.overridePendingTransition(R.anim.bc, R.anim.bd);
        ie0.a.h(this, "com/tencent/mm/plugin/game/luggage/MMLuggageGameHalfWebViewUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
