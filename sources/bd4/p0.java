package bd4;

import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class p0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f14596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f14597e;

    public p0(z0 z0Var, View view) {
        this.f14596d = z0Var;
        this.f14597e = view;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager$initView$1$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        int action = motionEvent.getAction();
        boolean zOnTouchEvent = false;
        z0 z0Var = this.f14596d;
        if (action == 0) {
            ViewGroup.LayoutParams layoutParams = this.f14597e.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
            z0Var.getClass();
            m2.j("VoipBaseFloatCardManager", "onDown: ", null);
            z0Var.f14659o = motionEvent.getRawY();
            z0Var.f14658n = ((WindowManager.LayoutParams) layoutParams).y;
        } else if (action == 1 || action == 3) {
            z0Var.getClass();
            int iG = z0Var.g(motionEvent.getRawY());
            m2.j("VoipBaseFloatCardManager", "onDragFinish: " + iG, null);
            if (z0Var.f14656l || z0Var.g(motionEvent.getRawY()) > z0Var.f14658n) {
                z0Var.f14656l = false;
            } else {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(z0Var.g(motionEvent.getRawY()), z0Var.f14658n);
                View view2 = z0Var.f14649e;
                if (view2 != null) {
                    valueAnimatorOfInt.addListener(new r0(iG, view2, z0Var));
                    valueAnimatorOfInt.addUpdateListener(new s0(view2, z0Var));
                }
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.start();
            }
        }
        GestureDetector gestureDetector = z0Var.f14665u;
        if (gestureDetector != null) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(motionEvent);
            Collections.reverse(arrayList2);
            ie0.a.d(gestureDetector, arrayList2.toArray(), "com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager$initView$1$6", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
            zOnTouchEvent = gestureDetector.onTouchEvent((MotionEvent) arrayList2.get(0));
            ie0.a.g(gestureDetector, zOnTouchEvent, "com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager$initView$1$6", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/GestureDetector_EXEC_", "onTouchEvent", "(Landroid/view/MotionEvent;)Z");
        }
        boolean z16 = zOnTouchEvent;
        ie0.a.i(z16, this, "com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager$initView$1$6", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return z16;
    }
}
