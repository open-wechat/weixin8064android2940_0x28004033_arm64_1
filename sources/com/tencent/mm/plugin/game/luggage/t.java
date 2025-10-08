package com.tencent.mm.plugin.game.luggage;

import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LuggageGameHalfWebViewUI f131546d;

    public t(LuggageGameHalfWebViewUI luggageGameHalfWebViewUI) {
        this.f131546d = luggageGameHalfWebViewUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/luggage/LuggageGameHalfWebViewUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LuggageGameHalfWebViewUI luggageGameHalfWebViewUI = this.f131546d;
        FrameLayout frameLayout = luggageGameHalfWebViewUI.f131084e.f443458c;
        ObjectAnimator duration = ObjectAnimator.ofFloat(frameLayout, "translationY", frameLayout.getTranslationY(), luggageGameHalfWebViewUI.f131084e.f443458c.getTranslationY() + luggageGameHalfWebViewUI.f131079o).setDuration(200L);
        duration.addListener(new s());
        duration.start();
        super/*com.tencent.mm.ui.vas.VASActivity*/.finish();
        luggageGameHalfWebViewUI.overridePendingTransition(R.anim.f34630bc, R.anim.f34678cp);
        ie0.a.h(this, "com/tencent/mm/plugin/game/luggage/LuggageGameHalfWebViewUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
