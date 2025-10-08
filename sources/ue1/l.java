package ue1;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f372573d;

    /* renamed from: e */
    public final /* synthetic */ View f372574e;

    /* renamed from: f */
    public final /* synthetic */ m f372575f;

    public l(boolean z16, View view, m mVar) {
        this.f372573d = z16;
        this.f372574e = view;
        this.f372575f = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f372573d) {
            View view = this.f372574e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/wmpfvoip/notify/ui/WMPFVoipCallInPopupWindow$show$6$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/wmpfvoip/notify/ui/WMPFVoipCallInPopupWindow$show$6$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f372574e;
        int measuredHeight = view2.getMeasuredHeight();
        m mVar = this.f372575f;
        mVar.f372579d = measuredHeight;
        Animator animator = mVar.f372580e;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(-mVar.f372579d, 0);
        View view3 = mVar.f372578c;
        if (view3 != null) {
            valueAnimatorOfInt.addUpdateListener(new j(view3, mVar));
        }
        valueAnimatorOfInt.addListener(new k(view2, mVar));
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.start();
        mVar.f372580e = valueAnimatorOfInt;
    }
}
