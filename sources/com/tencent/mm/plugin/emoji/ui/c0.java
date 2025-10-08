package com.tencent.mm.plugin.emoji.ui;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes10.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f92514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiCustomUI f92515e;

    public c0(EmojiCustomUI emojiCustomUI, List list) {
        this.f92515e = emojiCustomUI;
        this.f92514d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        EmojiCustomUI emojiCustomUI = this.f92515e;
        emojiCustomUI.f92321g.notifyItemRangeChanged(emojiCustomUI.f92322h.w(), emojiCustomUI.f92322h.getChildCount());
        RecyclerView recyclerView = emojiCustomUI.f92320f;
        final List list = this.f92514d;
        recyclerView.post(new Runnable() { // from class: com.tencent.mm.plugin.emoji.ui.c0$$a
            @Override // java.lang.Runnable
            public final void run() {
                c0 c0Var = this.f92516d;
                c0Var.getClass();
                int i16 = EmojiCustomUI.Y;
                Set setV0 = ph5.n0.V0(ph5.n0.j0(list, new EmojiCustomUI$$m()));
                EmojiCustomUI emojiCustomUI2 = c0Var.f92515e;
                ArrayList arrayList = emojiCustomUI2.f92321g.f255292e;
                for (int i17 = 0; i17 < emojiCustomUI2.f92322h.getChildCount(); i17++) {
                    View childAt = emojiCustomUI2.f92322h.getChildAt(i17);
                    dq.u0 u0Var = (dq.u0) arrayList.get(emojiCustomUI2.f92322h.getPosition(childAt));
                    if ((u0Var instanceof dq.g) && setV0.contains(((dq.g) u0Var).f215331b.getMd5())) {
                        final View viewFindViewById = childAt.findViewById(R.id.jbx);
                        ValueAnimator valueAnimator = new ValueAnimator();
                        valueAnimator.setFloatValues(0.0f, 1.0f, 0.0f);
                        valueAnimator.setDuration(3000L);
                        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tencent.mm.plugin.emoji.ui.c0$$b
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                                View view = viewFindViewById;
                                float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                                ArrayList arrayList2 = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList2.add(Float.valueOf(fFloatValue));
                                Collections.reverse(arrayList2);
                                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI$19", "lambda$animateView$1", "(Landroid/view/View;Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                                view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                                ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmojiCustomUI$19", "lambda$animateView$1", "(Landroid/view/View;Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                            }
                        });
                        valueAnimator.start();
                    }
                }
            }
        });
    }
}
