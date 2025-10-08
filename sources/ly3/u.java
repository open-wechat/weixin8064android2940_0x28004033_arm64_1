package ly3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class u extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f301395d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f301396e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f301397f;

    public u(v vVar, View view, List list) {
        this.f301397f = vVar;
        this.f301395d = view;
        this.f301396e = list;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdDynamicCardClickAnimation$4");
        m2.j("MicroMsg.AdDynamicCardClickAnimation", "onAnimation end", null);
        View view = this.f301395d;
        Float fValueOf = Float.valueOf(1.0f);
        view.setScaleX(1.0f);
        this.f301395d.setScaleY(1.0f);
        View view2 = this.f301395d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(fValueOf);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/AdDynamicCardClickAnimation$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/animation/timeline/AdDynamicCardClickAnimation$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        for (int i16 = 0; i16 < this.f301396e.size(); i16++) {
            View view3 = (View) this.f301396e.get(i16);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(fValueOf);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/AdDynamicCardClickAnimation$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/animation/timeline/AdDynamicCardClickAnimation$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (bv3.y0.e(v.b(this.f301397f).B().b())) {
            View childAt = v.b(this.f301397f).B().b().getChildAt(0);
            if (childAt instanceof OnlineVideoView) {
                ((OnlineVideoView) childAt).J(0, false);
                if (v.b(this.f301397f) != null) {
                    v.b(this.f301397f).X();
                }
            }
        }
        x xVar = this.f301397f.f301410b;
        if (xVar != null) {
            xVar.onAnimationEnd();
        }
        v vVar = this.f301397f;
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdDynamicCardClickAnimation");
        uu3.p0 p0Var = vVar.f301400c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdDynamicCardClickAnimation");
        p0Var.f159399w0 = false;
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdDynamicCardClickAnimation$4");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdDynamicCardClickAnimation$4");
        m2.j("MicroMsg.AdDynamicCardClickAnimation", "onAnimation start", null);
        x xVar = this.f301397f.f301410b;
        if (xVar != null) {
            xVar.onAnimationStart();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdDynamicCardClickAnimation$4");
    }
}
