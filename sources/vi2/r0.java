package vi2;

import android.view.MotionEvent;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class r0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f382368d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u0 f382369e;

    public r0(View view, u0 u0Var) {
        this.f382368d = view;
        this.f382369e = u0Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostEditUIC$setOnTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (kotlin.jvm.internal.o.b(view, this.f382368d)) {
            int actionMasked = motionEvent.getActionMasked();
            u0 u0Var = this.f382369e;
            if (actionMasked == 0) {
                ((ScrollView) u0Var.f382414z.getValue()).requestDisallowInterceptTouchEvent(true);
            } else if (actionMasked == 1 || actionMasked == 3) {
                ((ScrollView) u0Var.f382414z.getValue()).requestDisallowInterceptTouchEvent(false);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/post/PostEditUIC$setOnTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
