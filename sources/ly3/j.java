package ly3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class j extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ l f301356d;

    /* renamed from: e */
    public final /* synthetic */ View f301357e;

    /* renamed from: f */
    public final /* synthetic */ List f301358f;

    /* renamed from: g */
    public final /* synthetic */ au3.x f301359g;

    public j(l lVar, View view, List list, au3.x xVar) {
        this.f301356d = lVar;
        this.f301357e = view;
        this.f301358f = list;
        this.f301359g = xVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation$4");
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.AdCommonClickAnimation", "onAnimation end", null);
        View view = this.f301357e;
        Float fValueOf = Float.valueOf(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        View view2 = this.f301357e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(fValueOf);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/AdCommonClickAnimation$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/animation/timeline/AdCommonClickAnimation$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        List list = this.f301358f;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            View view3 = (View) list.get(i16);
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(fValueOf);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/AdCommonClickAnimation$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/animation/timeline/AdCommonClickAnimation$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        au3.x xVar = this.f301359g;
        au3.w wVarD = xVar.d();
        if (wVarD != null) {
            wVarD.a(0);
        }
        l lVar = this.f301356d;
        x xVar2 = lVar.f301410b;
        if (xVar2 != null) {
            xVar2.onAnimationEnd();
        }
        SnsMethodCalculate.markStartTimeMs("isDetail", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation");
        boolean z16 = lVar.f301367d;
        SnsMethodCalculate.markEndTimeMs("isDetail", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation");
        if (!z16) {
            jy3.a.b(xVar.b(), false);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation$4");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation$4");
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.AdCommonClickAnimation", "onAnimation start", null);
        x xVar = this.f301356d.f301410b;
        if (xVar != null) {
            xVar.onAnimationStart();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonClickAnimation$4");
    }
}
