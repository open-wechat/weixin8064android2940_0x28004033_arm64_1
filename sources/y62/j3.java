package y62;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class j3 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f430959d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f430960e;

    public j3(MMPAGView mMPAGView, View view) {
        this.f430959d = mMPAGView;
        this.f430960e = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/FinderLiveSlideToCloseGuideController$showAnimGuide$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/FinderLiveSlideToCloseGuideController$showAnimGuide$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/FinderLiveSlideToCloseGuideController$showAnimGuide$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MMPAGView mMPAGView = this.f430959d;
        if (mMPAGView != null) {
            mMPAGView.h();
        }
        boolean z16 = this.f430960e.getVisibility() == 0;
        ie0.a.i(z16, this, "com/tencent/mm/plugin/finder/live/controller/FinderLiveSlideToCloseGuideController$showAnimGuide$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
