package aw3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;
import nr3.f5;

/* loaded from: classes4.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TwistRoateCardsView f10167d;

    public c0(TwistRoateCardsView twistRoateCardsView) {
        this.f10167d = twistRoateCardsView;
    }

    @Override // java.lang.Runnable
    public void run() {
        View childAt;
        String str;
        String str2;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$5");
        TwistRoateCardsView twistRoateCardsView = this.f10167d;
        if (TwistRoateCardsView.a(twistRoateCardsView) != null) {
            TwistRoateCardsView.a(twistRoateCardsView).a();
        }
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        twistRoateCardsView.getClass();
        SnsMethodCalculate.markStartTimeMs("doOtherCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        for (int i16 = 0; i16 < 12; i16++) {
            View childAt2 = twistRoateCardsView.getChildAt(i16);
            if (i16 != twistRoateCardsView.f154176s) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(childAt2, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(500L);
                objectAnimatorOfFloat.start();
            }
        }
        SnsMethodCalculate.markEndTimeMs("doOtherCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        twistRoateCardsView.getClass();
        SnsMethodCalculate.markStartTimeMs("doMainCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        int i17 = 0;
        while (true) {
            if (i17 >= 12) {
                childAt = null;
                break;
            } else {
                if (i17 == twistRoateCardsView.f154176s) {
                    childAt = twistRoateCardsView.getChildAt(i17);
                    break;
                }
                i17++;
            }
        }
        if (childAt == null || twistRoateCardsView.f154174q == null) {
            str = "run";
            str2 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$5";
        } else {
            View childAt3 = ((ViewGroup) childAt).getChildAt(0);
            View view = twistRoateCardsView.f154174q;
            SnsMethodCalculate.markStartTimeMs("getMainCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            childAt3.getGlobalVisibleRect(rect);
            view.getGlobalVisibleRect(rect2);
            int i18 = rect.bottom;
            int i19 = i18 - rect.top;
            int i26 = rect2.bottom - (i18 + ((((int) (i19 / 0.75f)) - i19) / 2));
            float fB = is4.a.b(twistRoateCardsView.f154164d, 40);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((Object) null, "translationY", 0.0f, fB);
            objectAnimatorOfFloat2.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat((Object) null, "translationY", fB, i26);
            objectAnimatorOfFloat3.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat((Object) null, "scaleX", 1.0f, 0.93333334f);
            str = "run";
            str2 = "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView$5";
            objectAnimatorOfFloat4.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat((Object) null, "scaleY", 1.0f, 0.93333334f);
            View view2 = childAt;
            objectAnimatorOfFloat5.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat((Object) null, "scaleX", 0.93333334f, 1.3333334f);
            objectAnimatorOfFloat6.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat((Object) null, "scaleY", 0.93333334f, 1.3333334f);
            objectAnimatorOfFloat7.setDuration(300L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat3).after(objectAnimatorOfFloat2);
            animatorSet.play(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
            animatorSet.play(objectAnimatorOfFloat6).with(objectAnimatorOfFloat7);
            animatorSet.play(objectAnimatorOfFloat6).after(objectAnimatorOfFloat4);
            animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat4);
            SnsMethodCalculate.markEndTimeMs("getMainCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            animatorSet.addListener(new e0(twistRoateCardsView));
            animatorSet.setTarget(view2);
            animatorSet.start();
            View view3 = twistRoateCardsView.f154174q;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/twistad/TwistRoateCardsView", "doMainCardAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ad/widget/twistad/TwistRoateCardsView", "doMainCardAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = twistRoateCardsView.f154174q;
            SnsMethodCalculate.markStartTimeMs("getTargetAnimView", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            Rect rect3 = new Rect();
            Rect rect4 = new Rect();
            childAt3.getGlobalVisibleRect(rect3);
            view4.getGlobalVisibleRect(rect4);
            int i27 = rect4.bottom;
            int i28 = i27 - rect4.top;
            int i29 = rect3.bottom - (i27 - ((i28 - ((int) (i28 * 0.75f))) / 2));
            float fB2 = is4.a.b(twistRoateCardsView.f154164d, 40) + i29;
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat((Object) null, "translationY", i29, fB2);
            objectAnimatorOfFloat8.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat((Object) null, "translationY", fB2, 0.0f);
            objectAnimatorOfFloat9.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat((Object) null, "scaleX", 0.75f, 0.7f);
            objectAnimatorOfFloat10.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat11 = ObjectAnimator.ofFloat((Object) null, "scaleY", 0.75f, 0.7f);
            objectAnimatorOfFloat11.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat12 = ObjectAnimator.ofFloat((Object) null, "scaleX", 0.7f, 1.0f);
            objectAnimatorOfFloat12.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat13 = ObjectAnimator.ofFloat((Object) null, "scaleY", 0.7f, 1.0f);
            objectAnimatorOfFloat13.setDuration(300L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(objectAnimatorOfFloat9).after(objectAnimatorOfFloat8);
            animatorSet2.play(objectAnimatorOfFloat10).with(objectAnimatorOfFloat11);
            animatorSet2.play(objectAnimatorOfFloat12).with(objectAnimatorOfFloat13);
            animatorSet2.play(objectAnimatorOfFloat12).after(objectAnimatorOfFloat10);
            animatorSet2.play(objectAnimatorOfFloat8).with(objectAnimatorOfFloat10);
            SnsMethodCalculate.markEndTimeMs("getTargetAnimView", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
            animatorSet2.setTarget(twistRoateCardsView.f154174q);
            animatorSet2.start();
            new f5(twistRoateCardsView.f154174q, view2, twistRoateCardsView.f154164d, twistRoateCardsView.f154175r, 500, -3000).a();
        }
        SnsMethodCalculate.markEndTimeMs("doMainCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.ad.widget.twistad.TwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}
