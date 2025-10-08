package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyDetailUI;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyNewDetailUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137153d;

    public c0(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137153d = envelopeAppBarLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view;
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137153d;
        envelopeAppBarLayout.f137095u1.z(-(envelopeAppBarLayout.getTotalScrollRange() - envelopeAppBarLayout.f137091s1));
        envelopeAppBarLayout.f137103y.setAlpha(1.0f);
        if (envelopeAppBarLayout.i()) {
            LuckyMoneyNewDetailUI luckyMoneyNewDetailUI = envelopeAppBarLayout.U;
            View view2 = luckyMoneyNewDetailUI.mToplinkArea;
            if (view2 != null && luckyMoneyNewDetailUI.f137527t2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$8", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view2.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$8", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                envelopeAppBarLayout.U.f137527t2.setVisibility(0);
            }
        } else {
            LuckyMoneyDetailUI luckyMoneyDetailUI = envelopeAppBarLayout.V;
            if (luckyMoneyDetailUI != null && (view = luckyMoneyDetailUI.f137400s2) != null && luckyMoneyDetailUI.f137403t2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$8", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/luckymoney/story/EnvelopeAppBarLayout$8", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                envelopeAppBarLayout.V.f137403t2.setVisibility(0);
            }
        }
        EnvelopeAppBarLayout.e(envelopeAppBarLayout);
    }
}
