package a55;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tencent.mm.ui.kk;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class f implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f1308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f1309e;

    public f(n nVar, View view) {
        this.f1308d = nVar;
        this.f1309e = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/banner/PushBanner$initView$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        n nVar = this.f1308d;
        boolean zOnTouchEvent = false;
        if (action == 0) {
            ViewGroup.LayoutParams layoutParams = this.f1309e.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            nVar.getClass();
            kk.c("PushBanner", "onDown: ", new Object[0]);
            nVar.f1329h = motionEvent.getRawY();
            nVar.f1328g = ((WindowManager.LayoutParams) layoutParams).y;
        } else if (action == 1 || action == 3) {
            nVar.getClass();
            int iB = nVar.b(motionEvent.getRawY());
            kk.c("PushBanner", "onDragFinish: " + iB, new Object[0]);
            if (nVar.f1326e || nVar.b(motionEvent.getRawY()) > nVar.f1328g) {
                nVar.f1326e = false;
            } else {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(nVar.b(motionEvent.getRawY()), nVar.f1328g);
                View view2 = nVar.f1323b;
                if (view2 != null) {
                    valueAnimatorOfInt.addListener(new h(iB, view2));
                    valueAnimatorOfInt.addUpdateListener(new i(view2, nVar));
                }
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.start();
            }
        }
        GestureDetector gestureDetector = nVar.f1331j;
        if (gestureDetector != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(motionEvent);
            Collections.reverse(arrayList2);
            ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/ui/widget/banner/PushBanner$initView$1$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0));
            ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/ui/widget/banner/PushBanner$initView$1$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        boolean z16 = zOnTouchEvent;
        ie0.a.i(z16, this, "com/tencent/mm/ui/widget/banner/PushBanner$initView$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
