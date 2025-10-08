package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.TranslateAnimation;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class z3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FavPostVoiceUI f95961d;

    public z3(FavPostVoiceUI favPostVoiceUI) {
        this.f95961d = favPostVoiceUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FavPostVoiceUI favPostVoiceUI = this.f95961d;
        View viewFindViewById = favPostVoiceUI.findViewById(R.id.p6l);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view = favPostVoiceUI.f94843w;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = favPostVoiceUI.findViewById(R.id.dvh);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/fav/ui/FavPostVoiceUI$3", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(300L);
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 1.0f, 1, 0.0f);
        translateAnimation.setDuration(300L);
        favPostVoiceUI.f94843w.startAnimation(alphaAnimation);
        favPostVoiceUI.findViewById(R.id.p6l).startAnimation(alphaAnimation);
        favPostVoiceUI.findViewById(R.id.dvh).startAnimation(translateAnimation);
    }
}
