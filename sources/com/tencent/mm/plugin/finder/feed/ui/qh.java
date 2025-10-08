package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class qh extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderRingtoneTimelineUI f104665d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qh(FinderRingtoneTimelineUI finderRingtoneTimelineUI) {
        super(1);
        this.f104665d = finderRingtoneTimelineUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy2;
        ViewPropertyAnimator duration2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy3;
        ViewPropertyAnimator duration3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewPropertyAnimator viewPropertyAnimatorTranslationYBy4;
        ViewPropertyAnimator duration4;
        c75.s0 it = (c75.s0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        FinderRingtoneTimelineUI finderRingtoneTimelineUI = this.f104665d;
        if (!finderRingtoneTimelineUI.f103776y) {
            View viewB7 = finderRingtoneTimelineUI.b7();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewB7, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI", "popupTips", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB7.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewB7, "com/tencent/mm/plugin/finder/feed/ui/FinderRingtoneTimelineUI", "popupTips", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            float fB = is4.a.b(finderRingtoneTimelineUI.getContext(), 48);
            View viewFindViewById = it.itemView.findViewById(R.id.ee3);
            View viewFindViewById2 = it.itemView.findViewById(R.id.g1y);
            View viewFindViewById3 = it.itemView.findViewById(R.id.dq6);
            if (viewFindViewById != null && (viewPropertyAnimatorAnimate3 = viewFindViewById.animate()) != null && (viewPropertyAnimatorTranslationYBy4 = viewPropertyAnimatorAnimate3.translationYBy(-fB)) != null && (duration4 = viewPropertyAnimatorTranslationYBy4.setDuration(0L)) != null) {
                duration4.start();
            }
            if (viewFindViewById2 != null && (viewPropertyAnimatorAnimate2 = viewFindViewById2.animate()) != null && (viewPropertyAnimatorTranslationYBy3 = viewPropertyAnimatorAnimate2.translationYBy(-fB)) != null && (duration3 = viewPropertyAnimatorTranslationYBy3.setDuration(0L)) != null) {
                duration3.start();
            }
            if (viewFindViewById3 != null && (viewPropertyAnimatorAnimate = viewFindViewById3.animate()) != null && (viewPropertyAnimatorTranslationYBy2 = viewPropertyAnimatorAnimate.translationYBy(-fB)) != null && (duration2 = viewPropertyAnimatorTranslationYBy2.setDuration(0L)) != null) {
                duration2.start();
            }
            TextView textView = finderRingtoneTimelineUI.f103775x;
            if (textView == null) {
                kotlin.jvm.internal.o.o("selectTv");
                throw null;
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate4 = textView.animate();
            if (viewPropertyAnimatorAnimate4 != null && (viewPropertyAnimatorTranslationYBy = viewPropertyAnimatorAnimate4.translationYBy(-fB)) != null && (duration = viewPropertyAnimatorTranslationYBy.setDuration(0L)) != null) {
                duration.start();
            }
        }
        return oh5.f0.f319900a;
    }
}
