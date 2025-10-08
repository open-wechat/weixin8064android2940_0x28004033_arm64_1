package ky3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import bv3.y0;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class g extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ View f294601d;

    /* renamed from: e */
    public final /* synthetic */ List f294602e;

    /* renamed from: f */
    public final /* synthetic */ h f294603f;

    public g(h hVar, View view, List list) {
        this.f294603f = hVar;
        this.f294601d = view;
        this.f294602e = list;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.detail.AdDetailDynamicCardClickAnimation$3");
        m2.j("MicroMsg.CardAdDetailClickAnimation", "onAnimation end", null);
        View view = this.f294601d;
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        View view2 = this.f294601d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/animation/detail/AdDetailDynamicCardClickAnimation$3", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/animation/detail/AdDetailDynamicCardClickAnimation$3", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        int i16 = 0;
        while (true) {
            List list = this.f294602e;
            if (i16 >= list.size()) {
                break;
            }
            View view3 = (View) list.get(i16);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/animation/detail/AdDetailDynamicCardClickAnimation$3", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/animation/detail/AdDetailDynamicCardClickAnimation$3", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            i16++;
        }
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.AdDetailDynamicCardClickAnimation");
        h hVar = this.f294603f;
        ry3.p pVar = hVar.f294605c;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.animation.detail.AdDetailDynamicCardClickAnimation");
        uu3.m2 m2VarL = pVar.l();
        if (m2VarL != null && y0.e(m2VarL.B().b())) {
            View childAt = m2VarL.B().b().getChildAt(0);
            if (childAt instanceof OnlineVideoView) {
                ((OnlineVideoView) childAt).J(0, false);
            }
        }
        ly3.x xVar = hVar.f294612b;
        if (xVar != null) {
            xVar.onAnimationEnd();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.detail.AdDetailDynamicCardClickAnimation$3");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.detail.AdDetailDynamicCardClickAnimation$3");
        m2.j("MicroMsg.CardAdDetailClickAnimation", "onAnimation start", null);
        ly3.x xVar = this.f294603f.f294612b;
        if (xVar != null) {
            xVar.onAnimationStart();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.detail.AdDetailDynamicCardClickAnimation$3");
    }
}
