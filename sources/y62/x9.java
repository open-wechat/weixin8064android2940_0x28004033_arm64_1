package y62;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x9 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ aa f432141d;

    public x9(aa aaVar) {
        this.f432141d = aaVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveAnchorHitPromptTipsController$parentRootView$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 0) {
            aa aaVar = this.f432141d;
            d72.c0 c0Var = aaVar.f430215m;
            if (c0Var != null) {
                c0Var.c(8);
            }
            kotlinx.coroutines.q2 q2Var = aaVar.f430216n;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorHitPromptTipsController$parentRootView$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
