package aw3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Collections;
import nr3.f5;

/* loaded from: classes4.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GLTwistRoateCardsView f10179d;

    public n(GLTwistRoateCardsView gLTwistRoateCardsView) {
        this.f10179d = gLTwistRoateCardsView;
    }

    @Override // java.lang.Runnable
    public void run() {
        qv3.c cVar;
        String str;
        String str2;
        String str3;
        View view;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$6");
        x3.h(new m(this));
        int i16 = GLTwistRoateCardsView.K;
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        GLTwistRoateCardsView gLTwistRoateCardsView = this.f10179d;
        gLTwistRoateCardsView.getClass();
        SnsMethodCalculate.markStartTimeMs("doOtherCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        for (int i17 = 0; i17 < 12; i17++) {
            qv3.c cVar2 = (qv3.c) gLTwistRoateCardsView.e(i17);
            if (i17 != gLTwistRoateCardsView.C) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cVar2, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(500L);
                objectAnimatorOfFloat.start();
            }
        }
        SnsMethodCalculate.markEndTimeMs("doOtherCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        gLTwistRoateCardsView.getClass();
        SnsMethodCalculate.markStartTimeMs("doMainCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        int i18 = 0;
        while (true) {
            if (i18 >= 12) {
                cVar = null;
                break;
            } else {
                if (i18 == gLTwistRoateCardsView.C) {
                    cVar = (qv3.c) gLTwistRoateCardsView.e(i18);
                    break;
                }
                i18++;
            }
        }
        if (cVar == null || (view = gLTwistRoateCardsView.A) == null) {
            str = "run";
            str2 = "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$6";
            str3 = "access$800";
        } else {
            SnsMethodCalculate.markStartTimeMs("getMainCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
            Rect rect = new Rect();
            Rect rect2 = new Rect();
            cVar.g(rect);
            int i19 = rect.left;
            int i26 = gLTwistRoateCardsView.f154122y;
            int i27 = i19 + i26;
            rect.left = i27;
            int i28 = rect.top + i26;
            rect.top = i28;
            rect.right = i27 + gLTwistRoateCardsView.f154120w;
            rect.bottom = i28 + gLTwistRoateCardsView.f154121x;
            view.getGlobalVisibleRect(rect2);
            int i29 = rect.bottom;
            int i36 = i29 - rect.top;
            int i37 = rect2.bottom - (i29 + ((((int) (i36 / 0.75f)) - i36) / 2));
            float fB = is4.a.b(gLTwistRoateCardsView.f154115r, 40);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat((Object) null, "translationY", 0.0f, fB);
            qv3.c cVar3 = cVar;
            objectAnimatorOfFloat2.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat((Object) null, "translationY", fB, i37);
            objectAnimatorOfFloat3.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat((Object) null, "scaleX", 1.0f, 0.93333334f);
            objectAnimatorOfFloat4.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat((Object) null, "scaleY", 1.0f, 0.93333334f);
            str = "run";
            objectAnimatorOfFloat5.setDuration(200L);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat((Object) null, "scaleX", 0.93333334f, 1.3333334f);
            objectAnimatorOfFloat6.setDuration(300L);
            ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat((Object) null, "scaleY", 0.93333334f, 1.3333334f);
            str2 = "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView$6";
            str3 = "access$800";
            objectAnimatorOfFloat7.setDuration(300L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorOfFloat3).after(objectAnimatorOfFloat2);
            animatorSet.play(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5);
            animatorSet.play(objectAnimatorOfFloat6).with(objectAnimatorOfFloat7);
            animatorSet.play(objectAnimatorOfFloat6).after(objectAnimatorOfFloat4);
            animatorSet.play(objectAnimatorOfFloat2).with(objectAnimatorOfFloat4);
            SnsMethodCalculate.markEndTimeMs("getMainCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
            animatorSet.addListener(new p(gLTwistRoateCardsView));
            animatorSet.setTarget(cVar3);
            animatorSet.start();
            View view2 = gLTwistRoateCardsView.A;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/twistad/GLTwistRoateCardsView", "doMainCardAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ad/widget/twistad/GLTwistRoateCardsView", "doMainCardAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view3 = gLTwistRoateCardsView.A;
            SnsMethodCalculate.markStartTimeMs("getTargetAnimView", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
            Rect rect3 = new Rect();
            Rect rect4 = new Rect();
            cVar3.g(rect3);
            view3.getGlobalVisibleRect(rect4);
            int i38 = rect4.bottom;
            int i39 = i38 - rect4.top;
            int i46 = rect3.bottom - (i38 - ((i39 - ((int) (i39 * 0.75f))) / 2));
            float fB2 = is4.a.b(gLTwistRoateCardsView.f154115r, 40) + i46;
            ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat((Object) null, "translationY", i46, fB2);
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
            SnsMethodCalculate.markEndTimeMs("getTargetAnimView", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
            animatorSet2.setTarget(gLTwistRoateCardsView.A);
            animatorSet2.start();
            new f5(gLTwistRoateCardsView.A, cVar3, gLTwistRoateCardsView.f154115r, gLTwistRoateCardsView.B, 500, -5000).a();
        }
        SnsMethodCalculate.markEndTimeMs("doMainCardAnim", "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs(str3, "com.tencent.mm.plugin.sns.ad.widget.twistad.GLTwistRoateCardsView");
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}
